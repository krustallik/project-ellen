package sk.tuke.kpi.oop.game.actions;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.items.Collectible;

public class Take extends AbstractAction<Keeper> {
    @Override
    public void execute(float deltaTime) {
        Keeper keeper = getActor();
        if (keeper == null) {
            setDone(true);
            return;
        }

        Collectible collectible = keeper.getScene().getActors().stream()
            .filter(actor -> actor instanceof Collectible)
            .filter(actor -> keeper.intersects(actor))
            .map(actor -> (Collectible) actor)
            .findFirst()
            .orElse(null);

        if (collectible != null) {
            try {
                keeper.getBackpack().add(collectible);
                keeper.getScene().removeActor(collectible);
            } catch (IllegalStateException exception) {
                int x = 300, y = 300;
                keeper.getScene().getGame().getOverlay()
                    .drawText(exception.getMessage(), x, y)
                    .showFor(2);
            }
        }

        setDone(true);
    }
}
