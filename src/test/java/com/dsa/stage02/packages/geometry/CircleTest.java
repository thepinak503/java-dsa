package com.dsa.stage02.packages.geometry;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CircleTest {
    @Test
    void circleComputesAreaAndCircumference() {
        Circle circle = new Circle(2.0);
        assertEquals(2.0, circle.getRadius());
        assertEquals(Math.PI * 4.0, circle.area(), 1e-9);
        assertEquals(Math.PI * 4.0, circle.circumference(), 1e-9);
    }

    @Test
    void unitCircleHasExpectedValues() {
        Circle circle = new Circle(1.0);
        assertEquals(Math.PI, circle.area(), 1e-9);
        assertEquals(2 * Math.PI, circle.circumference(), 1e-9);
    }

    @Test
    void invalidRadiusIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Circle(0));
        assertThrows(IllegalArgumentException.class, () -> new Circle(-1));
        assertThrows(IllegalArgumentException.class, () -> new Circle(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new Circle(Double.POSITIVE_INFINITY));
    }
}
