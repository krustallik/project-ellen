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

public class Ripley extends AbstractActor implements Actor, Movable, Keeper {

    public static final Topic<Ripley> RIPLEY_DIED = Topic.create("ripley died", Ripley.class); // Téma pre smrť Ripleyovej
    private int speed;
    private int ammo;
    private Animation animation;
    private int energy;
    private Backpack backpack;
    private boolean isDead;

    public Ripley() {
        super("Ellen");
        animation = new Animation("sprites/player.png", 32, 32, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(animation);
        speed = 2;
        this.energy = 100;
        this.isDead = false;
        backpack = new Backpack("Ripley's backpack", 10);
    }

    @Override
    public int getSpeed() {
        return speed;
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

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        if (isDead) return;

        this.energy = energy;

        if (this.energy <= 0) {
            die();
        }
    }

    private void die() {
        if (isDead) return;

        isDead = true;
        animation = new Animation("sprites/player_die.png", 32, 32, 0.1f, Animation.PlayMode.ONCE);
        setAnimation(animation);
        animation.play();

        Scene scene = getScene();
        if (scene != null) {
            scene.getMessageBus().publish(RIPLEY_DIED, this);
        }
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
}
