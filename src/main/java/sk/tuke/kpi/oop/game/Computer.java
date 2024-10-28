package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Computer extends AbstractActor implements EnergyConsumer {
    private boolean isPowered;
    public Computer (){
        isPowered = false;
        this.animation = new Animation("sprites/computer.png",80,48,0.2f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(animation);
        animation.pause();
    }
   private Animation animation;

    public int add(int first, int second){
        if(isPowered) {
            return first + second;
        }
        else {
            return 0;
        }
    }
    public float add(float first, float second){
        if(isPowered) {
            return first + second;
        }
        else {
            return 0;
        }
    }
    public int sub(int first, int second){
        if(isPowered) {
            return first - second;
        }
        else {
            return 0;
        }
    }
    public float sub(float first, float second){
        if(isPowered) {
            return first - second;
        }
        else {
            return 0;
        }
    }


    @Override
    public void setPowered(boolean power) {
        isPowered = power;
        updateAnimation();
    }

    private void updateAnimation(){
        if(isPowered){
            animation.play();
        }
        else {
            animation.pause();
        }
    }
}
