package com.dsa.stage05.analysis;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FibonacciCostComparisonTest {

    @Test
    void naiveCallCountForTenIsOneHundredSeventySeven() {
        assertEquals(177L, FibonacciCostComparison.fibonacciCallCount(10));
    }

    @Test
    void naiveCallCountsMatchSmallValues() {
        assertEquals(1L, FibonacciCostComparison.fibonacciCallCount(0));
        assertEquals(1L, FibonacciCostComparison.fibonacciCallCount(1));
        assertEquals(3L, FibonacciCostComparison.fibonacciCallCount(2));
        assertEquals(5L, FibonacciCostComparison.fibonacciCallCount(3));
        assertEquals(9L, FibonacciCostComparison.fibonacciCallCount(4));
        assertEquals(15L, FibonacciCostComparison.fibonacciCallCount(5));
        assertEquals(25L, FibonacciCostComparison.fibonacciCallCount(6));
        assertEquals(21891L, FibonacciCostComparison.fibonacciCallCount(20));
    }

    @Test
    void naiveCallCountFollowsRecurrence() {
        for (int n = 2; n <= 15; n++) {
            long expected = 1
                    + FibonacciCostComparison.fibonacciCallCount(n - 1)
                    + FibonacciCostComparison.fibonacciCallCount(n - 2);
            assertEquals(expected, FibonacciCostComparison.fibonacciCallCount(n));
        }
    }

    @Test
    void iterativeStepsAreZeroForBaseCases() {
        assertEquals(0, FibonacciCostComparison.fibIterativeSteps(0));
        assertEquals(0, FibonacciCostComparison.fibIterativeSteps(1));
    }

    @Test
    void iterativeStepsGrowLinearly() {
        assertEquals(1, FibonacciCostComparison.fibIterativeSteps(2));
        assertEquals(4, FibonacciCostComparison.fibIterativeSteps(5));
        assertEquals(9, FibonacciCostComparison.fibIterativeSteps(10));
        assertEquals(19, FibonacciCostComparison.fibIterativeSteps(20));
        for (int n = 2; n <= 30; n++) {
            assertEquals(n - 1, FibonacciCostComparison.fibIterativeSteps(n));
        }
    }

    @Test
    void naiveCostDwarfsIterativeCost() {
        for (int n = 10; n <= 25; n++) {
            long naiveCalls = FibonacciCostComparison.fibonacciCallCount(n);
            int iterativeSteps = FibonacciCostComparison.fibIterativeSteps(n);
            assertTrue(naiveCalls > iterativeSteps);
        }
        assertEquals(177L, FibonacciCostComparison.fibonacciCallCount(10));
        assertEquals(9, FibonacciCostComparison.fibIterativeSteps(10));
    }

    @Test
    void invalidIndicesAreRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> FibonacciCostComparison.fibonacciCallCount(-1));
        assertThrows(IllegalArgumentException.class,
                () -> FibonacciCostComparison.fibIterativeSteps(-1));
        assertThrows(IllegalArgumentException.class,
                () -> FibonacciCostComparison.fibonacciCallCount(90));
    }

    @Test
    void largestSupportedNaiveIndexStaysPositive() {
        long calls = FibonacciCostComparison.fibonacciCallCount(89);
        assertTrue(calls > 0);
        assertEquals(5760134388741632239L, calls);
    }
}
