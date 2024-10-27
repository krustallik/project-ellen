package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.actions.PerpetualReactorHeating;
import sk.tuke.kpi.oop.game.tools.FireExtinguisher;

import java.util.HashSet;
import java.util.Set;

public class Reactor extends Switchable implements Repairable  {

    public Reactor(){
        this.temperature = 0;
        this.damage = 0;
        this.isSwitchedOn = false;
        this.reactor_extinguished = new Animation("sprites/reactor_extinguished");
        this.offAnimation = new Animation("sprites/reactor.png");
        this.normalAnimation = new Animation("sprites/reactor_on.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        this.hotAnimation = new Animation("sprites/reactor_hot.png", 80, 80, 0.05f, Animation.PlayMode.LOOP_PINGPONG);
        this.brokenAnimation = new Animation("sprites/reactor_broken.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        updateAnimation(temperature);
        devices = new HashSet<>();
    }
    private int temperature;
    private int damage;
    private Set<EnergyConsumer> devices;

    private Animation normalAnimation;
    private Animation hotAnimation;
    private Animation brokenAnimation;
    private Animation offAnimation;
    private Animation reactor_extinguished;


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
        isSwitchedOn = true;
        for (EnergyConsumer device : devices) {
            device.setPowered(true);
        }
        updateAnimation(temperature);
    }
    @Override
    public void turnOff() {
        isSwitchedOn = false;
        for (EnergyConsumer device : devices) {
            device.setPowered(false);
        }
        updateAnimation(temperature);
    }
    @Override
    public boolean isOn(){
        return isSwitchedOn;
    }

    public void increaseTemperature(int increment) {
        if (damage < 100 && increment > 0 && isSwitchedOn) {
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
            temperature = 6000;
            damage = 100;
            isSwitchedOn = false;
            for (EnergyConsumer device : devices) {
                device.setPowered(false);
            }
        }
    }




    public void decreaseTemperature(int decrement){
        if(damage < 100 && decrement >0 && isSwitchedOn && temperature>0) {
            if (damage < 50) {
                temperature -= decrement;
            } else if (damage < 100) {
                temperature -= decrement / 2;
            }
            updateAnimation(temperature);
        }
        if(temperature<0){
            temperature=0; //abz nestalo sa nieco hranicne ako -1
        }
    }

    @Override
    public boolean repair(){
        if(damage > 0 && damage <100){
            decreaseDamage();

            int newDamage = damage - 50;
            int newTemperature = (int) (2000 + newDamage * (4000.0 / 100.0));

            if(newTemperature < temperature){
                temperature = newTemperature;
            }

            updateAnimation(temperature);
            return true;
        }
        return false;
    }

    private void decreaseDamage(){

        damage -=50;
        if(damage<0){
            damage=0;
        }
        updateAnimation(temperature);
    }

    public boolean extinguish(FireExtinguisher fireExtinguisher){
        if(damage == 100) {
            fireExtinguisher.useWith(this);
            temperature -= 4000;
            updateAnimation(temperature);
            return true;
        }
        else {
            return false;
        }
    }

    private void updateAnimation(int temperature) {
        if (isSwitchedOn && damage < 100) {
            setAnimationBasedOnTemperature(temperature);
        } else if (!isSwitchedOn && damage < 100) {
            setAnimation(offAnimation);
        } else if (isFullyDamaged() && temperature == 6000) {
            setAnimation(brokenAnimation);
        } else {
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
        return damage == 100 && !isSwitchedOn;
    }



    public void addDevice(EnergyConsumer device) {
        if (device != null) {
            devices.add(device);
            if (isSwitchedOn) {
                device.setPowered(true);
            }
        }
    }

    public void removeDevice(EnergyConsumer device) {
        if (device != null && devices.contains(device)) {
            device.setPowered(false);
            devices.remove(device);
        }
    }

}
