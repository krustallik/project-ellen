package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Ripley;

public class Energy extends AbstractActor implements Usable<Ripley> {
    private Animation animation;
    public Energy(){
        this.animation = new Animation("sprites/energy.png");
        setAnimation(animation);
    }
    @Override
    public void useWith(Ripley player) {
        if(player.getEnergy() != 100) {
            player.setEnergy(100);
            Scene scene = this.getScene();
            if (scene != null) {
                scene.removeActor(this);
            }
        }
    }

    @Override
    public Class<Ripley> getUsingActorClass() {
        return Ripley.class;
    }


}
