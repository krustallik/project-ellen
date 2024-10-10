package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class FireExtinguisher extends AbstractActor {

    public FireExtinguisher(){
        this.animation = new Animation("sprites/extinguisher.png");
        this.usageCount = 1;
        setAnimation(animation);
    }

    private int usageCount;
    Animation animation;

    public void use(){
        this.usageCount -=1;
        if(usageCount<=0){
            Scene scene = this.getScene();
            assert scene != null;
            scene.removeActor(this);
        }
    }

    public int getUsageCount() {
        return usageCount;
    }
}
