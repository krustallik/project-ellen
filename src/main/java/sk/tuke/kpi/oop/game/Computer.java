package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Computer extends AbstractActor {
    public Computer (){
        this.animation = new Animation("sprites/computer.png",80,48,0.2f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(animation);
    }
    Animation animation;

    public int add(int first, int second){
        return first + second;
    }
    public float add(float first, float second){
        return first + second;
    }
    public int sub(int first, int second){
        return first - second;
    }
    public float sub(float first, float second){
        return first - second;
    }


}
