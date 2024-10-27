package sk.tuke.kpi.oop.game.tools;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Hammer extends BreakableTool {


    public Hammer() {
        super(1);
        setAnimation(new Animation("sprites/hammer.png"));
    }

    public Hammer(int temainingUses) {
        super(temainingUses);
        setAnimation(new Animation("sprites/hammer.png"));
    }

    @Override
    public void useWith(Actor actor) {
        super.useWith(actor);
    }
}
