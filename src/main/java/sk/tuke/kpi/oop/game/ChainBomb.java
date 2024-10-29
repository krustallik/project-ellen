package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import java.awt.geom.Ellipse2D;
import java.util.List;
import java.util.stream.Collectors;

public class ChainBomb extends TimeBomb {
    private static final float EXPLOSION_RADIUS = 50f;

    public ChainBomb(float countdownTime) {
        super(countdownTime);
    }

    @Override
    protected void detonate() {
        super.detonate();

        Scene scene = getScene();
        if (scene != null) {
            Ellipse2D.Float explosionArea = new Ellipse2D.Float(
                getPosX() - EXPLOSION_RADIUS / 2,
                getPosY() - EXPLOSION_RADIUS / 2,
                EXPLOSION_RADIUS *2 +2,
                EXPLOSION_RADIUS *2 +2
            );

            List<ChainBomb> nearbyBombs = scene.getActors()
                .stream()
                .filter(actor -> actor instanceof ChainBomb)
                .map(actor -> (ChainBomb) actor)
                .filter(bomb -> !bomb.isActivated() && explosionArea.intersects(
                    bomb.getPosX(), bomb.getPosY(), 1, 1))
                .collect(Collectors.toList());

            nearbyBombs.forEach(ChainBomb::activate);
        }
    }
}
