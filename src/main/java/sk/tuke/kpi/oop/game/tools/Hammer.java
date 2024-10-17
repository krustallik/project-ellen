package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Hammer extends BreakableTool {

    public Hammer() {
        super(1);
        setAnimation(new Animation("sprites/hammer.png"));
    }
    @Override
    public void use() {
        super.use();
    }
}
