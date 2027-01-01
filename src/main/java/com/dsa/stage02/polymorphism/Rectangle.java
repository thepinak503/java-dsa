package com.dsa.stage02.polymorphism;

public class Rectangle extends Shape {
    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        if (width <= 0 || Double.isNaN(width) || Double.isInfinite(width)) {
            throw new IllegalArgumentException("Width must be a positive finite number");
        }
        if (height <= 0 || Double.isNaN(height) || Double.isInfinite(height)) {
            throw new IllegalArgumentException("Height must be a positive finite number");
        }
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public boolean isSquare() {
        return width == height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public String name() {
        return isSquare() ? "Square" : "Rectangle";
    }
}
