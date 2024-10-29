package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.actions.Loop;

public class SmartCooler extends Cooler{

    private Reactor reactor;
    public SmartCooler(Reactor reactor) {
        super(reactor);
        turnOff();
        this.reactor = reactor;
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);

        new Loop<>(new Invoke<>(this::controlCooling)).scheduleFor(this);
    }

    private void controlCooling() {
        if (reactor != null) {
            int currentTemperature = reactor.getTemperature();

            if (currentTemperature > 1500 && isOn()) {
                coolReactor();
            } else if (currentTemperature <= 1500 && isOn()) {
                turnOff();
            } else if (currentTemperature > 2500 && !isOn()) {
                turnOn();
            }
        }
    }
}
