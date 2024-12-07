package sk.tuke.kpi.oop.game.behaviours;

import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;

import java.util.Random;

public class RandomlyMoving implements Behaviour<Movable> {
    private final Random random;

    public RandomlyMoving() {
        this.random = new Random();
    }

    @Override
    public void setUp(Movable actor) {
        if (actor == null) return;

        new Loop<>(
            new ActionSequence<>(
                new Wait<>(1f),
                new Move<>(randomDirection(), Float.MAX_VALUE)
            )
        ).scheduleFor(actor);
    }


    private Direction randomDirection() {
        Direction[] directions = Direction.values();
        return directions[random.nextInt(directions.length)];
    }
}
