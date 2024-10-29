package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.util.List;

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
            getPosX() - ACTIVATION_RADIUS,
            getPosY() - ACTIVATION_RADIUS,
            ACTIVATION_RADIUS * 2+2,
            ACTIVATION_RADIUS * 2+2
        );

        List<Actor> actors = getScene().getActors();
        //List<ChainBomb> bombs;
        for (Actor bomb: actors) {
            if (bomb instanceof ChainBomb && bomb != this && !((ChainBomb) bomb).isActivated()) {
                {
                    Rectangle2D.Float bombArea = new Rectangle2D.Float(bomb.getPosX()- (float) bomb.getWidth() /2, bomb.getPosY()- (float) bomb.getHeight() /2, bomb.getWidth(), bomb.getHeight());


                    if (explosionArea.intersects(bombArea)) {
                        ((ChainBomb) bomb).activateAndDetonateIfNeeded();}

                }
            }
        }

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
