package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.framework.AbstractActor;

public class Teleport extends AbstractActor {
    private Teleport destination;
    private boolean recentlyTeleported;
    private Player player;

    public Teleport(Teleport destination) {
        this.destination = destination;
        this.recentlyTeleported = false;
        setAnimation(new Animation("sprites/lift.png"));
    }

    public Teleport() {
        this.destination = null;
        this.recentlyTeleported = false;
        setAnimation(new Animation("sprites/lift.png"));
    }

    public Teleport getDestination() {
        return destination;
    }

    public void setDestination(Teleport destination) {
        if (destination != this) {
            this.destination = destination;
        }
    }

    public void teleport(Player player) {
        destination.teleportPlayer(player);
    }
    public void teleportPlayer(Player player){


        int newPlayerPosX = getPosX() + (getWidth() - player.getWidth()) / 2;
        int newPlayerPosY = getPosY() + (getHeight() - player.getHeight()) / 2;
        player.setPosition(newPlayerPosX, newPlayerPosY);

        int playerCenterX = player.getPosX() + player.getWidth() / 2;
        int playerCenterY = player.getPosY() + player.getHeight() / 2;
        int teleportCenterX = getPosX() + getWidth() / 2;
        int teleportCenterY = getPosY() + getHeight() / 2;

        System.out.println("Player new position: (" + player.getPosX() + ", " + player.getPosY() + ")");
        System.out.println("Player center: (" + playerCenterX + ", " + playerCenterY + ")");
        System.out.println("Teleport center: (" + teleportCenterX + ", " + teleportCenterY + ")");

        recentlyTeleported = true;
    }

    private boolean isPlayerInTeleportArea(Player player) {
        float playerCenterX = player.getPosX() + player.getWidth() / 2;
        float playerCenterY = player.getPosY() + player.getHeight() / 2;

        return playerCenterX >= getPosX() && playerCenterX <= getPosX() + getWidth()
            && playerCenterY >= getPosY() && playerCenterY <= getPosY() + getHeight();
    }

    public void updateTeleportStatus(Player player) {
        if (!isPlayerInTeleportArea(player)) {
            recentlyTeleported = false;
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        player = getScene().getFirstActorByType(Player.class);
        new Loop<>(new Invoke<>(() -> {
            if (player != null) {
                updateTeleportStatus(player);
                if (destination != null && !recentlyTeleported && isPlayerInTeleportArea(player)) {
                    teleport(player);
                    updateTeleportStatus(player);
                }
            }
        })).scheduleFor(this);
    }
}
