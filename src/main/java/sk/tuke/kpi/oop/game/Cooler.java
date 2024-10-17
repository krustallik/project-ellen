package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Cooler extends AbstractActor {
    private boolean isCoolerOn;
    public  Cooler( Reactor reactor){
        this.reactor = reactor;
        animation = new Animation("sprites/fan.png",  32,32, 0.2f,Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(animation);
        this.turnOn();
    }

    Reactor reactor;
    Animation animation;

    public void turnOn(){
        isCoolerOn = true;
        animation.play();
    }
    public void turnOff(){
        isCoolerOn = false;
        animation.stop();
    }

    public boolean isOn(){
        return isCoolerOn;
    }

    protected void coolReactor(){
        if(isCoolerOn) {
            reactor.decreaseTemperature(1);
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);

        new Loop<>(new Invoke<>(this::coolReactor)).scheduleFor(this);

    }
}
