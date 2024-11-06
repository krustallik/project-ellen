package sk.tuke.kpi.oop.game.scenarios;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.SceneListener;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.actions.Move;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.MovableController;

public class FirstSteps implements SceneListener {

    @Override
    public void sceneInitialized(@NotNull Scene scene) {
        SceneListener.super.sceneInitialized(scene);

        Ripley ripley = new Ripley();
        scene.addActor(ripley,-100,-100);

        MovableController movableController = new MovableController(ripley);

        Input input = scene.getInput();
        input.registerListener(movableController);

        //Move<Ripley> moveAction2 = new Move<>(Direction.SOUTH, 5);
        //scene.scheduleAction(moveAction2, ripley);
    }
}
