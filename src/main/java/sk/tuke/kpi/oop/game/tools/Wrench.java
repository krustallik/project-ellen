package sk.tuke.kpi.oop.game.tools;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.DefectiveLight;

public class Wrench extends BreakableTool  {

    public Wrench() {
        super(2);
        Animation animation = new Animation("wrench/hammer.png");
        setAnimation(animation);

    }

    @Override
    public void useWith(Actor actor) {
        if (actor instanceof DefectiveLight) {
            DefectiveLight light = (DefectiveLight) actor;
            boolean repaired = light.repair();
            if (repaired) {
                super.useWith(actor);
            }
        }
    }

}
