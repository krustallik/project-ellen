package sk.tuke.kpi.oop.game.scenarios;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.GameApplication;
import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.actions.When;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.framework.Scenario;
import sk.tuke.kpi.oop.game.*;
import sk.tuke.kpi.oop.game.actions.Use;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.items.*;

public class TrainingGameplay extends Scenario {
    @Override
    public void setupPlay(@NotNull Scene scene) {
        backpack(scene);
    }

    public void example(Scene scene){
        Reactor reactor = new Reactor();
        scene.addActor(reactor, 32, 32);
        reactor.turnOn();

        Cooler cooler = new Cooler(reactor);
        scene.addActor(cooler, 100,100);

        new ActionSequence<>(
            new Invoke<>(cooler::turnOff),
            new Wait<>(50),
            new Invoke<>(cooler::turnOn)

        ).scheduleFor(cooler);

        Hammer hammer = new Hammer();
        scene.addActor(hammer,200,200);


        new When<>(
            () -> reactor.getTemperature() >= 3000,
            new Invoke<>(() -> hammer.useWith(reactor))
        ).scheduleFor(reactor);
    }

    public void powerSwitch(Scene scene){
        Reactor reactor = new Reactor();
        scene.addActor(reactor, 32, 32);

        PowerSwitch powerSwitch = new PowerSwitch(reactor);
        scene.addActor(powerSwitch,120,64);

        Cooler cooler = new Cooler(reactor);
        scene.addActor(cooler, 100,150);

        Cooler cooler2 = new Cooler(reactor);
        scene.addActor(cooler2, 100,250);

        Cooler cooler3 = new Cooler(reactor);
        scene.addActor(cooler3, 100,350);

        cooler.turnOff();
        cooler2.turnOff();

        Light light = new Light();
        scene.addActor(light,140,140);
        reactor.addDevice(light);
        light.setPowered(true);
        reactor.turnOn();
        light.turnOn();


        PowerSwitch powerSwitch2 = new PowerSwitch(light);
        scene.addActor(powerSwitch2,300,300);

        PowerSwitch powerSwitch3 = new PowerSwitch(cooler3);
        scene.addActor(powerSwitch3,300,340);

    }

    public void moreEnergyConsumers(Scene scene){
        Reactor reactor = new Reactor();
        Computer computer = new Computer();
        DefectiveLight light = new DefectiveLight();

        PowerSwitch powerSwitchReactor = new PowerSwitch(reactor);
        PowerSwitch powerSwitchLight = new PowerSwitch(light);

        scene.addActor(reactor,32,32);
        scene.addActor(computer,32,150);
        scene.addActor(light,32,220);
        scene.addActor(powerSwitchReactor,170,32);
        scene.addActor(powerSwitchLight,200,220);

        light.turnOn();



        reactor.turnOn();

        reactor.addDevice(light);

        reactor.addDevice(computer);

        light.repair();


    }

    public void bomb(Scene scene) {
        ChainBomb chainBomb1 = new ChainBomb(1);
        ChainBomb chainBomb2 = new ChainBomb(1);
        ChainBomb chainBomb3 = new ChainBomb(1);
        ChainBomb chainBomb4 = new ChainBomb(3);

        scene.addActor(chainBomb1, 150, 150);
        scene.addActor(chainBomb2, 125, 70);
        scene.addActor(chainBomb3, 200, 50);
        scene.addActor(chainBomb4, 200, 95);


        chainBomb1.activate();
    }

    public void teleports(Scene scene){
        Teleport teleportA = new Teleport(null);

        Teleport teleportc = new Teleport(null);
        Teleport teleportB = new Teleport(teleportc);
        teleportA.setDestination(teleportB);
        teleportc.setDestination(teleportA);

        scene.addActor(teleportA, 32, 32);
        scene.addActor(teleportB, 250, 250);
        scene.addActor(teleportc, 350, 350);

    }

    public void energyUse(Scene scene){

        Ripley ripley = new Ripley();
        MovableController movableController = new MovableController(ripley);

        Input input = scene.getInput();
        input.registerListener(movableController);

        scene.addActor(ripley, 50, 50);



        Energy energy = new Energy();
        scene.addActor(energy, 100, 100);

        new When<>(
            () -> ripley.intersects(energy),
            new Invoke<>(() -> new Use<>(energy).scheduleFor(ripley))
        ).scheduleFor(ripley);


    }

    public void backpack(Scene scene) {
        Ripley ripley = new Ripley();
        MovableController movableController = new MovableController(ripley);
        KeeperController keeperController = new KeeperController(ripley);

        Input input = scene.getInput();
        input.registerListener(movableController);
        input.registerListener(keeperController);

        scene.addActor(ripley, 50, 50);

        Collectible hammer = new Hammer();
        Collectible wrench = new Wrench();
        Collectible fireExtinguisher = new FireExtinguisher();

        Backpack backpack = ripley.getBackpack();
        backpack.add(hammer);
        backpack.add(wrench);
        backpack.add(fireExtinguisher);

        for (int i = 1; i <= 15; i++) {
            Collectible item;
            if (i % 3 == 0) {
                item = new Hammer();
            } else if (i % 3 == 1) {
                item = new Wrench();
            } else {
                item = new FireExtinguisher();
            }
            int x = -100 + (i * 20);
            int y = -100 + (i * 10);
            scene.addActor(item, x, y);
        }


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



}

