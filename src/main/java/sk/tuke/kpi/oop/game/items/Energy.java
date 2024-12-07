package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Alive;

public class Energy extends AbstractActor implements Usable<Alive> {
    private final Animation animation;

    public Energy() {
        this.animation = new Animation("sprites/energy.png");
        setAnimation(animation);
    }

    @Override
    public void useWith(Alive actor) {
        if (actor != null && actor.getHealth() != null && actor.getHealth().getValue() < 100) {
            actor.getHealth().restore();
            Scene scene = this.getScene();
            if (scene != null) {
                scene.removeActor(this);
            }
        }
    }

    @Override
    public Class<Alive> getUsingActorClass() {
        return Alive.class;
    }
}
