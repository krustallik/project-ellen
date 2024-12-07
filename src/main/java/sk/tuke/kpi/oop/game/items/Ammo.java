package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.characters.Armed;
import sk.tuke.kpi.oop.game.weapons.Firearm;

public class Ammo extends AbstractActor implements Usable<Armed> {
    private final Animation animation;

    public Ammo() {
        this.animation = new Animation("sprites/ammo.png", 16, 16);
        setAnimation(animation);
    }

    @Override
    public void useWith(Armed armedActor) {
        if (armedActor == null) return;

        Firearm firearm = armedActor.getFirearm();
        if (firearm == null) return;


        firearm.reload(50);
        Scene scene = this.getScene();
        assert scene != null;
        scene.removeActor(this);

    }
    @Override
    public Class<Armed> getUsingActorClass() {
        return Armed.class;
    }
}
