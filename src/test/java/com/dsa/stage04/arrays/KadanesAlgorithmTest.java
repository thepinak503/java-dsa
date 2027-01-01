package com.dsa.stage04.arrays;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class KadanesAlgorithmTest {

    private final KadanesAlgorithm kadane = new KadanesAlgorithm();

    @Test
    void bruteAndOptimalAgreeOnFixedCases() {
        assertEquals(6L, kadane.maxSubarraySumBrute(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        assertEquals(6L, kadane.maxSubarraySum(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        assertEquals(6L, kadane.maxSubarraySumBrute(new int[]{1, 2, 3}));
        assertEquals(6L, kadane.maxSubarraySum(new int[]{1, 2, 3}));
        assertEquals(-2L, kadane.maxSubarraySumBrute(new int[]{-5, -2, -8}));
        assertEquals(-2L, kadane.maxSubarraySum(new int[]{-5, -2, -8}));
        assertEquals(0L, kadane.maxSubarraySumBrute(new int[]{-1, 0, -3}));
        assertEquals(0L, kadane.maxSubarraySum(new int[]{-1, 0, -3}));
    }

    @Test
    void handlesSingleElementZeroAndLargeValues() {
        assertEquals(-9L, kadane.maxSubarraySum(new int[]{-9}));
        assertEquals(7L, kadane.maxSubarraySum(new int[]{7}));
        assertEquals(0L, kadane.maxSubarraySum(new int[]{0}));
        assertEquals(4294967294L, kadane.maxSubarraySum(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}));
        assertEquals(4294967294L, kadane.maxSubarraySumBrute(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}));
    }

    @Test
    void indicesMatchMaximumSumSubarray() {
        long[] result = kadane.maxSubarrayWithIndices(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4});
        assertEquals(3L, result[0]);
        assertEquals(6L, result[1]);
        assertEquals(6L, result[2]);

        long[] allNegative = kadane.maxSubarrayWithIndices(new int[]{-5, -2, -8});
        assertEquals(1L, allNegative[0]);
        assertEquals(1L, allNegative[1]);
        assertEquals(-2L, allNegative[2]);

        long[] single = kadane.maxSubarrayWithIndices(new int[]{4});
        assertEquals(0L, single[0]);
        assertEquals(0L, single[1]);
        assertEquals(4L, single[2]);
    }

    @Test
    void withIndicesReconstructsCorrectSumOnFixedArrays() {
        int[][] cases = {
            {1, 2, 3, -10, 4, 5},
            {-1, -2, -3},
            {5, -1, 5, -10, 6},
            {0, -4, 0, 0}
        };
        for (int[] arr : cases) {
            long[] result = kadane.maxSubarrayWithIndices(arr);
            int start = (int) result[0];
            int end = (int) result[1];
            long sum = 0L;
            for (int i = start; i <= end; i++) {
                sum += arr[i];
            }
            assertEquals(sum, result[2]);
            assertEquals(kadane.maxSubarraySum(arr), result[2]);
        }
    }

    @Test
    void seededRandomComparisonBetweenBruteAndOptimal() {
        Random random = new Random(123L);
        for (int trial = 0; trial < 200; trial++) {
            int n = 1 + random.nextInt(20);
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = random.nextInt(31) - 15;
            }
            long optimal = kadane.maxSubarraySum(arr);
            assertEquals(kadane.maxSubarraySumBrute(arr), optimal);
            long[] indices = kadane.maxSubarrayWithIndices(arr);
            assertEquals(optimal, indices[2]);
            assertTrue(indices[0] >= 0 && indices[1] < n && indices[0] <= indices[1]);
            long sum = 0L;
            for (int i = (int) indices[0]; i <= (int) indices[1]; i++) {
                sum += arr[i];
            }
            assertEquals(optimal, sum);
        }
    }

    @Test
    void allMethodsRejectNullOrEmptyArrays() {
        assertThrows(IllegalArgumentException.class, () -> kadane.maxSubarraySumBrute(null));
        assertThrows(IllegalArgumentException.class, () -> kadane.maxSubarraySum(null));
        assertThrows(IllegalArgumentException.class, () -> kadane.maxSubarrayWithIndices(null));
        assertThrows(IllegalArgumentException.class, () -> kadane.maxSubarraySumBrute(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> kadane.maxSubarraySum(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> kadane.maxSubarrayWithIndices(new int[0]));
    }
}
