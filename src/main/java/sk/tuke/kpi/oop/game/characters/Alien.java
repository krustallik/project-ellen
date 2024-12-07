package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Action;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.behaviours.Behaviour;

public class Alien extends AbstractActor implements Movable, Enemy, Alive {
    private static final String SPRITE_PATH = "sprites/alien.png";
    private final Health health;
    private  Behaviour<? super Alien> behaviour;

    public Alien(int healthValue,Behaviour<? super Alien> behaviour) {
        super("Alien");
        this.behaviour = behaviour;
        setAnimation(new Animation(SPRITE_PATH, 32, 32, 0.1f, Animation.PlayMode.LOOP_PINGPONG));
        this.health = new Health(healthValue);
    }

    public Alien() {
        super("Alien");
        setAnimation(new Animation(SPRITE_PATH, 32, 32, 0.1f, Animation.PlayMode.LOOP_PINGPONG));
        this.health = new Health(100);
    }

    @Override
    public int getSpeed() {
        return 1;
    }

    @Override
    public Health getHealth() {
        return health;
    }

    @Override
    public void addedToScene(Scene scene) {
        super.addedToScene(scene);

        if (behaviour != null) {
            behaviour.setUp(this);
        }

        // Додавання дії на перевірку зіткнення
        new Loop<>(
            new ActionSequence<>(
                new Invoke<>(this::checkAndDrainHealth),
                new Wait<>(0.3f)
            )
        ).scheduleFor(this);
    }

    private void checkAndDrainHealth() {
        Scene scene = getScene();
        if (scene == null) return;

        for (Actor actor : scene.getActors()) {
            if (actor instanceof Alive && !(actor instanceof Enemy)) {
                Alive aliveActor = (Alive) actor;

                if (this.intersects(actor)) {
                    aliveActor.getHealth().drain(10);
                }
            }
        }
    }
}
