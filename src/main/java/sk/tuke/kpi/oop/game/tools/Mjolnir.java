package sk.tuke.kpi.oop.game.tools;

import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.tools.BreakableTool;

public class Mjolnir extends Hammer {


    public Mjolnir() {
        super(4);
        setAnimation(new Animation("sprites/hammer.png"));
    }
    @Override
    public void use() {
        super.use();
    }
}
