package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;

public abstract class Switchable extends AbstractActor {
    protected boolean isSwitchedOn;
    void turnOn(){
        isSwitchedOn = true;
    }
    void turnOff(){
        isSwitchedOn = false;
    }

    boolean isOn(){
        return isSwitchedOn;
    }
}
