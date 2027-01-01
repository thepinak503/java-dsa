package com.dsa.stage02.packages.app;

import com.dsa.stage02.packages.geometry.Circle;

public class PackageDemoMain {
    public static String describe(double radius) {
        Circle circle = new Circle(radius);
        return "Radius " + circle.getRadius() + ", area " + circle.area() + ", circumference " + circle.circumference();
    }

    public static void main(String[] args) {
        System.out.println(describe(3.0));
    }
}
