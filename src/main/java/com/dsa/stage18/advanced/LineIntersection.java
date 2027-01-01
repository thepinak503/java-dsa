package com.dsa.stage18.advanced;

public class LineIntersection {
    public static boolean segmentsIntersect(GeometryBasics.Point a, GeometryBasics.Point b,
                                             GeometryBasics.Point c, GeometryBasics.Point d) {
        int o1 = GeometryBasics.orientation(a, b, c);
        int o2 = GeometryBasics.orientation(a, b, d);
        int o3 = GeometryBasics.orientation(c, d, a);
        int o4 = GeometryBasics.orientation(c, d, b);
        if (o1 != o2 && o3 != o4) return true;
        if (o1 == 0 && GeometryBasics.onSegment(a, c, b)) return true;
        if (o2 == 0 && GeometryBasics.onSegment(a, d, b)) return true;
        if (o3 == 0 && GeometryBasics.onSegment(c, a, d)) return true;
        if (o4 == 0 && GeometryBasics.onSegment(c, b, d)) return true;
        return false;
    }
    public static GeometryBasics.Point intersectionPoint(GeometryBasics.Point a, GeometryBasics.Point b,
                                                          GeometryBasics.Point c, GeometryBasics.Point d) {
        double A1 = b.y - a.y;
        double B1 = a.x - b.x;
        double C1 = A1 * a.x + B1 * a.y;
        double A2 = d.y - c.y;
        double B2 = c.x - d.x;
        double C2 = A2 * c.x + B2 * c.y;
        double det = A1 * B2 - A2 * B1;
        if (det == 0) return null;
        double x = (B2 * C1 - B1 * C2) / det;
        double y = (A1 * C2 - A2 * C1) / det;
        return new GeometryBasics.Point((long) x, (long) y);
    }
}