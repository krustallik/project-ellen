package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Light extends Switchable implements EnergyConsumer{

    public Light(){
        this.lightOn = new Animation("sprites/light_on.png");
        this.lightOff = new Animation("sprites/light_off.png");
        isSwitchedOn= false;
        isElectricity = false;
        updateAnimation();
    }


    private Animation lightOn;
    private Animation lightOff;
    private boolean isElectricity;

    @Override
    public void turnOn(){
        isSwitchedOn = true;
        updateAnimation();
    }
    @Override
    public void turnOff(){
        isSwitchedOn = false;
        updateAnimation();
    }
    @Override
    public boolean isOn(){
        return isSwitchedOn;
    }



//    public void toggle(){
//        isSwitchedOn = !isSwitchedOn;
//        updateAnimation();
//    }

    private void updateAnimation(){
        if(isElectricity) {
            if (isSwitchedOn) {
                setAnimation(lightOn);
            } else {
                setAnimation(lightOff);
            }
        }
        else{
            setAnimation(lightOff);
        }
    }

    @Override
    public void setPowered(boolean power) {
        this.isElectricity = power;
        updateAnimation();
    }
}
