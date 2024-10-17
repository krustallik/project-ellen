package sk.tuke.kpi.oop.game.tools;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;

public abstract  class  BreakableTool extends AbstractActor {

    public BreakableTool(int remainingUses ){
        this.remainingUses = remainingUses;
    }
    private int remainingUses;

    public int getRemainingUses() {
        return remainingUses;
    }

    public void use(){
        this.remainingUses -=1;
        if(remainingUses<=0){
            Scene scene = this.getScene();
            assert scene != null;
            scene.removeActor(this);
        }
    }
}
