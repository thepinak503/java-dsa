package com.dsa.stage18.advanced;

public class GeometryBasics {
    public static class Point {
        public final long x, y;
        public Point(long x, long y) { this.x = x; this.y = y; }
        public Point subtract(Point other) { return new Point(x - other.x, y - other.y); }
        public long cross(Point other) { return x * other.y - y * other.x; }
        public long dot(Point other) { return x * other.x + y * other.y; }
        public double distance(Point other) {
            long dx = x - other.x, dy = y - other.y;
            return Math.sqrt(dx * dx + dy * dy);
        }
        @Override public String toString() { return "(" + x + "," + y + ")"; }
    }
    public static long cross(Point a, Point b) { return a.cross(b); }
    public static long cross(Point a, Point b, Point c) { return b.subtract(a).cross(c.subtract(a)); }
    public static int orientation(Point a, Point b, Point c) {
        long val = cross(a, b, c);
        if (val == 0) return 0;
        return val > 0 ? 1 : -1;
    }
    public static boolean onSegment(Point a, Point b, Point c) {
        return Math.min(a.x, c.x) <= b.x && b.x <= Math.max(a.x, c.x) &&
               Math.min(a.y, c.y) <= b.y && b.y <= Math.max(a.y, c.y);
    }
    public static double polygonArea(Point[] poly) {
        double area = 0;
        for (int i = 0; i < poly.length; i++) {
            Point p1 = poly[i];
            Point p2 = poly[(i + 1) % poly.length];
            area += p1.x * p2.y - p2.x * p1.y;
        }
        return Math.abs(area) / 2.0;
    }
    public static boolean pointInTriangle(Point p, Point a, Point b, Point c) {
        long d1 = cross(a, b, p);
        long d2 = cross(b, c, p);
        long d3 = cross(c, a, p);
        boolean hasNeg = (d1 < 0) || (d2 < 0) || (d3 < 0);
        boolean hasPos = (d1 > 0) || (d2 > 0) || (d3 > 0);
        return !(hasNeg && hasPos);
    }
}