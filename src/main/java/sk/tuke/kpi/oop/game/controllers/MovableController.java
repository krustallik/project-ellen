package sk.tuke.kpi.oop.game.controllers;

import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MovableController implements KeyboardListener {
    private final Map<Input.Key, Direction> keyDirectionMap = Map.ofEntries(
        Map.entry(Input.Key.UP, Direction.NORTH),
        Map.entry(Input.Key.RIGHT, Direction.EAST),
        Map.entry(Input.Key.DOWN, Direction.SOUTH),
        Map.entry(Input.Key.LEFT, Direction.WEST),
        Map.entry(Input.Key.W, Direction.NORTH),
        Map.entry(Input.Key.D, Direction.EAST),
        Map.entry(Input.Key.S, Direction.SOUTH),
        Map.entry(Input.Key.A, Direction.WEST)
    );


    private final Movable actor;
    private Move<Movable> currentMove;
    private final Set<Direction> activeDirections;

    public MovableController(Movable actor) {
        this.actor = actor;
        this.activeDirections = new HashSet<>();
    }

    @Override
    public void keyPressed(Input.Key key) {
        if (keyDirectionMap.containsKey(key)) {
            Direction direction = keyDirectionMap.get(key);

            activeDirections.add(direction);

            Direction combinedDirection = calculateCombinedDirection();

            if (currentMove != null) {
                currentMove.stop();
            }

            if (combinedDirection != Direction.NONE) {
                currentMove = new Move<>(combinedDirection, Float.MAX_VALUE);
                actor.getScene().scheduleAction(currentMove, actor);
            }
        }
    }

    @Override
    public void keyReleased(Input.Key key) {
        if (keyDirectionMap.containsKey(key)) {
            Direction direction = keyDirectionMap.get(key);

            activeDirections.remove(direction);

            Direction combinedDirection = calculateCombinedDirection();

            if (currentMove != null) {
                currentMove.stop();
                currentMove = null;
            }

            if (combinedDirection != Direction.NONE) {
                currentMove = new Move<>(combinedDirection, Float.MAX_VALUE);
                actor.getScene().scheduleAction(currentMove, actor);
            }
        }
    }

    private Direction calculateCombinedDirection() {
        return activeDirections.stream()
            .reduce(Direction.NONE, Direction::combine);
    }
}
