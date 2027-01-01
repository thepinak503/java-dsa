package com.dsa.stage06.searching;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class QuickSelectTest {

    @Test
    void kthSmallestAndKthLargestMatchSortedOrder() {
        int[] values = {7, 10, 4, 3, 20, 15};
        int[] original = values.clone();
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        assertEquals(7, QuickSelect.kthSmallest(values, 3));
        assertEquals(10, QuickSelect.kthLargest(values, 3));
        for (int k = 1; k <= values.length; k++) {
            assertEquals(sorted[k - 1], QuickSelect.kthSmallest(values, k));
            assertEquals(sorted[values.length - k], QuickSelect.kthLargest(values, k));
        }
        assertArrayEquals(original, values);
    }

    @Test
    void handlesDuplicatesNegativesAndBoundaryValues() {
        int[] duplicates = {4, 4, 2, 2, 9, 9};
        assertEquals(2, QuickSelect.kthSmallest(duplicates, 1));
        assertEquals(2, QuickSelect.kthSmallest(duplicates, 2));
        assertEquals(4, QuickSelect.kthSmallest(duplicates, 3));
        assertEquals(9, QuickSelect.kthSmallest(duplicates, 5));
        assertEquals(9, QuickSelect.kthLargest(duplicates, 2));
        assertEquals(4, QuickSelect.kthLargest(duplicates, 4));
        int[] boundaries = {Integer.MAX_VALUE, Integer.MIN_VALUE, -5, 0};
        assertEquals(Integer.MIN_VALUE, QuickSelect.kthSmallest(boundaries, 1));
        assertEquals(-5, QuickSelect.kthSmallest(boundaries, 2));
        assertEquals(0, QuickSelect.kthSmallest(boundaries, 3));
        assertEquals(Integer.MAX_VALUE, QuickSelect.kthLargest(boundaries, 1));
        assertEquals(0, QuickSelect.kthLargest(boundaries, 2));
    }

    @Test
    void handlesSingleAndAllEqualArrays() {
        int[] single = {42};
        assertEquals(42, QuickSelect.kthSmallest(single, 1));
        assertEquals(42, QuickSelect.kthLargest(single, 1));
        int[] equal = {5, 5, 5, 5};
        for (int k = 1; k <= equal.length; k++) {
            assertEquals(5, QuickSelect.kthSmallest(equal, k));
            assertEquals(5, QuickSelect.kthLargest(equal, k));
        }
    }

    @Test
    void invalidInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.kthSmallest(null, 1));
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.kthLargest(null, 1));
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.kthSmallest(new int[0], 1));
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.kthLargest(new int[0], 1));
        int[] values = {1, 2, 3};
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.kthSmallest(values, 0));
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.kthSmallest(values, 4));
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.kthSmallest(values, -1));
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.kthLargest(values, 0));
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.kthLargest(values, 4));
        assertThrows(IllegalArgumentException.class, () -> QuickSelect.kthLargest(values, -2));
    }

    @Test
    void resultsMatchSortedArrayOnSeededRandomInputs() {
        Random random = new Random(909L);
        for (int trial = 0; trial < 150; trial++) {
            int size = 1 + random.nextInt(25);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(61) - 30;
            }
            int[] original = values.clone();
            int[] sorted = values.clone();
            Arrays.sort(sorted);
            for (int k = 1; k <= size; k++) {
                assertEquals(sorted[k - 1], QuickSelect.kthSmallest(values, k));
                assertEquals(sorted[size - k], QuickSelect.kthLargest(values, k));
            }
            assertArrayEquals(original, values);
        }
    }
}
