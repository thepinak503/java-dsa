package com.dsa.stage20.concurrency;

import java.util.Objects;

public final class ImmutablePoint {
    private final int x;
    private final int y;

    public ImmutablePoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int x() {
        return x;
    }

    public int y() {
        return y;
    }

    public ImmutablePoint translate(int dx, int dy) {
        return new ImmutablePoint(Math.addExact(x, dx), Math.addExact(y, dy));
    }

    public long distanceSquaredTo(ImmutablePoint other) {
        Objects.requireNonNull(other, "other must not be null");
        long dx = (long) x - other.x;
        long dy = (long) y - other.y;
        return dx * dx + dy * dy;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImmutablePoint point)) {
            return false;
        }
        return x == point.x && y == point.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "ImmutablePoint[x=" + x + ", y=" + y + "]";
    }
}
