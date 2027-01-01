package com.dsa.stage06.searching;

import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.function.IntUnaryOperator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TernarySearchTest {

    @Test
    void peakIndexFindsInteriorPeak() {
        assertEquals(3, TernarySearch.peakIndex(new int[]{1, 3, 5, 7, 6, 4, 2}));
        assertEquals(1, TernarySearch.peakIndex(new int[]{1, 3, 2}));
        assertEquals(2, TernarySearch.peakIndex(new int[]{1, 2, 3, 2, 1}));
        assertEquals(2, TernarySearch.peakIndex(new int[]{-10, -5, -1, -3, -8}));
    }

    @Test
    void peakIndexHandlesMonotonicAndSingleElementArrays() {
        assertEquals(4, TernarySearch.peakIndex(new int[]{1, 2, 3, 4, 5}));
        assertEquals(0, TernarySearch.peakIndex(new int[]{5, 4, 3, 2, 1}));
        assertEquals(0, TernarySearch.peakIndex(new int[]{7}));
        assertEquals(1, TernarySearch.peakIndex(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}));
        assertEquals(0, TernarySearch.peakIndex(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE}));
    }

    @Test
    void ternaryMaxFindsMaximumOfUnimodalFunctions() {
        IntUnaryOperator concave = x -> -(x - 3) * (x - 3) + 10;
        assertEquals(10, TernarySearch.ternaryMax(concave, -5, 10));
        assertEquals(0, TernarySearch.ternaryMax(x -> -Math.abs(x - 7), 0, 10));
        assertEquals(11, TernarySearch.ternaryMax(x -> 2 * x + 1, -5, 5));
        assertEquals(15, TernarySearch.ternaryMax(x -> 10 - x, -5, 5));
        assertEquals(81, TernarySearch.ternaryMax(x -> x * x, 1, 9));
        assertEquals(100, TernarySearch.ternaryMax(x -> x * x, -10, -2));
        assertEquals(42, TernarySearch.ternaryMax(x -> 42, 1, 100));
        assertEquals(4, TernarySearch.ternaryMax(x -> Math.min(x, 4), 0, 10));
        assertEquals(7, TernarySearch.ternaryMax(x -> x + 4, 3, 3));
        assertEquals(6, TernarySearch.ternaryMax(x -> -x * x - 2 * x + 5, -5, 3));
    }

    @Test
    void invalidInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> TernarySearch.peakIndex(null));
        assertThrows(IllegalArgumentException.class, () -> TernarySearch.peakIndex(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> TernarySearch.ternaryMax(null, 0, 5));
        assertThrows(IllegalArgumentException.class, () -> TernarySearch.ternaryMax(x -> x, 5, 4));
    }

    @Test
    void ternaryMaxAgreesWithBruteForceOnSeededRandomConcaveFunctions() {
        Random random = new Random(808L);
        for (int trial = 0; trial < 100; trial++) {
            int peak = random.nextInt(41) - 20;
            int offset = random.nextInt(101) - 50;
            int left = random.nextInt(21) - 10;
            int right = left + random.nextInt(20);
            IntUnaryOperator function = x -> offset - (x - peak) * (x - peak);
            int expected = Integer.MIN_VALUE;
            for (int x = left; x <= right; x++) {
                expected = Math.max(expected, function.applyAsInt(x));
            }
            assertEquals(expected, TernarySearch.ternaryMax(function, left, right));
        }
    }
}
