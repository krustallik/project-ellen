package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Light extends AbstractActor {

    public Light(){
        this.lightOn = new Animation("sprites/light_on.png");
        this.lightOff = new Animation("sprites/light_off.png");
        isSwitchedOn= false;
        isElectricity = false;
        updateAnimation();
    }


    private Animation lightOn;
    private Animation lightOff;
    private boolean isSwitchedOn;
    private boolean isElectricity;

    public void setElectricityFlow(boolean isElectricity){
        this.isElectricity = isElectricity;
        updateAnimation();
    }

    public void toggle(){
        isSwitchedOn = !isSwitchedOn;
        updateAnimation();
    }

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
}
