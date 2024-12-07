package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.behaviours.Behaviour;

public class MotherAlien extends Alien {
    public MotherAlien(Behaviour<? super Alien> behaviour) {
        super(behaviour,200);
        setAnimation(new Animation("sprites/mother.png", 112, 162, 0.2f, Animation.PlayMode.LOOP_PINGPONG));
        Health health = getHealth();
        health.restore();
        health.refill(100);
    }
}
