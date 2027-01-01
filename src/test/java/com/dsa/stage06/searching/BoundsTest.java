package com.dsa.stage06.searching;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BoundsTest {

    @Test
    void boundsLocateDuplicatesAndInsertionPositions() {
        int[] array = {1, 2, 2, 2, 4, 5};
        assertEquals(1, Bounds.lowerBound(array, 2));
        assertEquals(4, Bounds.upperBound(array, 2));
        assertEquals(0, Bounds.lowerBound(array, 1));
        assertEquals(1, Bounds.upperBound(array, 1));
        assertEquals(5, Bounds.lowerBound(array, 5));
        assertEquals(6, Bounds.upperBound(array, 5));
        assertEquals(4, Bounds.lowerBound(array, 3));
        assertEquals(4, Bounds.upperBound(array, 3));
    }

    @Test
    void targetsOutsideRangeReturnZeroOrLength() {
        int[] array = {10, 20, 30};
        assertEquals(0, Bounds.lowerBound(array, 5));
        assertEquals(0, Bounds.upperBound(array, 5));
        assertEquals(3, Bounds.lowerBound(array, 35));
        assertEquals(3, Bounds.upperBound(array, 35));
    }

    @Test
    void handlesEmptySingleAndAllEqualArrays() {
        assertEquals(0, Bounds.lowerBound(new int[0], 4));
        assertEquals(0, Bounds.upperBound(new int[0], 4));
        int[] single = {5};
        assertEquals(0, Bounds.lowerBound(single, 4));
        assertEquals(0, Bounds.upperBound(single, 4));
        assertEquals(0, Bounds.lowerBound(single, 5));
        assertEquals(1, Bounds.upperBound(single, 5));
        assertEquals(1, Bounds.lowerBound(single, 6));
        assertEquals(1, Bounds.upperBound(single, 6));
        int[] equal = {3, 3, 3};
        assertEquals(0, Bounds.lowerBound(equal, 3));
        assertEquals(3, Bounds.upperBound(equal, 3));
        assertEquals(0, Bounds.lowerBound(equal, 2));
        assertEquals(0, Bounds.upperBound(equal, 2));
        assertEquals(3, Bounds.lowerBound(equal, 4));
        assertEquals(3, Bounds.upperBound(equal, 4));
    }

    @Test
    void handlesNegativeAndBoundaryValues() {
        int[] array = {Integer.MIN_VALUE, -8, -8, 0, Integer.MAX_VALUE};
        assertEquals(0, Bounds.lowerBound(array, Integer.MIN_VALUE));
        assertEquals(1, Bounds.upperBound(array, Integer.MIN_VALUE));
        assertEquals(1, Bounds.lowerBound(array, -8));
        assertEquals(3, Bounds.upperBound(array, -8));
        assertEquals(4, Bounds.lowerBound(array, Integer.MAX_VALUE));
        assertEquals(5, Bounds.upperBound(array, Integer.MAX_VALUE));
        assertEquals(0, Bounds.lowerBound(array, Integer.MIN_VALUE));
        assertEquals(5, Bounds.upperBound(array, Integer.MAX_VALUE));
    }

    @Test
    void boundsAgreeWithLinearScanOnSeededRandomInputs() {
        Random random = new Random(404L);
        for (int trial = 0; trial < 120; trial++) {
            int size = random.nextInt(30);
            int[] array = new int[size];
            for (int i = 0; i < size; i++) {
                array[i] = random.nextInt(21) - 10;
            }
            Arrays.sort(array);
            int target = random.nextInt(25) - 12;
            int expectedLower = 0;
            while (expectedLower < size && array[expectedLower] < target) {
                expectedLower++;
            }
            int expectedUpper = 0;
            while (expectedUpper < size && array[expectedUpper] <= target) {
                expectedUpper++;
            }
            assertEquals(expectedLower, Bounds.lowerBound(array, target));
            assertEquals(expectedUpper, Bounds.upperBound(array, target));
        }
    }

    @Test
    void nullArrayIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> Bounds.lowerBound(null, 1));
        assertThrows(IllegalArgumentException.class, () -> Bounds.upperBound(null, 1));
    }
}
