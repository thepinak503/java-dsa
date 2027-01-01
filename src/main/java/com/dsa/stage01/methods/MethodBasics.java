package com.dsa.stage01.methods;

public class MethodBasics {
    public static double area(int side) {
        if (side < 0) {
            throw new IllegalArgumentException("side must not be negative");
        }
        return (double) side * side;
    }

    public static double area(double side) {
        if (side < 0) {
            throw new IllegalArgumentException("side must not be negative");
        }
        return side * side;
    }

    public static double area(double length, double width) {
        if (length < 0 || width < 0) {
            throw new IllegalArgumentException("dimensions must not be negative");
        }
        return length * width;
    }

    public static int sum(int... values) {
        if (values == null) {
            throw new IllegalArgumentException("values must not be null");
        }
        int total = 0;
        for (int value : values) {
            total += value;
        }
        return total;
    }

    public static double average(double... values) {
        if (values == null) {
            throw new IllegalArgumentException("values must not be null");
        }
        if (values.length == 0) {
            throw new IllegalArgumentException("values must not be empty");
        }
        double total = 0;
        for (double value : values) {
            total += value;
        }
        return total / values.length;
    }
}
