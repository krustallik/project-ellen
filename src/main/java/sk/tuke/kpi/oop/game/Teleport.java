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
        this(null);
    }

    public Teleport getDestination() {
        return destination;
    }

    public void setDestination(Teleport destination) {
        if (destination != this) {
            this.destination = destination;
        }
    }

    public void teleportPlayer(Player player) {
        if (destination != null) {
            player.setPosition(
                destination.getPosX() + (destination.getWidth() - player.getWidth()) / 2,
                destination.getPosY() + (destination.getHeight() - player.getHeight()) / 2
            );
            recentlyTeleported = true;
            destination.recentlyTeleported = true;
        }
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
                    destination.teleportPlayer(player);  // Voláme metódu teleportPlayer na cieľovom teleportu
                }
            }
        })).scheduleFor(this);
    }
}
