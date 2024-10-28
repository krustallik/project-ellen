package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.graphics.Animation;

public class Light extends Switchable implements EnergyConsumer{

    public Light(){
        this.lightOn = new Animation("sprites/light_on.png");
        this.lightOff = new Animation("sprites/light_off.png");
        super.turnOff();
        isElectricity = false;
        updateAnimation();
    }


    private Animation lightOn;
    private Animation lightOff;
    private boolean isElectricity;

    @Override
    public void turnOn(){
        super.turnOn();
        updateAnimation();
    }
    @Override
    public void turnOff(){
        super.turnOff();
        updateAnimation();
    }




//    public void toggle(){
//        isSwitchedOn = !isSwitchedOn;
//        updateAnimation();
//    }

    private void updateAnimation(){
        if(isElectricity) {
            if (isOn()) {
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
