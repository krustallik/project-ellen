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
        if (this == NONE) return -1;
        if (this == NORTH) return 0;
        if (this == NORTHEAST) return 315;
        if (this == EAST) return 270;
        if (this == SOUTHEAST) return 225;
        if (this == SOUTH) return 180;
        if (this == SOUTHWEST) return 135;
        if (this == WEST) return 90;
        if (this == NORTHWEST) return 45;
        return -1;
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
        angle = (angle % 360 + 360) % 360;

        if (Math.abs(angle - 0) < 1e-5) return NORTH;
        if (Math.abs(angle - 45) < 1e-5) return NORTHWEST;
        if (Math.abs(angle - 90) < 1e-5) return WEST;
        if (Math.abs(angle - 135) < 1e-5) return SOUTHWEST;
        if (Math.abs(angle - 180) < 1e-5) return SOUTH;
        if (Math.abs(angle - 225) < 1e-5) return SOUTHEAST;
        if (Math.abs(angle - 270) < 1e-5) return EAST;
        if (Math.abs(angle - 315) < 1e-5) return NORTHEAST;
        return NONE;
    }
}
