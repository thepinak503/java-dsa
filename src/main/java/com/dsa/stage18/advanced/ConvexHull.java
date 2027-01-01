package com.dsa.stage18.advanced;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ConvexHull {
    public static List<GeometryBasics.Point> monotoneChain(GeometryBasics.Point[] points) {
        if (points.length <= 1) return List.of(points);
        Arrays.sort(points, (a, b) -> a.x != b.x ? Long.compare(a.x, b.x) : Long.compare(a.y, b.y));
        List<GeometryBasics.Point> lower = new ArrayList<>();
        for (GeometryBasics.Point p : points) {
            while (lower.size() >= 2 &&
                   GeometryBasics.cross(lower.get(lower.size() - 2), lower.get(lower.size() - 1), p) <= 0) {
                lower.remove(lower.size() - 1);
            }
            lower.add(p);
        }
        List<GeometryBasics.Point> upper = new ArrayList<>();
        for (int i = points.length - 1; i >= 0; i--) {
            GeometryBasics.Point p = points[i];
            while (upper.size() >= 2 &&
                   GeometryBasics.cross(upper.get(upper.size() - 2), upper.get(upper.size() - 1), p) <= 0) {
                upper.remove(upper.size() - 1);
            }
            upper.add(p);
        }
        lower.remove(lower.size() - 1);
        upper.remove(upper.size() - 1);
        lower.addAll(upper);
        return lower;
    }
}