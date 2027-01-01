package com.dsa.stage02.polymorphism;

public class OverloadDemo {
    public double area(int side) {
        validateSide(side);
        return (double) side * side;
    }

    public double area(double side) {
        validateSide(side);
        return side * side;
    }

    public double area(double length, double width) {
        validateSide(length);
        validateSide(width);
        return length * width;
    }

    private void validateSide(double value) {
        if (value <= 0 || Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("Dimension must be a positive finite number");
        }
    }
}
