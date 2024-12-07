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
        if (dx == 0 && dy == 1) {
            return 0f;  // NORTH
        } else if (dx == 1 && dy == 0) {
            return 270f; // EAST
        } else if (dx == 0 && dy == -1) {
            return 180f; // SOUTH
        } else if (dx == -1 && dy == 0) {
            return 90f; // WEST
        } else if (dx == 1 && dy == 1) {
            return 315f; // NORTHEAST
        } else if (dx == 1 && dy == -1) {
            return 225f; // SOUTHEAST
        } else if (dx == -1 && dy == -1) {
            return 135f; // SOUTHWEST
        } else if (dx == -1 && dy == 1) {
            return 45f; // NORTHWEST
        }
        return -1; // NONE or undefined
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
