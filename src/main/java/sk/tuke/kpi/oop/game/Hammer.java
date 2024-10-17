package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Hammer extends AbstractActor {

    public Hammer(){
        this.usageCount = 1;
        this.animation =new Animation("sprites/hammer.png");
        setAnimation(animation);
    }


    private Animation animation;
    private int usageCount;

    public void setUsageCount(int usageCount) {
        this.usageCount = usageCount;
    }

    public int getUsageCount() {
        return usageCount;
    }

    public void use(){
        this.usageCount -=1;
        if(usageCount<=0){
            Scene scene = this.getScene();
            assert scene != null;
            scene.removeActor(this);
        }
    }
}
