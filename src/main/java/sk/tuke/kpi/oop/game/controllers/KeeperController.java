package sk.tuke.kpi.oop.game.controllers;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.actions.Drop;
import sk.tuke.kpi.oop.game.actions.Shift;
import sk.tuke.kpi.oop.game.actions.Take;

public class KeeperController implements KeyboardListener {
    private final Keeper keeper;

    public KeeperController(@NotNull Keeper keeper) {
        this.keeper = keeper;
    }

    @Override
    public void keyPressed(Input.Key key) {
        if (keeper == null || keeper.getScene() == null) {
            return;
        }

        switch (key) {
            case ENTER:
                new Take().scheduleFor(keeper);
                break;

            case BACKSPACE:
                new Drop().scheduleFor(keeper);
                break;

            case S:
                new Shift().scheduleFor(keeper);
                break;

            default:
                break;
        }
    }

}
