package sk.tuke.kpi.oop.game.tools;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Wrench extends BreakableTool  {

    public Wrench() {
        super(2);
        animation = new Animation("wrench/hammer.png");
        setAnimation(animation);

    }
    private Animation animation;
    @Override
    public void useWith(Actor actor) {
        super.useWith(actor);
    }
}
