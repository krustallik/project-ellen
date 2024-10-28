package sk.tuke.kpi.oop.game.tools;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Reactor;

public class FireExtinguisher extends BreakableTool {

    public FireExtinguisher() {
        super(1);
        setAnimation(new Animation("sprites/extinguisher.png"));
    }

    @Override
    public void useWith(Actor actor) {
        if (actor instanceof Reactor) {
            Reactor reactor = (Reactor) actor;
            boolean repaired = reactor.extinguish();
            if (repaired) {
                super.useWith(actor);
            }
        }
    }
}
