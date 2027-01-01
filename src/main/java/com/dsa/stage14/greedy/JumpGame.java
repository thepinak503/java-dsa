package com.dsa.stage14.greedy;

import java.util.Arrays;

public class JumpGame {

    public boolean canJump(int[] nums) {
        validate(nums);
        long maxReach = 0L;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) {
                return false;
            }
            maxReach = Math.max(maxReach, (long) i + nums[i]);
            if (maxReach >= nums.length - 1) {
                return true;
            }
        }
        return true;
    }

    public int minJumps(int[] nums) {
        validate(nums);
        int n = nums.length;
        if (n == 1) {
            return 0;
        }
        int jumps = 0;
        long currentEnd = 0L;
        long farthest = 0L;
        for (int i = 0; i < n - 1; i++) {
            if (i > farthest) {
                return -1;
            }
            farthest = Math.max(farthest, (long) i + nums[i]);
            if (i == currentEnd) {
                if (farthest <= i) {
                    return -1;
                }
                jumps++;
                currentEnd = farthest;
                if (currentEnd >= n - 1) {
                    return jumps;
                }
            }
        }
        return -1;
    }

    public int minJumpsDp(int[] nums) {
        validate(nums);
        int n = nums.length;
        if (n == 1) {
            return 0;
        }
        int[] dp = new int[n];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] != Integer.MAX_VALUE && (long) j + nums[j] >= i) {
                    dp[i] = Math.min(dp[i], dp[j] + 1);
                }
            }
        }
        return dp[n - 1] == Integer.MAX_VALUE ? -1 : dp[n - 1];
    }

    private void validate(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("Jump array must not be null");
        }
        if (nums.length == 0) {
            throw new IllegalArgumentException("Jump array must not be empty");
        }
        for (int value : nums) {
            if (value < 0) {
                throw new IllegalArgumentException("Jump lengths must not be negative");
            }
        }
    }
}
