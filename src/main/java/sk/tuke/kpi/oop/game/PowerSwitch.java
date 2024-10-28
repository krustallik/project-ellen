package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class PowerSwitch extends AbstractActor {

    private Switchable devive;
    private Animation animation = new Animation("sprites/switch.png");

    public PowerSwitch(Switchable devive) {
        setAnimation(animation);
        this.devive = devive;
    }

    public Switchable getDevice() {
        return this.devive;
    }

    public void switchOn() {
        if (devive != null) {
            devive.turnOn();
        }
    }

    public void switchOff() {
        if (devive != null) {
            devive.turnOff();
        }
    }
}
