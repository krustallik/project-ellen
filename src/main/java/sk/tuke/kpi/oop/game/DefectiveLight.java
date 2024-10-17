package sk.tuke.kpi.oop.game;
import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.actions.Loop;

import java.util.Random;

public class DefectiveLight extends Light{

    public DefectiveLight(){
        super();
    }


    private void DefectiveToggling() {
        Random random = new Random();
        int randomNumber = random.nextInt(20) + 1;

        if (randomNumber == 1) {
            super.toggle();
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);

        new Loop<>(new Invoke<>(this::DefectiveToggling)).scheduleFor(this);
    }
}
