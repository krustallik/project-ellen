package sk.tuke.kpi.oop.game.scenarios;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Locker;
import sk.tuke.kpi.oop.game.Ventilator;
import sk.tuke.kpi.oop.game.actions.Move;
import sk.tuke.kpi.oop.game.behaviours.RandomlyMoving;
import sk.tuke.kpi.oop.game.characters.Alien;
import sk.tuke.kpi.oop.game.characters.MotherAlien;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.controllers.ShooterController;
import sk.tuke.kpi.oop.game.items.Ammo;
import sk.tuke.kpi.oop.game.items.Backpack;
import sk.tuke.kpi.oop.game.items.Energy;
import sk.tuke.kpi.oop.game.openables.Door;
import sk.tuke.kpi.oop.game.openables.LockedDoor;

import java.util.Random;
import java.util.Timer;

public class EscapeRoom implements SceneListener {
    private Disposable moveControllerDisposable;
    private Disposable keeperControllerDisposable;

    @Override
    public void sceneCreated(@NotNull Scene scene) {
        // Реєстрація на тему ACTOR_ADDED_TOPIC для "відлову" Alien
        scene.getMessageBus().subscribe(World.ACTOR_ADDED_TOPIC, actor -> {
            if (actor instanceof Alien) {
                Alien alien = (Alien) actor;
                scheduleRandomMovement(alien);
            }
        });
    }

    @Override
    public void sceneInitialized(@NotNull Scene scene) {
        Ripley ellen = scene.getFirstActorByType(Ripley.class);

        if (ellen != null) {
            MovableController moveController = new MovableController(ellen);
            KeeperController keeperController = new KeeperController(ellen);
            ShooterController shooterController = new ShooterController(ellen);

            moveControllerDisposable = scene.getInput().registerListener(moveController);
            keeperControllerDisposable = scene.getInput().registerListener(keeperController);
            scene.getInput().registerListener(shooterController);
        }

        scene.follow(ellen);
    }

    @Override
    public void sceneUpdating(@NotNull Scene scene) {
        int windowHeight = scene.getGame().getWindowSetup().getHeight();
        int windowWidth = scene.getGame().getWindowSetup().getWidth();

        int xTextPos = windowWidth / 7;
        int yTextPos = windowHeight - GameApplication.STATUS_LINE_OFFSET;

        Ripley ripley = scene.getFirstActorByType(Ripley.class);
        if (ripley != null) {
            scene.getGame().getOverlay().drawText(
                "| Energy: " + ripley.getHealth().getValue(),
                xTextPos, yTextPos
            );

            Backpack backpack = ripley.getBackpack();
            if (backpack != null) {
                scene.getGame().pushActorContainer(backpack);
            }
        }
    }

    private void scheduleRandomMovement(Alien alien) {
        Random random = new Random();

        new Loop<>(
            new ActionSequence<>(
                new Wait<>(0.5f),
                new Move<Alien>(Direction.values()[random.nextInt(Direction.values().length)], Float.MAX_VALUE)
            )
        ).scheduleFor(alien);
    }



    public static class Factory implements ActorFactory {

        @Override
        public @Nullable Actor create(@Nullable String type, @Nullable String name) {
            if (name.equalsIgnoreCase("ellen")) {
                return new Ripley();
            }
            if (name.equalsIgnoreCase("energy")) {
                return new Energy();
            }
            if (name.equalsIgnoreCase("ammo")) {
                return new Ammo();
            }
            if (name.equalsIgnoreCase("alien") && type.equalsIgnoreCase("running")) {
                return new Alien(100, new RandomlyMoving());
            }
            if (name.equalsIgnoreCase("alien") && type.equalsIgnoreCase("waiting1")) {
                return new Alien();
            }
            if (name.equalsIgnoreCase("alien mother")) {
                return new MotherAlien ( new RandomlyMoving());
            }
            assert type != null;
            if (type.equalsIgnoreCase("vertical")) {
                return new Door(name, Door.Orientation.VERTICAL);
            }
            if (type.equalsIgnoreCase("horizontal")) {
                return new Door(name, Door.Orientation.HORIZONTAL);
            }

            return null;
        }
    }
}
