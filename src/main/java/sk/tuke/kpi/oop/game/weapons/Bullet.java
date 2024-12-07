package sk.tuke.kpi.oop.game.weapons;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.characters.Alive;

public class Bullet extends AbstractActor implements Movable, Fireable {
    private static final int SPEED = 4;

    public Bullet() {
        setAnimation(new Animation("sprites/bullet.png", 16, 16));
    }

    @Override
    public int getSpeed() {
        return SPEED;
    }

    @Override
    public void collidedWithWall() {
        Scene scene = getScene();
        if (scene != null) {
            scene.removeActor(this);
        }
    }

    @Override
    public void startedMoving(Direction direction) {
        getAnimation().setRotation(direction.getAngle());
    }

    public void act() {

        Scene scene = getScene();
        if (scene == null) return;

        for (Actor actor : scene.getActors()) {
            if (actor instanceof Alive  && intersects(actor)) {
                ((Alive) actor).getHealth().drain(15);
                scene.removeActor(this);
                return;
            }
        }
    }
}
