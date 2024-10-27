package sk.tuke.kpi.oop.game.tools;

import sk.tuke.kpi.gamelib.graphics.Animation;

public class Wrench extends BreakableTool  {

    public Wrench() {
        super(2);
        setAnimation(animation);

    }
    private Animation animation = new Animation("wrench/hammer.png");

}
