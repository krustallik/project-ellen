package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Ripley;

public class Ammo extends AbstractActor implements Usable<Ripley> {
    private Animation animation;

    public Ammo() {
        this.animation = new Animation("sprites/ammo.png", 16, 16);
        setAnimation(animation);
    }

    @Override
    public void useWith(Ripley ripley) {
        if (ripley == null) return;

        int currentAmmo = ripley.getAmmo();
        int maxAmmo = 500;

        if (currentAmmo < maxAmmo) {
            ripley.setAmmo(Math.min(currentAmmo + 50, maxAmmo));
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
