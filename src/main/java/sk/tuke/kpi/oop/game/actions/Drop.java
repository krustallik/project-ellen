package sk.tuke.kpi.oop.game.actions;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.items.Collectible;

public class Drop extends AbstractAction<Keeper> {
    @Override
    public void execute(float deltaTime) {
        Keeper keeper = getActor();
        if (keeper == null) {
            setDone(true);
            return;
        }

        Collectible collectible = keeper.getBackpack().peek();
        if (collectible != null) {
            keeper.getBackpack().remove(collectible);

            int x = keeper.getPosX() + keeper.getWidth() / 2 - collectible.getWidth() / 2;
            int y = keeper.getPosY() + keeper.getHeight() / 2 - collectible.getHeight() / 2;
            keeper.getScene().addActor(collectible, x, y);
        }

        setDone(true);
    }
}
