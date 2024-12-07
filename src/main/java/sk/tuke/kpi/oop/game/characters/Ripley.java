package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.items.Backpack;
import sk.tuke.kpi.oop.game.weapons.Firearm;
import sk.tuke.kpi.oop.game.weapons.Gun;

public class Ripley extends AbstractActor implements Alive, Movable, Keeper,Armed  {
    private Firearm firearm;

    public static final Topic<Ripley> RIPLEY_DIED = Topic.create("ripley died", Ripley.class);
    private int ammo;
    private Animation animation;
    private final Backpack backpack;
    private final Health health;
    private boolean isDead;

    public Ripley() {
        super("Ellen");
        animation = new Animation("sprites/player.png", 32, 32, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(animation);
        health = new Health(100);
        backpack = new Backpack("Ripley's backpack", 10);
        isDead = false;
        this.firearm = new Gun(6, 12);


        health.onFatigued(() -> die());
    }

    @Override
    public int getSpeed() {
        return isDead ? 0 : 2;
    }


    @Override
    public Firearm getFirearm() {
        return firearm;
    }

    @Override
    public void setFirearm(Firearm weapon) {
        this.firearm = weapon;
    }

    @Override
    public void startedMoving(Direction direction) {
        if (isDead) return;

        Movable.super.startedMoving(direction);
        animation.setRotation(direction.getAngle());
        animation.play();
    }

    @Override
    public void stoppedMoving() {
        if (isDead) return;

        Movable.super.stoppedMoving();
        animation.stop();
    }

    public int getAmmo() {
        return ammo;
    }

    public void setAmmo(int ammo) {
        this.ammo = ammo;
    }

    @Override
    public Backpack getBackpack() {
        return backpack;
    }

    @Override
    public Health getHealth() {
        return health;
    }

    private void die() {
        if (isDead) return;

        isDead = true;
        animation = new Animation("sprites/player_die.png", 32, 32, 0.1f, Animation.PlayMode.ONCE);
        setAnimation(animation);
        animation.play();

        Scene scene = getScene();
        if (scene != null) {
            scene.cancelActions(this);
            scene.getMessageBus().publish(RIPLEY_DIED, this);
        }
    }
}
