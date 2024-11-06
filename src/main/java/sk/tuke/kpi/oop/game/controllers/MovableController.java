package sk.tuke.kpi.oop.game.controllers;

import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;

import java.util.Map;

public class MovableController implements KeyboardListener {
    private final Map<Input.Key, Direction> keyDirectionMap = Map.ofEntries(
        Map.entry(Input.Key.UP, Direction.NORTH),
        Map.entry(Input.Key.RIGHT, Direction.EAST),
        Map.entry(Input.Key.DOWN, Direction.SOUTH),
        Map.entry(Input.Key.LEFT, Direction.WEST)
    );

    private final Movable actor;
    private Move<Movable> currentMove;

    public MovableController(Movable actor) {
        this.actor = actor;
    }

    @Override
    public void keyPressed(Input.Key key) {
        if (keyDirectionMap.containsKey(key)) {
            Direction direction = keyDirectionMap.get(key);

            // Stop the current move if it exists
            if (currentMove != null) {
                currentMove.stop();
            }

            // Create and schedule a new move action
            currentMove = new Move<>(direction, Float.MAX_VALUE);
            actor.getScene().scheduleAction(currentMove, actor);
        }
    }

    @Override
    public void keyReleased(Input.Key key) {
        if (keyDirectionMap.containsKey(key) && currentMove != null) {
            currentMove.stop();
            currentMove = null;
        }
    }
}
