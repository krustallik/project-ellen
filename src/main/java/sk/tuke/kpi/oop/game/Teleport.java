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

    public void teleportPlayer(AbstractActor player) {
        if (destination != null && player != null && !recentlyTeleported) {
            if (isPlayerInTeleportArea(player)) {
                player.setPosition(
                    destination.getPosX() + destination.getWidth() / 2 - player.getWidth() / 2,
                    destination.getPosY() + destination.getHeight() / 2 - player.getHeight() / 2
                );

                recentlyTeleported = true;
                destination.recentlyTeleported = true;
            }
        }
    }

    private boolean isPlayerInTeleportArea(AbstractActor player) {
        float playerCenterX = player.getPosX() + player.getWidth() / 2;
        float playerCenterY = player.getPosY() + player.getHeight() / 2;

        return playerCenterX >= getPosX() && playerCenterX <= getPosX() + getWidth()
            && playerCenterY >= getPosY() && playerCenterY <= getPosY() + getHeight();
    }

    public void updateTeleportStatus(AbstractActor player) {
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
                teleportPlayer(player);
            }
        })).scheduleFor(this);
    }
}
