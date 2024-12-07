package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Disposable;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.behaviours.RandomlyMoving;
import sk.tuke.kpi.oop.game.characters.Alien;
import sk.tuke.kpi.oop.game.characters.Ripley;

public class SpawnPoint extends AbstractActor {
    private final int maxAliens;
    private int spawnedAliens;
    private Disposable spawningLoop;

    public SpawnPoint(int maxAliens) {
        super("SpawnPoint");
        this.maxAliens = maxAliens;
        this.spawnedAliens = 0;

        Animation spawnAnimation = new Animation("sprites/spawn.png", 32, 32, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(spawnAnimation);
    }

    @Override
    public void addedToScene(Scene scene) {
        super.addedToScene(scene);

        this.spawningLoop = new Loop<>(new Invoke<>(this::spawnAlien)).scheduleFor(this);
    }

    private void spawnAlien() {
        Scene scene = getScene();
        if (scene == null || spawnedAliens >= maxAliens) {
            stopSpawning();
            return;
        }

        Actor ripley = scene.getFirstActorByType(Ripley.class);
        if (ripley == null) return;

        double distance = Math.hypot(
            ripley.getPosX() - getPosX(),
            ripley.getPosY() - getPosY()
        );

        if (distance <= 50) {
            Alien alien = new Alien(50, new RandomlyMoving());
            scene.addActor(alien, getPosX(), getPosY());
            spawnedAliens++;

            stopSpawning();
            new Wait<>(3).scheduleFor(this);
            new Invoke<>(this::resumeSpawning).scheduleFor(this);
        }
    }

    private void stopSpawning() {
        if (spawningLoop != null) {
            spawningLoop.dispose();
            spawningLoop = null;
        }
    }

    private void resumeSpawning() {
        if (spawningLoop == null) {
            this.spawningLoop = new Loop<>(new Invoke<>(this::spawnAlien)).scheduleFor(this);
        }
    }
}
