package com.dsa.stage02.polymorphism;

public class Shape {
    public double area() {
        return 0.0;
    }

    public String name() {
        return "Shape";
    }

    public String describe() {
        return name() + " with area " + area();
    }
}
