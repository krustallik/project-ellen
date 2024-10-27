package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Helicopter extends AbstractActor {

    public Helicopter(Player player) {
        this.player = player;
        setAnimation(new Animation("sprites/heli.png",64,64,0.2f, Animation.PlayMode.LOOP_PINGPONG));
    }
    private Player player;

    public void searchAndDestroy() {
        int playerCoordinateX;
        int playerCoordinateY;
        int moveY;
        int moveX;
        Scene scene = this.getScene();
        if (player == null && scene != null) {
            player = scene.getFirstActorByType(Player.class);
        }

        if (player != null) {
            playerCoordinateX = player.getPosX();
            playerCoordinateY = player.getPosY();

            moveX = (playerCoordinateX > this.getPosX()) ? 1 : -1;
            moveY = (playerCoordinateY > this.getPosY()) ? 1 : -1;

            this.setPosition(this.getPosX()+moveX,this.getPosY()+moveY);

            if(this.intersects(player)){
                player.setEnergy(player.getEnergy()-1);
                if(player.getEnergy()<=0){
                    //
                }
            }
        }
        else {
            System.out.println("Player not found!");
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
