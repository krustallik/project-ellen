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
        // Кодуємо напрямок як унікальне число
        int directionCode = dx * 10 + dy;

        switch (directionCode) {
            case 1:   // NORTH (dx = 0, dy = 1)
                return 0f;
            case 10:  // EAST (dx = 1, dy = 0)
                return 270f;
            case -1:  // SOUTH (dx = 0, dy = -1)
                return 180f;
            case -10: // WEST (dx = -1, dy = 0)
                return 90f;
            case 11:  // NORTHEAST (dx = 1, dy = 1)
                return 315f;
            case 9:   // SOUTHEAST (dx = 1, dy = -1)
                return 225f;
            case -11: // SOUTHWEST (dx = -1, dy = -1)
                return 135f;
            case -9:  // NORTHWEST (dx = -1, dy = 1)
                return 45f;
            default:  // NONE or undefined
                return -1f;
        }
    }



    public Direction combine(Direction other) {
        int combinedDx = this.dx + other.dx;
        int combinedDy = this.dy + other.dy;

        for (Direction direction : Direction.values()) {
            if (direction.dx == combinedDx && direction.dy == combinedDy) {
                return direction;
            }
        }
        return NONE;
    }

    public static Direction fromAngle(float angle) {
        if (angle == 0) return NORTH;
        if (angle == 90) return WEST;
        if (angle == 180) return SOUTH;
        if (angle == 270) return EAST;
        return NONE;
    }
}
