package com.dsa.stage16.fundamentals;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ClimbingStairsTest {
    @Test
    void countWaysHandlesBaseCases() {
        assertEquals(1, ClimbingStairs.countWays(0));
        assertEquals(1, ClimbingStairs.countWays(1));
        assertEquals(2, ClimbingStairs.countWays(2));
        assertEquals(3, ClimbingStairs.countWays(3));
        assertEquals(8, ClimbingStairs.countWays(5));
    }
    @Test
    void minCostClimbingStairsHandlesKnownValues() {
        assertEquals(15, ClimbingStairs.minCostClimbingStairs(new int[]{10, 15, 20}));
        assertEquals(6, ClimbingStairs.minCostClimbingStairs(new int[]{1, 100, 1, 1, 1, 100, 1, 1, 100, 1}));
        assertEquals(0, ClimbingStairs.minCostClimbingStairs(new int[]{}));
        assertEquals(5, ClimbingStairs.minCostClimbingStairs(new int[]{5}));
    }
}