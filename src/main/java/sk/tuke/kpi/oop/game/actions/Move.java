package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.actions.Action;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;

public class Move<T extends Movable> implements Action<T> {
    private T actor;
    private final Direction direction;
    private final float duration;
    private float elapsedTime;
    private boolean isDone;
    private boolean started;

    public Move(Direction direction, float duration) {
        this.direction = direction;
        this.duration = duration;
        this.elapsedTime = 0;
        this.isDone = false;
        this.started = false;
    }

    public Move(Direction direction) {
        this(direction, 0);  // Set duration to zero for one-step movement
    }

    @Override
    public T getActor() {
        return actor;
    }

    @Override
    public void setActor(T actor) {
        this.actor = actor;
    }

    @Override
    public boolean isDone() {
        return isDone;
    }

    @Override
    public void reset() {
        this.elapsedTime = 0;
        this.isDone = false;
        this.started = false;
    }

    public void stop() {
        if (!isDone && actor != null) {
            isDone = true;
            actor.stoppedMoving();
        }
    }

    @Override
    public void execute(float deltaTime) {
        if (isDone || actor == null) return;

        if (!started) {
            actor.startedMoving(direction);
            started = true;
        }

        float moveX = direction.getDx() * actor.getSpeed() * deltaTime;
        float moveY = direction.getDy() * actor.getSpeed() * deltaTime;
        actor.setPosition((int) (actor.getPosX() + moveX), (int) (actor.getPosY() + moveY));

        elapsedTime += deltaTime;

        if (Math.abs(elapsedTime - duration) < 1e-5 || elapsedTime > duration) {
            stop();
        }
    }
}
