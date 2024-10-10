package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Controller extends AbstractActor {

    public Controller(Reactor reactor){
        this.animation =new Animation("sprites/switch.png");
        setAnimation(animation);
        this.reactor = reactor;
    }
    Reactor reactor;
    private Animation animation;

    public void toggle(){
        if(reactor.isRunning()){
            reactor.turnOff();
        }
        else{
            reactor.turnOn();
        }
    }
}
