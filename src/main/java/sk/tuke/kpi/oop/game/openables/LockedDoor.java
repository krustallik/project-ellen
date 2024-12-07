package sk.tuke.kpi.oop.game.openables;

public class LockedDoor extends Door {
    private boolean locked;

    public LockedDoor(String name, Orientation orientation) {
        super(name, orientation);
        this.locked = true; // Початково двері зачинені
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
        }
    }

    public boolean isLocked() {
        return locked;
    }

    @Override
    public void open() {
        if (!isLocked()) {
            super.open(); // Викликаємо метод відкриття з Door
        }
    }

    @Override
    public void close() {
        super.close(); // Викликаємо метод закриття з Door
    }
}
