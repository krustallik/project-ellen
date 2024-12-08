package sk.tuke.kpi.oop.game;

public enum Direction {
    NORTH(0, 1),
    EAST(1, 0),
    SOUTH(0, -1),
    WEST(-1, 0),
    NORTHEAST(1, 1),
    SOUTHEAST(1, -1),
    SOUTHWEST(-1, -1),
    NORTHWEST(-1, 1),
    NONE(0, 0);

    private final int dx;
    private final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    public float getAngle() {
        switch (this) {
            case NORTH:
                return 0;
            case NORTHEAST:
                return 315;
            case EAST:
                return 270;
            case SOUTHEAST:
                return 225;
            case SOUTH:
                return 180;
            case SOUTHWEST:
                return 135;
            case WEST:
                return 90;
            case NORTHWEST:
                return 45;
            default:
                return -1;
        }
    }

    public Direction combine(Direction other) {
        if (this == NONE) return other;
        if (other == NONE) return this;

        int combinedDx = this.dx + other.dx;
        int combinedDy = this.dy + other.dy;

        // Нормалізуємо результат до одного з відомих напрямків
        for (Direction direction : Direction.values()) {
            if (direction.dx == Integer.signum(combinedDx) && direction.dy == Integer.signum(combinedDy)) {
                return direction;
            }
        }
        return NONE;
    }

    public static Direction fromAngle(float angle) {
        float normalizedAngle = (angle % 360 + 360) % 360;

        if (Math.abs(normalizedAngle - 0) < 1e-5) return NORTH;
        if (Math.abs(normalizedAngle - 45) < 1e-5) return NORTHWEST;
        if (Math.abs(normalizedAngle - 90) < 1e-5) return WEST;
        if (Math.abs(normalizedAngle - 135) < 1e-5) return SOUTHWEST;
        if (Math.abs(normalizedAngle - 180) < 1e-5) return SOUTH;
        if (Math.abs(normalizedAngle - 225) < 1e-5) return SOUTHEAST;
        if (Math.abs(normalizedAngle - 270) < 1e-5) return EAST;
        if (Math.abs(normalizedAngle - 315) < 1e-5) return NORTHEAST;
        return NONE;
    }
}
