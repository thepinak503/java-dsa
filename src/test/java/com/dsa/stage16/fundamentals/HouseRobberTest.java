package com.dsa.stage16.fundamentals;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class HouseRobberTest {
    @Test
    void robHandlesBaseCases() {
        assertEquals(0, HouseRobber.rob(new int[]{}));
        assertEquals(5, HouseRobber.rob(new int[]{5}));
        assertEquals(5, HouseRobber.rob(new int[]{5, 3}));
    }
    @Test
    void robHandlesKnownValues() {
        assertEquals(4, HouseRobber.rob(new int[]{1, 2, 3, 1}));
        assertEquals(12, HouseRobber.rob(new int[]{2, 7, 9, 3, 1}));
        assertEquals(4, HouseRobber.rob(new int[]{2, 1, 1, 2}));
    }
    @Test
    void robCircularHandlesKnownValues() {
        assertEquals(3, HouseRobber.robCircular(new int[]{2, 3, 2}));
        assertEquals(4, HouseRobber.robCircular(new int[]{1, 2, 3, 1}));
        assertEquals(5, HouseRobber.robCircular(new int[]{5}));
        assertEquals(5, HouseRobber.robCircular(new int[]{5, 3}));
    }
    @Test
    void robMatchesBruteOnSmallInputs() {
        Random rand = new Random(123);
        for (int n = 0; n <= 10; n++) {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = rand.nextInt(10);
            assertEquals(bruteRob(arr), HouseRobber.rob(arr));
        }
    }
    private int bruteRob(int[] nums) {
        int n = nums.length;
        int max = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            boolean valid = true;
            int sum = 0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    if (i > 0 && (mask & (1 << (i - 1))) != 0) { valid = false; break; }
                    sum += nums[i];
                }
            }
            if (valid) max = Math.max(max, sum);
        }
        return max;
    }
}