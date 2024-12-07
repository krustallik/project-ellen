package sk.tuke.kpi.oop.game.actions;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.weapons.Fireable;
import sk.tuke.kpi.oop.game.characters.Armed;

public class Fire extends AbstractAction<Armed> {
    @Override
    public void execute(float deltaTime) {
        Armed armedActor = getActor();
        if (armedActor == null) {
            setDone(true);
            return;
        }

        Fireable bullet = armedActor.getFirearm().fire();
        if (bullet == null) {
            setDone(true);
            return;
        }

        Scene scene = armedActor.getScene();
        if (scene == null) {
            setDone(true);
            return;
        }

        scene.addActor((Actor) bullet, armedActor.getPosX(), armedActor.getPosY());

        Direction direction = Direction.fromAngle(armedActor.getAnimation().getRotation());

        new sk.tuke.kpi.oop.game.actions.Move<>(direction, Float.MAX_VALUE).scheduleFor((Movable) bullet);

        setDone(true);
    }
}
