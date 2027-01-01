package com.dsa.stage02.objects;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RectangleTest {
    @Test
    void newRectangleStartsAtZeroDimensions() {
        Rectangle rectangle = new Rectangle();
        assertEquals(0.0, rectangle.getWidth());
        assertEquals(0.0, rectangle.getHeight());
        assertEquals(0.0, rectangle.area());
        assertEquals(0.0, rectangle.perimeter());
    }

    @Test
    void settersUpdateAreaAndPerimeter() {
        Rectangle rectangle = new Rectangle();
        rectangle.setWidth(4.0);
        rectangle.setHeight(3.0);
        assertEquals(4.0, rectangle.getWidth());
        assertEquals(3.0, rectangle.getHeight());
        assertEquals(12.0, rectangle.area());
        assertEquals(14.0, rectangle.perimeter());
    }

    @Test
    void fractionalDimensionsAreSupported() {
        Rectangle rectangle = new Rectangle();
        rectangle.setWidth(2.5);
        rectangle.setHeight(1.5);
        assertEquals(3.75, rectangle.area(), 1e-9);
        assertEquals(8.0, rectangle.perimeter(), 1e-9);
    }

    @Test
    void invalidWidthIsRejectedAndPreviousValueIsKept() {
        Rectangle rectangle = new Rectangle();
        rectangle.setWidth(5.0);
        assertThrows(IllegalArgumentException.class, () -> rectangle.setWidth(0));
        assertThrows(IllegalArgumentException.class, () -> rectangle.setWidth(-2));
        assertThrows(IllegalArgumentException.class, () -> rectangle.setWidth(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> rectangle.setWidth(Double.POSITIVE_INFINITY));
        assertEquals(5.0, rectangle.getWidth());
    }

    @Test
    void invalidHeightIsRejectedAndPreviousValueIsKept() {
        Rectangle rectangle = new Rectangle();
        rectangle.setHeight(5.0);
        assertThrows(IllegalArgumentException.class, () -> rectangle.setHeight(0));
        assertThrows(IllegalArgumentException.class, () -> rectangle.setHeight(-2));
        assertThrows(IllegalArgumentException.class, () -> rectangle.setHeight(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> rectangle.setHeight(Double.NEGATIVE_INFINITY));
        assertEquals(5.0, rectangle.getHeight());
    }
}
