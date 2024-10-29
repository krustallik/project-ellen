package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.util.List;
import java.util.stream.Collectors;

public class ChainBomb extends TimeBomb {
    private static final float EXPLOSION_RADIUS = 50;

    public ChainBomb(float countdownTime) {
        super(countdownTime);
    }

    @Override
    protected void detonate() {
        super.detonate();

        Scene scene = getScene();
        if (scene != null) {
            Ellipse2D.Float explosionArea = new Ellipse2D.Float(
                this.getPosX() - EXPLOSION_RADIUS,
                this.getPosY() - EXPLOSION_RADIUS,
                EXPLOSION_RADIUS *2 ,
                EXPLOSION_RADIUS *2
            );

            System.out.println("Center X of explosion area: " + explosionArea.getCenterX());
            System.out.println("Center Y of explosion area: " + explosionArea.getCenterY());
            System.out.println("Min X of explosion area: " + explosionArea.getMinX());
            System.out.println("Max X of explosion area: " + explosionArea.getMaxX());
            System.out.println("Min Y of explosion area: " + explosionArea.getMinY());
            System.out.println("Max Y of explosion area: " + explosionArea.getMaxY());


            List<ChainBomb> nearbyBombs = scene.getActors()
                .stream()
                .filter(actor -> actor instanceof ChainBomb)
                .map(actor -> (ChainBomb) actor)
                .filter(bomb -> {
                    if (!bomb.isActivated()) {
                        Rectangle2D.Float bombRectangle = new Rectangle2D.Float(
                            bomb.getPosX() - bomb.getWidth() / 2,
                            bomb.getPosY() - bomb.getHeight() / 2,
                            bomb.getWidth()-1,
                            bomb.getHeight()-1
                        );
                        System.out.println("\nBombs:\n");

                        System.out.println("Center X of bomb rectangle: " + bombRectangle.getCenterX());
                        System.out.println("Center Y of bomb rectangle: " + bombRectangle.getCenterY());
                        System.out.println("Min X of bomb rectangle: " + bombRectangle.getMinX());
                        System.out.println("Max X of bomb rectangle: " + bombRectangle.getMaxX());
                        System.out.println("Min Y of bomb rectangle: " + bombRectangle.getMinY());
                        System.out.println("Max Y of bomb rectangle: " + bombRectangle.getMaxY());

                        Rectangle2D explosionBounds = explosionArea.getBounds2D();
                        boolean doesIntersect = explosionBounds.intersects(bombRectangle);

                        System.out.println("Does explosion area intersect with bomb rectangle: " + doesIntersect);
                        return doesIntersect;
                    }
                    return false;
                })
                .collect(Collectors.toList());

            nearbyBombs.forEach(ChainBomb::activate);
        }
    }
}
