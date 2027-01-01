package com.dsa.stage04.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayStatisticsTest {

    private final ArrayStatistics stats = new ArrayStatistics();

    @Test
    void maxAndMinHandleNormalArrays() {
        int[] arr = {3, -1, 7, 7, 2};
        assertEquals(7, stats.max(arr));
        assertEquals(-1, stats.min(arr));
    }

    @Test
    void maxAndMinHandleSingleNegativeAndBoundaryValues() {
        assertEquals(-9, stats.max(new int[]{-9}));
        assertEquals(-9, stats.min(new int[]{-9}));
        assertEquals(Integer.MAX_VALUE, stats.max(new int[]{-5, Integer.MAX_VALUE, 0}));
        assertEquals(Integer.MIN_VALUE, stats.min(new int[]{-5, Integer.MIN_VALUE, 0}));
        assertEquals(4, stats.max(new int[]{4, 4, 4}));
        assertEquals(4, stats.min(new int[]{4, 4, 4}));
    }

    @Test
    void secondLargestIsStrictAndIgnoresDuplicates() {
        assertEquals(3, stats.secondLargest(new int[]{1, 5, 3, 5, 2}));
        assertEquals(-2, stats.secondLargest(new int[]{-2, -5, -1}));
        assertEquals(Integer.MIN_VALUE, stats.secondLargest(new int[]{Integer.MIN_VALUE, 0}));
        assertEquals(Integer.MIN_VALUE, stats.secondLargest(new int[]{0, Integer.MIN_VALUE, 0}));
    }

    @Test
    void secondSmallestIsStrictAndIgnoresDuplicates() {
        assertEquals(2, stats.secondSmallest(new int[]{1, 5, 3, 1, 2}));
        assertEquals(-2, stats.secondSmallest(new int[]{-2, -5, -1}));
        assertEquals(Integer.MAX_VALUE, stats.secondSmallest(new int[]{Integer.MAX_VALUE, 0}));
        assertEquals(Integer.MAX_VALUE, stats.secondSmallest(new int[]{0, Integer.MAX_VALUE, 0}));
    }

    @Test
    void strictSecondValuesRejectArraysWithoutTwoDistinctValues() {
        assertThrows(IllegalArgumentException.class, () -> stats.secondLargest(new int[]{4}));
        assertThrows(IllegalArgumentException.class, () -> stats.secondLargest(new int[]{4, 4, 4}));
        assertThrows(IllegalArgumentException.class, () -> stats.secondSmallest(new int[]{4}));
        assertThrows(IllegalArgumentException.class, () -> stats.secondSmallest(new int[]{4, 4, 4}));
    }

    @Test
    void allMethodsRejectNullOrEmptyArrays() {
        assertThrows(IllegalArgumentException.class, () -> stats.max(null));
        assertThrows(IllegalArgumentException.class, () -> stats.min(null));
        assertThrows(IllegalArgumentException.class, () -> stats.secondLargest(null));
        assertThrows(IllegalArgumentException.class, () -> stats.secondSmallest(null));
        assertThrows(IllegalArgumentException.class, () -> stats.max(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> stats.min(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> stats.secondLargest(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> stats.secondSmallest(new int[0]));
    }
}
