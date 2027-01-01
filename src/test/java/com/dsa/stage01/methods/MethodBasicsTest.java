package com.dsa.stage01.methods;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MethodBasicsTest {
    @Test
    void areaOverloadsResolveByArgumentCountAndType() {
        assertEquals(16.0, MethodBasics.area(4), 0.0);
        assertEquals(6.25, MethodBasics.area(2.5), 0.0);
        assertEquals(12.0, MethodBasics.area(3, 4), 0.0);
        assertEquals(7.0, MethodBasics.area(2.0, 3.5), 0.0);
        assertEquals(0.0, MethodBasics.area(0), 0.0);
        assertEquals(0.0, MethodBasics.area(0.0, 5.0), 0.0);
    }

    @Test
    void areaOverloadsRejectNegativeDimensions() {
        assertThrows(IllegalArgumentException.class, () -> MethodBasics.area(-1));
        assertThrows(IllegalArgumentException.class, () -> MethodBasics.area(-1.5));
        assertThrows(IllegalArgumentException.class, () -> MethodBasics.area(2.0, -3.0));
        assertThrows(IllegalArgumentException.class, () -> MethodBasics.area(-2.0, 3.0));
    }

    @Test
    void varargsSumHandlesZeroOneAndManyArguments() {
        assertEquals(0, MethodBasics.sum());
        assertEquals(5, MethodBasics.sum(5));
        assertEquals(10, MethodBasics.sum(1, 2, 3, 4));
        assertEquals(-5, MethodBasics.sum(-10, 5));
        assertEquals(0, MethodBasics.sum(-3, 0, 3));
    }

    @Test
    void varargsSumRejectsNullArray() {
        assertThrows(IllegalArgumentException.class, () -> MethodBasics.sum((int[]) null));
    }

    @Test
    void varargsAverageComputesMean() {
        assertEquals(2.5, MethodBasics.average(1, 2, 3, 4), 1e-9);
        assertEquals(5.0, MethodBasics.average(5), 0.0);
        assertEquals(-1.5, MethodBasics.average(-1, -2), 1e-9);
    }

    @Test
    void varargsAverageRejectsEmptyAndNullInput() {
        assertThrows(IllegalArgumentException.class, () -> MethodBasics.average());
        assertThrows(IllegalArgumentException.class, () -> MethodBasics.average((double[]) null));
    }
}
