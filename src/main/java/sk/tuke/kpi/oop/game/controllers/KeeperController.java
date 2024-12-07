package sk.tuke.kpi.oop.game.controllers;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.actions.Drop;
import sk.tuke.kpi.oop.game.actions.Shift;
import sk.tuke.kpi.oop.game.actions.Take;
import sk.tuke.kpi.oop.game.actions.Use;
import sk.tuke.kpi.oop.game.items.Usable;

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
                handleTake();
                break;

            case BACKSPACE:
                handleDrop();
                break;

            case S:
                handleShift();
                break;

            case U:
                handleUseNearby();
                break;

            case B:
                handleUseBackpack();
                break;

            default:
                break;
        }


    }
    private void handleTake() {
        new Take<Keeper>().scheduleFor(keeper);
    }

    private void handleDrop() {
        new Drop<Keeper>().scheduleFor(keeper);
    }

    private void handleShift() {
        new Shift<Keeper>().scheduleFor(keeper);
    }

    private void handleUseNearby() {
        Actor usableActor = keeper.getScene().getActors().stream()
            .filter(actor -> actor instanceof Usable<?>)
            .filter(actor -> actor.intersects(keeper))
            .findFirst()
            .orElse(null);

        if (usableActor != null) {
            Usable<?> usable = (Usable<?>) usableActor;
            new Use<>(usable).scheduleForIntersectingWith(keeper);
        }
    }

    private void handleUseBackpack() {
        if (keeper.getBackpack().peek() instanceof Usable) {
            Use<?> use = new Use<>((Usable<?>) keeper.getBackpack().peek());
            use.scheduleForIntersectingWith(keeper);
        }
    }

}
