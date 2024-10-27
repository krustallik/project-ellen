package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.oop.game.tools.BreakableTool;

import java.util.Random;

public class DefectiveLight extends Light implements Repairable {

    private boolean isDefective;

    public DefectiveLight(){
        super();
        this.isDefective = true;
    }

    private void defectiveToggling() {
        Random random = new Random();
        int randomNumber = random.nextInt(20) + 1;

        if (randomNumber == 1 && isDefective) {
            if(super.isOn()){
                super.turnOff();
            } else {
                super.turnOn();
            }
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);

        new Loop<>(new Invoke<>(this::defectiveToggling)).scheduleFor(this);
    }

    @Override
    public boolean repair() {
        if( isDefective) {
            new ActionSequence<>(
                new Invoke<>((Runnable) this::repairPrivate),
                new Wait<>(10),
                new Invoke<>(this::destroy)
            ).scheduleFor(this);
            return true;
        }
        return false;
    }

    private void repairPrivate() {
        isDefective = false;
    }

    private void destroy() {
        isDefective = true;
    }
}
