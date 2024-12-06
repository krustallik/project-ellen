package sk.tuke.kpi.oop.game.openables;

import sk.tuke.kpi.gamelib.graphics.Animation;

public class LockedDoor extends Door {
    private boolean locked;

    public LockedDoor() {
        super();
        this.locked = true;
    }

    public void lock() {
        if (!isLocked()) {
            locked = true;
            close();
        }
    }

    public void unlock() {
        if (isLocked()) {
            locked = false;
            open();
        }
    }

    public boolean isLocked() {
        return locked;
    }

    @Override
    public void open() {
        if (!isLocked()) {
            super.open();
        }
    }

    @Override
    public void close() {
        super.close();
    }
}
