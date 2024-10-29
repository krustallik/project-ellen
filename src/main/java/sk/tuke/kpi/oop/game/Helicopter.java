package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

import java.util.Objects;

public class Helicopter extends AbstractActor {

    private Player player;

    public Helicopter() {
        this(null);
    }

    public Helicopter(Player player) {
        this.player = player;
        setAnimation(new Animation("sprites/heli.png", 64, 64, 0.2f, Animation.PlayMode.LOOP_PINGPONG));
    }

    public void searchAndDestroy() {
        int playerCoordinateX;
        int playerCoordinateY;
        int moveY;
        int moveX;
        //Scene scene = this.getScene();

        Player player = Objects.requireNonNull(getScene()).getFirstActorByType(Player.class);
        if (player == null || player.getScene() == null) {
            return;
        }


        playerCoordinateX = player.getPosX();
        playerCoordinateY = player.getPosY();

        moveX = (playerCoordinateX > this.getPosX()) ? 1 : -1;
        moveY = (playerCoordinateY > this.getPosY()) ? 1 : -1;

        if(getPosX() !=0 && getPosY() !=0) {

            this.setPosition(this.getPosX() + moveX, this.getPosY() + moveY);

            if (this.intersects(player)) {
                player.setEnergy(player.getEnergy() - 1);
            }
        }
    }

    @Override
    public void addedToScene(Scene scene) {
        super.addedToScene(scene);

        if (player == null) {
            player = scene.getFirstActorByType(Player.class);
        }

        new Loop<>(new Invoke<>(this::searchAndDestroy)).scheduleFor(this);
    }
}
