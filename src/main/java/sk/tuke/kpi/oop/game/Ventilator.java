package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.messages.Topic;

public class Ventilator extends AbstractActor implements Repairable {
    public static final Topic<Ventilator> VENTILATOR_REPAIRED = Topic.create("ventilator repaired", Ventilator.class);
    private final Animation animation;
    private boolean isRepaired;

    public Ventilator() {
        this.animation = new Animation("sprites/ventilator.png", 32, 32, 0.1f, Animation.PlayMode.LOOP);
        setAnimation(animation);
        animation.stop();
        isRepaired = false;
    }

    @Override
    public boolean repair() {
        if (!isRepaired) {
            isRepaired = true;
            animation.play();

            Scene scene = getScene();
            if (scene != null) {
                scene.getMessageBus().publish(VENTILATOR_REPAIRED, this);
            }
            return true;
        }
        return false;
    }
}
