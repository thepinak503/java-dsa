package com.dsa.stage04.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SuffixSumsTest {

    private final SuffixSums suffixSums = new SuffixSums();

    @Test
    void buildCreatesTrailingZeroAndCumulativeSumsFromRight() {
        assertArrayEquals(new long[]{10, 7, 9, 4, 0}, suffixSums.build(new int[]{3, -2, 5, 4}));
        assertArrayEquals(new long[]{0}, suffixSums.build(new int[0]));
        assertArrayEquals(new long[]{-7, 0}, suffixSums.build(new int[]{-7}));
    }

    @Test
    void buildHandlesValuesExceedingIntRange() {
        long[] suffix = suffixSums.build(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE});
        assertEquals(4294967294L, suffix[0]);
    }

    @Test
    void suffixMaxGivesMaximumOfEverySuffix() {
        assertArrayEquals(new int[]{9, 9, 5, 4}, suffixSums.suffixMax(new int[]{3, 9, 5, 4}));
        assertArrayEquals(new int[]{-1, -1, -2}, suffixSums.suffixMax(new int[]{-5, -1, -2}));
        assertArrayEquals(new int[]{8}, suffixSums.suffixMax(new int[]{8}));
    }

    @Test
    void suffixMaxHandlesDuplicatesAndEmptyArray() {
        assertArrayEquals(new int[]{6, 6, 6, 2}, suffixSums.suffixMax(new int[]{6, 1, 6, 2}));
        assertArrayEquals(new int[0], suffixSums.suffixMax(new int[0]));
    }

    @Test
    void methodsRejectNull() {
        assertThrows(IllegalArgumentException.class, () -> suffixSums.build(null));
        assertThrows(IllegalArgumentException.class, () -> suffixSums.suffixMax(null));
    }
}
