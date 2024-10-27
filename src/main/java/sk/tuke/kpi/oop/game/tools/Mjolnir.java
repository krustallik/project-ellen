package sk.tuke.kpi.oop.game.tools;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Mjolnir extends Hammer {


    public Mjolnir() {
        super(4);
        setAnimation(new Animation("sprites/hammer.png"));
    }
    @Override
    public void useWith(Actor actor) {
        super.useWith(actor);
    }
}
