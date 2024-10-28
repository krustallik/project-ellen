package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Light extends AbstractActor implements Switchable, EnergyConsumer {

    private Animation lightOn;
    private Animation lightOff;
    private boolean isElectricity;
    private boolean isOn;

    public Light() {
        this.lightOn = new Animation("sprites/light_on.png");
        this.lightOff = new Animation("sprites/light_off.png");
        this.isOn = false;
        this.isElectricity = false;
        updateAnimation();
    }

    @Override
    public void turnOn() {
        isOn = true;
        updateAnimation();
    }

    @Override
    public void turnOff() {
        isOn = false;
        updateAnimation();
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    public void toggle() {
        if (isOn) {
            turnOff();
        } else {
            turnOn();
        }
    }

    private void updateAnimation() {
        if (isElectricity) {
            if (isOn) {
                setAnimation(lightOn);
            } else {
                setAnimation(lightOff);
            }
        } else {
            setAnimation(lightOff);
        }
    }

    @Override
    public void setPowered(boolean power) {
        this.isElectricity = power;
        updateAnimation();
    }
}
