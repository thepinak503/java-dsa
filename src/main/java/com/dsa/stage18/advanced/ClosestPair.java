package com.dsa.stage18.advanced;

import java.util.Arrays;

public class ClosestPair {
    public static double closestPair(GeometryBasics.Point[] points) {
        if (points.length < 2) return Double.POSITIVE_INFINITY;
        GeometryBasics.Point[] sortedByX = points.clone();
        GeometryBasics.Point[] sortedByY = points.clone();
        Arrays.sort(sortedByX, (a, b) -> Long.compare(a.x, b.x));
        Arrays.sort(sortedByY, (a, b) -> Long.compare(a.y, b.y));
        return Math.sqrt(closestPairRec(sortedByX, sortedByY));
    }
    private static double closestPairRec(GeometryBasics.Point[] byX, GeometryBasics.Point[] byY) {
        int n = byX.length;
        if (n <= 3) return bruteForce(byX);
        int mid = n / 2;
        GeometryBasics.Point midPoint = byX[mid];
        GeometryBasics.Point[] leftY = new GeometryBasics.Point[mid];
        GeometryBasics.Point[] rightY = new GeometryBasics.Point[n - mid];
        int li = 0, ri = 0;
        for (GeometryBasics.Point p : byY) {
            if (p.x < midPoint.x || (p.x == midPoint.x && li < mid)) leftY[li++] = p;
            else rightY[ri++] = p;
        }
        double dl = closestPairRec(Arrays.copyOfRange(byX, 0, mid), leftY);
        double dr = closestPairRec(Arrays.copyOfRange(byX, mid, byX.length), rightY);
        double d = Math.min(dl, dr);
        final long midX = byX[mid].x;
        double stripD = d;
        GeometryBasics.Point[] strip = Arrays.stream(byY)
            .filter(p -> Math.abs(p.x - midX) < stripD)
            .toArray(GeometryBasics.Point[]::new);
        for (int i = 0; i < strip.length; i++) {
            for (int j = i + 1; j < strip.length && (strip[j].y - strip[i].y) < d; j++) {
                double dist = strip[i].distance(strip[j]);
                if (dist < d) d = dist;
            }
        }
        return d;
    }
    private static double bruteForce(GeometryBasics.Point[] points) {
        double min = Double.POSITIVE_INFINITY;
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                min = Math.min(min, points[i].distance(points[j]));
            }
        }
        return min;
    }
}