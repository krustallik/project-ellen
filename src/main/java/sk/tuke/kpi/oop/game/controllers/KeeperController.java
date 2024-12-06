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
import sk.tuke.kpi.oop.game.items.Collectible;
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
                new Take().scheduleFor(keeper);
                break;

            case BACKSPACE:
                new Drop().scheduleFor(keeper);
                break;

            case S:
                new Shift().scheduleFor(keeper);
                break;
            case U:
                Actor usableActor = keeper.getScene().getActors().stream()
                    .filter(actor -> actor instanceof Usable<?>)
                    .filter(actor -> actor.intersects(keeper))
                    .findFirst()
                    .orElse(null);

                if (usableActor != null) {
                    Usable<?> usable = (Usable<?>) usableActor;
                    new Use<>(usable).scheduleForIntersectingWith(keeper);
                }
                break;
            case B:
                if (keeper.getBackpack() != null && keeper.getBackpack().peek() != null) {
                    Collectible backpackItem = keeper.getBackpack().peek();
                    if (backpackItem instanceof Usable<?>) {
                        Usable<Actor> usableBackpackItem = (Usable<Actor>) backpackItem;
                        new Use<>(usableBackpackItem).scheduleForIntersectingWith(keeper);
                    }
                }

            default:
                break;
        }
    }

}
