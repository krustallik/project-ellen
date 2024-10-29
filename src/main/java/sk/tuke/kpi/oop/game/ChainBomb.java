package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.util.List;
import java.util.stream.Collectors;

public class ChainBomb extends TimeBomb {

    private static final int ACTIVATION_RADIUS = 50;

    public ChainBomb(float countdownTime) {
        super(countdownTime);
    }

    @Override
    protected void detonate() {
        super.detonate();

        Scene scene = getScene();
        if (scene == null) return;

        activateNearbyBombs();
    }

    private void activateNearbyBombs() {
        Scene scene = getScene();
        if (scene == null) return;

        Ellipse2D.Float explosionArea = new Ellipse2D.Float(
            this.getPosX() - ACTIVATION_RADIUS,
            this.getPosY() - ACTIVATION_RADIUS,
            ACTIVATION_RADIUS * 2+2,
            ACTIVATION_RADIUS * 2+2
        );

        List<ChainBomb> nearbyBombs = scene.getActors().stream()
            .filter(actor -> actor instanceof ChainBomb && actor != this && !((ChainBomb) actor).isActivated())
            .map(actor -> (ChainBomb) actor)
            .filter(bomb -> {
                Rectangle2D.Float bombArea = new Rectangle2D.Float(bomb.getPosX(), bomb.getPosY(), bomb.getWidth(), bomb.getHeight());
                return explosionArea.intersects(bombArea);
            })
            .collect(Collectors.toList());

        nearbyBombs.forEach(ChainBomb::activateAndDetonateIfNeeded);
    }

    private void activateAndDetonateIfNeeded() {
        if (!isActivated()) {
            super.activate();
            activateNearbyBombs();
        }
    }

    @Override
    public void activate() {
        if (!isActivated()) {
            super.activate();
            activateNearbyBombs();
        }
    }
}
