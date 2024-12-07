package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.weapons.Fireable;
import sk.tuke.kpi.oop.game.characters.Armed;

public class Fire<A extends Armed> extends AbstractAction<A> {


    @Override
    public void execute(float deltaTime) {
        A armedActor = getActor();
        if (armedActor == null) {
            setDone(true);
            return;
        }

        Fireable bullet = armedActor.getFirearm().fire();
        if (bullet == null || !(bullet instanceof Movable)) {
            setDone(true);
            return;
        }

        Scene scene = armedActor.getScene();
        if (scene == null) {
            setDone(true);
            return;
        }

        scene.addActor((sk.tuke.kpi.gamelib.Actor) bullet, armedActor.getPosX(), armedActor.getPosY());

        Direction direction = Direction.fromAngle(armedActor.getAnimation().getRotation());

        new Move<>(direction, Float.MAX_VALUE).scheduleFor((Movable) bullet);

        setDone(true);
    }
}
