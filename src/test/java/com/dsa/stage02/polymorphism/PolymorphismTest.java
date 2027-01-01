package com.dsa.stage02.polymorphism;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PolymorphismTest {
    @Test
    void baseShapeHasZeroArea() {
        Shape shape = new Shape();
        assertEquals(0.0, shape.area());
        assertEquals("Shape", shape.name());
        assertEquals("Shape with area 0.0", shape.describe());
    }

    @Test
    void circleOverridesAreaAndName() {
        Circle circle = new Circle(2.0);
        assertEquals(2.0, circle.getRadius());
        assertEquals(Math.PI * 4.0, circle.area(), 1e-9);
        assertEquals("Circle", circle.name());
        assertEquals("Circle with area " + Math.PI * 4.0, circle.describe());
    }

    @Test
    void rectangleOverridesAreaAndDetectsSquare() {
        Rectangle rectangle = new Rectangle(2.0, 3.0);
        assertEquals(6.0, rectangle.area(), 1e-9);
        assertEquals("Rectangle", rectangle.name());
        assertFalse(rectangle.isSquare());
        Rectangle square = new Rectangle(4.0, 4.0);
        assertEquals(16.0, square.area(), 1e-9);
        assertEquals("Square", square.name());
        assertTrue(square.isSquare());
    }

    @Test
    void runtimeDispatchThroughShapeReferences() {
        Shape[] shapes = {new Circle(1.0), new Rectangle(2.0, 3.0), new Shape()};
        double total = 0.0;
        for (Shape shape : shapes) {
            total += shape.area();
        }
        assertEquals(Math.PI + 6.0, total, 1e-9);
        assertEquals("Circle", shapes[0].name());
        assertEquals("Rectangle", shapes[1].name());
        assertEquals("Shape", shapes[2].name());
    }

    @Test
    void overloadedAreaResolvesAtCompileTime() {
        OverloadDemo demo = new OverloadDemo();
        assertEquals(16.0, demo.area(4));
        assertEquals(20.25, demo.area(4.5));
        assertEquals(6.0, demo.area(2.0, 3.0));
        assertEquals(25.0, demo.area((double) 5));
    }

    @Test
    void invalidShapeDimensionsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Circle(0));
        assertThrows(IllegalArgumentException.class, () -> new Circle(-1));
        assertThrows(IllegalArgumentException.class, () -> new Circle(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new Circle(Double.POSITIVE_INFINITY));
        assertThrows(IllegalArgumentException.class, () -> new Rectangle(0, 1));
        assertThrows(IllegalArgumentException.class, () -> new Rectangle(1, -1));
        assertThrows(IllegalArgumentException.class, () -> new Rectangle(Double.NaN, 1));
    }

    @Test
    void invalidOverloadArgumentsAreRejected() {
        OverloadDemo demo = new OverloadDemo();
        assertThrows(IllegalArgumentException.class, () -> demo.area(0));
        assertThrows(IllegalArgumentException.class, () -> demo.area(-3));
        assertThrows(IllegalArgumentException.class, () -> demo.area(0.0));
        assertThrows(IllegalArgumentException.class, () -> demo.area(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> demo.area(2.0, 0.0));
        assertThrows(IllegalArgumentException.class, () -> demo.area(-1.0, 2.0));
        assertThrows(IllegalArgumentException.class, () -> demo.area(2.0, Double.POSITIVE_INFINITY));
    }
}
