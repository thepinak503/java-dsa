package com.dsa.stage04.arrays;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class PrefixSumsTest {

    private final PrefixSums prefixSums = new PrefixSums();
    private final SubarrayUtils subarrays = new SubarrayUtils();

    @Test
    void buildCreatesLeadingZeroAndCumulativeSums() {
        assertArrayEquals(new long[]{0, 3, 1, 6, 10}, prefixSums.build(new int[]{3, -2, 5, 4}));
        assertArrayEquals(new long[]{0}, prefixSums.build(new int[0]));
        assertArrayEquals(new long[]{0, -7}, prefixSums.build(new int[]{-7}));
    }

    @Test
    void buildHandlesValuesExceedingIntRange() {
        long[] prefix = prefixSums.build(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE});
        assertEquals(4294967294L, prefix[2]);
    }

    @Test
    void rangeSumReturnsSumForInclusiveRange() {
        long[] prefix = prefixSums.build(new int[]{3, -2, 5, 4});
        assertEquals(3L, prefixSums.rangeSum(prefix, 0, 0));
        assertEquals(1L, prefixSums.rangeSum(prefix, 0, 1));
        assertEquals(7L, prefixSums.rangeSum(prefix, 1, 3));
        assertEquals(10L, prefixSums.rangeSum(prefix, 0, 3));
        assertEquals(-2L, prefixSums.rangeSum(prefix, 1, 1));
    }

    @Test
    void rangeSumRejectsInvalidRanges() {
        long[] prefix = prefixSums.build(new int[]{1, 2, 3});
        assertThrows(IllegalArgumentException.class, () -> prefixSums.rangeSum(null, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> prefixSums.rangeSum(new long[0], 0, 0));
        assertThrows(IllegalArgumentException.class, () -> prefixSums.rangeSum(prefix, -1, 1));
        assertThrows(IllegalArgumentException.class, () -> prefixSums.rangeSum(prefix, 2, 1));
        assertThrows(IllegalArgumentException.class, () -> prefixSums.rangeSum(prefix, 0, 3));
        assertThrows(IllegalArgumentException.class, () -> prefixSums.rangeSum(prefixSums.build(new int[0]), 0, 0));
    }

    @Test
    void hasZeroSumSubarrayDetectsZeroAndCancellingRuns() {
        assertTrue(prefixSums.hasZeroSumSubarray(new int[]{4, 0, 9}));
        assertTrue(prefixSums.hasZeroSumSubarray(new int[]{3, -3}));
        assertTrue(prefixSums.hasZeroSumSubarray(new int[]{1, 2, -5, 2}));
        assertTrue(prefixSums.hasZeroSumSubarray(new int[]{0}));
        assertFalse(prefixSums.hasZeroSumSubarray(new int[]{1, 2, 3}));
        assertFalse(prefixSums.hasZeroSumSubarray(new int[]{-1, -2, -3}));
        assertFalse(prefixSums.hasZeroSumSubarray(new int[0]));
    }

    @Test
    void seededRandomComparisonWithBruteForceRangeSums() {
        Random random = new Random(7L);
        for (int trial = 0; trial < 50; trial++) {
            int n = 1 + random.nextInt(20);
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = random.nextInt(21) - 10;
            }
            long[] prefix = new long[n + 1];
            long running = 0L;
            for (int i = 0; i < n; i++) {
                running += arr[i];
                prefix[i + 1] = running;
            }
            assertArrayEquals(prefix, prefixSums.build(arr));
            for (int left = 0; left < n; left++) {
                for (int right = left; right < n; right++) {
                    assertEquals(subarrays.sumBrute(arr, left, right), prefixSums.rangeSum(prefix, left, right));
                }
            }
        }
    }

    @Test
    void allMethodsRejectNull() {
        assertThrows(IllegalArgumentException.class, () -> prefixSums.build(null));
        assertThrows(IllegalArgumentException.class, () -> prefixSums.hasZeroSumSubarray(null));
    }
}
