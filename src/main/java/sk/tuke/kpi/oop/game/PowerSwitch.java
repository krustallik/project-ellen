package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class PowerSwitch extends AbstractActor {

    public PowerSwitch(Switchable devive){
        setAnimation(animation);
        this.devive = devive;
    }
    private Switchable devive;
    private Animation animation= new Animation("sprites/switch.png");;

    public Switchable getDevice(){
        return this.devive;
    }

    public void switchOn(){
        devive.turnOn();
    }

    public void switchOff(){
        devive.turnOff();
    }
}
