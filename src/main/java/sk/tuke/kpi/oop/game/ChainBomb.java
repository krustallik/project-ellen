package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import java.awt.geom.Ellipse2D;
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
                EXPLOSION_RADIUS * 2,
                EXPLOSION_RADIUS * 2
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
                .filter(bomb -> !bomb.isActivated() && bomb != this && isWithinExplosionRadius(bomb, explosionArea))
                .collect(Collectors.toList());

            nearbyBombs.forEach(ChainBomb::activate);
        }
    }

    private boolean isWithinExplosionRadius(ChainBomb bomb, Ellipse2D.Float explosionArea) {
        float bombMinX = bomb.getPosX();
        float bombMaxX = bomb.getPosX() + bomb.getWidth();
        float bombMinY = bomb.getPosY();
        float bombMaxY = bomb.getPosY() + bomb.getHeight();

        float explosionMinX = (float) explosionArea.getMinX();
        float explosionMaxX = (float) explosionArea.getMaxX();
        float explosionMinY = (float) explosionArea.getMinY();
        float explosionMaxY = (float) explosionArea.getMaxY();

        System.out.println("\nChecking bomb at position (" + bomb.getPosX() + ", " + bomb.getPosY() + ")");
        System.out.println("Bomb bounds: MinX=" + bombMinX + ", MaxX=" + bombMaxX +
            ", MinY=" + bombMinY + ", MaxY=" + bombMaxY);

        boolean isWithinXBounds = (bombMinX <= explosionMaxX && bombMaxX >= explosionMinX);
        boolean isWithinYBounds = (bombMinY <= explosionMaxY && bombMaxY >= explosionMinY);

        boolean isWithinExplosion = isWithinXBounds && isWithinYBounds;

        System.out.println("Is bomb within explosion area: " + isWithinExplosion);
        return isWithinExplosion;
    }


}
