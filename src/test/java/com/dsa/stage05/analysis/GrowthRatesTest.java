package com.dsa.stage05.analysis;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GrowthRatesTest {

    @Test
    void constantStepsAreAlwaysOne() {
        assertEquals(1L, GrowthRates.constantSteps(0));
        assertEquals(1L, GrowthRates.constantSteps(1));
        assertEquals(1L, GrowthRates.constantSteps(1000000));
    }

    @Test
    void logarithmicStepsCountHalvings() {
        assertEquals(0L, GrowthRates.logarithmicSteps(0));
        assertEquals(0L, GrowthRates.logarithmicSteps(1));
        assertEquals(1L, GrowthRates.logarithmicSteps(2));
        assertEquals(2L, GrowthRates.logarithmicSteps(4));
        assertEquals(3L, GrowthRates.logarithmicSteps(8));
        assertEquals(4L, GrowthRates.logarithmicSteps(16));
        assertEquals(9L, GrowthRates.logarithmicSteps(1000));
    }

    @Test
    void linearAndLinearithmicStepsMatchFormulas() {
        for (int n : new int[] {1, 2, 4, 8, 16, 32, 64}) {
            assertEquals(n, GrowthRates.linearSteps(n));
            assertEquals((long) n * GrowthRates.logarithmicSteps(n),
                    GrowthRates.linearithmicSteps(n));
        }
        assertEquals(64L, GrowthRates.linearithmicSteps(16));
    }

    @Test
    void quadraticStepsGrowAsSquare() {
        assertEquals(0L, GrowthRates.quadraticSteps(0));
        assertEquals(1L, GrowthRates.quadraticSteps(1));
        assertEquals(256L, GrowthRates.quadraticSteps(16));
        assertEquals(1000000L, GrowthRates.quadraticSteps(1000));
    }

    @Test
    void exponentialStepsGrowAsPowerOfTwo() {
        assertEquals(1L, GrowthRates.exponentialSteps(0));
        assertEquals(2L, GrowthRates.exponentialSteps(1));
        assertEquals(1024L, GrowthRates.exponentialSteps(10));
        assertEquals(65536L, GrowthRates.exponentialSteps(16));
        assertTrue(GrowthRates.exponentialSteps(62) > 0);
    }

    @Test
    void classesAreOrderedAtSixteen() {
        int n = 16;
        long constant = GrowthRates.constantSteps(n);
        long logarithmic = GrowthRates.logarithmicSteps(n);
        long linear = GrowthRates.linearSteps(n);
        long linearithmic = GrowthRates.linearithmicSteps(n);
        long quadratic = GrowthRates.quadraticSteps(n);
        long exponential = GrowthRates.exponentialSteps(n);
        assertTrue(constant < logarithmic);
        assertTrue(logarithmic < linear);
        assertTrue(linear < linearithmic);
        assertTrue(linearithmic < quadratic);
        assertTrue(quadratic < exponential);
    }

    @Test
    void invalidInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> GrowthRates.constantSteps(-1));
        assertThrows(IllegalArgumentException.class, () -> GrowthRates.logarithmicSteps(-1));
        assertThrows(IllegalArgumentException.class, () -> GrowthRates.linearSteps(-1));
        assertThrows(IllegalArgumentException.class, () -> GrowthRates.linearithmicSteps(-1));
        assertThrows(IllegalArgumentException.class, () -> GrowthRates.quadraticSteps(-1));
        assertThrows(IllegalArgumentException.class, () -> GrowthRates.exponentialSteps(-1));
        assertThrows(IllegalArgumentException.class, () -> GrowthRates.exponentialSteps(63));
    }
}
