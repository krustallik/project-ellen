package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.actions.PerpetualReactorHeating;

import java.util.HashSet;
import java.util.Set;

public class Reactor extends AbstractActor implements Switchable, Repairable {

    private int temperature;
    private int damage;
    private Set<EnergyConsumer> devices;
    private Animation normalAnimation;
    private Animation hotAnimation;
    private Animation brokenAnimation;
    private Animation offAnimation;
    private Animation reactor_extinguished;
    private boolean isOn;
    private boolean wasExtinguished;

    public Reactor() {
        this.temperature = 0;
        this.damage = 0;
        this.isOn = false;
        this.reactor_extinguished = new Animation("sprites/reactor_extinguished.png");
        this.offAnimation = new Animation("sprites/reactor.png");
        this.normalAnimation = new Animation("sprites/reactor_on.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        this.hotAnimation = new Animation("sprites/reactor_hot.png", 80, 80, 0.05f, Animation.PlayMode.LOOP_PINGPONG);
        this.brokenAnimation = new Animation("sprites/reactor_broken.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        updateAnimation(temperature);
        devices = new HashSet<>();
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new PerpetualReactorHeating(1).scheduleFor(this);
    }

    public int getTemperature() {
        return temperature;
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public void turnOn() {
        if(!isFullyDamaged() && !wasExtinguished) {
            isOn = true;
            for (EnergyConsumer device : devices) {
                device.setPowered(true);
            }
            updateAnimation(temperature);
        }
    }

    @Override
    public void turnOff() {
        if(!isFullyDamaged()) {
            isOn = false;
            for (EnergyConsumer device : devices) {
                device.setPowered(false);
            }
            updateAnimation(temperature);
        }
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    public void increaseTemperature(int increment) {
        if (damage < 100 && increment > 0 && isOn) {
            addTemperature(increment);
            calculateDamage();
            limitTemperatureAndDamage();
            updateAnimation(temperature);
        }
    }

    private void addTemperature(int increment) {
        if (damage == 0 && temperature < 2000) {
            temperature += increment;
        } else if (damage < 33) {
            temperature += increment;
        } else if (damage >= 33 && damage <= 66) {
            temperature += (int) Math.ceil(increment * 1.5);
        } else if (damage > 66 && damage < 100) {
            temperature += increment * 2;
        }
    }

    private void calculateDamage() {
        if (temperature >= 2000 && temperature <= 6000 && damage < 100) {
            damage = (int) Math.floor((temperature - 2000) * (100.0f / 4000.0f));
        }
    }

    private void limitTemperatureAndDamage() {
        if (temperature >= 6000 || damage >= 100) {
            damage = 100;
            turnOff();
        }
    }

    public void decreaseTemperature(int decrement) {
        if (damage < 100 && decrement > 0 && isOn && temperature > 0) {
            if (damage < 50) {
                temperature -= decrement;
            } else if (damage < 100) {
                temperature -= decrement / 2;
            }
            updateAnimation(temperature);
        }
        if (temperature < 0) {
            temperature = 0;
        }
    }

    @Override
    public boolean repair() {
        if (damage > 0 && damage < 100) {
            int newDamage = damage - 50;
            decreaseDamage();

            int newTemperature = 2000 + newDamage*40;
            if (newTemperature < temperature) {
                temperature = newTemperature;
            }
            updateAnimation(temperature);
            return true;
        }
        updateAnimation(temperature);
        return false;
    }

    private void decreaseDamage() {
        damage -= 50;
        if (damage < 0) {
            damage = 0;
        }
        updateAnimation(temperature);
    }

    public boolean extinguish() {

        if (damage == 100) {
            temperature -= 4000;
            wasExtinguished = true;
            updateAnimation(temperature);
            return true;
        }
        return false;
    }

    private void updateAnimation(int temperature) {
        if (isOn && damage < 100) {
            setAnimationBasedOnTemperature(temperature);
        } else if (!isOn && damage < 100) {
            setAnimation(offAnimation);
        } else if (isFullyDamaged() && temperature >= 6000 && !wasExtinguished) {
            setAnimation(brokenAnimation);
        } else if (wasExtinguished) {
            setAnimation(reactor_extinguished);
        }
    }

    private void setAnimationBasedOnTemperature(int temperature) {
        if (temperature <= 4000) {
            setAnimation(normalAnimation);
        } else if (temperature < 6000) {
            setAnimation(hotAnimation);
        }
    }

    private boolean isFullyDamaged() {
        return damage == 100 && !isOn;
    }

    public void addDevice(EnergyConsumer device) {
        if (device !=
            null) { devices.add(device); if (isOn) { device.setPowered(true); }
        }
    }

    public void removeDevice(EnergyConsumer device) {
        if (device != null && devices.contains(device)) {
            device.setPowered(false);
            devices.remove(device);
        }
    }
}
