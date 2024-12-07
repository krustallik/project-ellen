//package sk.tuke.kpi.oop.game.scenarios;
//
//import org.jetbrains.annotations.NotNull;
//import org.jetbrains.annotations.Nullable;
//import sk.tuke.kpi.gamelib.*;
//import sk.tuke.kpi.oop.game.Locker;
//import sk.tuke.kpi.oop.game.Ventilator;
//import sk.tuke.kpi.oop.game.characters.Ripley;
//import sk.tuke.kpi.oop.game.controllers.KeeperController;
//import sk.tuke.kpi.oop.game.controllers.MovableController;
//import sk.tuke.kpi.oop.game.items.AccessCard;
//import sk.tuke.kpi.oop.game.items.Backpack;
//import sk.tuke.kpi.oop.game.items.Energy;
//
//
//import java.util.Timer;
//
//public class MissionImpossible implements SceneListener {
//    private Disposable moveControllerDisposable;
//    private Disposable keeperControllerDisposable;
//    private Timer energyDepletionTimer;
//
//
//
//    @Override
//    public void sceneInitialized(@NotNull Scene scene) {
//        Ripley ellen = scene.getFirstActorByType(Ripley.class);
//
//        if (ellen != null) {
//            MovableController moveController = new MovableController(ellen);
//            KeeperController keeperController = new KeeperController(ellen);
//
//            moveControllerDisposable = scene.getInput().registerListener(moveController);
//            keeperControllerDisposable = scene.getInput().registerListener(keeperController);
//
//            // Prihlásenie na odber správy RIPLEY_DIED
//            scene.getMessageBus().subscribe(Ripley.RIPLEY_DIED, ripley -> {
//                if (ripley == ellen) {
//                    if (moveControllerDisposable != null) moveControllerDisposable.dispose();
//                    if (keeperControllerDisposable != null) keeperControllerDisposable.dispose();
//                    System.out.println("Ripley has died and is no longer controllable.");
//                }
//            });
//
//            // Prihlásenie na odber správy Ventilator.VENTILATOR_REPAIRED
//            scene.getMessageBus().subscribe(Ventilator.VENTILATOR_REPAIRED, ventilator -> {
//                if (energyDepletionTimer != null) {
//                    energyDepletionTimer.cancel();
//                    System.out.println("Energy depletion stopped due to ventilator repair.");
//                }
//            });
//
//            // Prihlásenie na odber správy Door.DOOR_OPENED
////            scene.getMessageBus().subscribe(Door.DOOR_OPENED, door -> {
////                if (door != null) {
////                    startEnergyDepletion(scene, ellen);
////                }
////            });
//        }
//
//        scene.follow(ellen);
//    }
//
//    @Override
//    public void sceneUpdating(@NotNull Scene scene) {
//        int windowHeight = scene.getGame().getWindowSetup().getHeight();
//        int windowWidth = scene.getGame().getWindowSetup().getWidth();
//
//        int xTextPos = windowWidth / 7;
//        int yTextPos = windowHeight - GameApplication.STATUS_LINE_OFFSET;
//
//        Ripley ripley = scene.getFirstActorByType(Ripley.class);
//        if (ripley != null) {
//
//            scene.getGame().getOverlay().drawText(
//                "| Energy: " + ripley.getHealth().getValue(),
//                xTextPos, yTextPos
//            );
//
//            Backpack backpack = ripley.getBackpack();
//            if (backpack != null) {
//                scene.getGame().pushActorContainer(backpack);
//            }
//        }
//    }
//
////    private void startEnergyDepletion(Scene scene, Ripley ripley) {
////        int depletionRate = 5;
////        int interval = 2000;
////        energyDepletionTimer = new Timer(true);
////        energyDepletionTimer.scheduleAtFixedRate(new TimerTask() {
////            @Override
////            public void run() {
////                if (ripley.getHealth().getValue() > 0) {
////                    ripley.setEnergy(ripley.getEnergy() - depletionRate);
////
////                    if (ripley.getEnergy() <= 0) {
////                        ripley.setEnergy(0);
////                        energyDepletionTimer.cancel();
////                    }
////                } else {
////                    energyDepletionTimer.cancel();
////                }
////            }
////        }, interval, interval);
////    }
//
//
//    public static class Factory implements ActorFactory {
//
//        @Override
//        public @Nullable Actor create(@Nullable String type, @Nullable String name) {
//            if (name.equalsIgnoreCase("ellen")) {
//                return new Ripley();
//            }
//
//            if (name.equalsIgnoreCase("energy")) {
//                return new Energy();
//            }
//
////            if (name.equalsIgnoreCase("door")) {
////                return new LockedDoor();
////            }
//            if (name.equalsIgnoreCase("access card")) {
//                return new AccessCard();
//            }
//            if (name.equalsIgnoreCase("ventilator")) {
//                return new Ventilator();
//            }
//            if (name.equalsIgnoreCase("locker")) {
//                return new Locker();
//            }
//
//            return null;
//        }
//
//    }
//}
