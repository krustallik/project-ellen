package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Mjolnir extends BreakableTool {


    public Mjolnir() {
        super(4);
        setAnimation(new Animation("sprites/hammer.png"));
    }
    @Override
    public void use() {
        super.use();
    }
}
