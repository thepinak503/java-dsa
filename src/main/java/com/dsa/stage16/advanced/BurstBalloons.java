package com.dsa.stage16.advanced;

import java.util.Arrays;

public class BurstBalloons {
    public static int maxCoins(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int n = nums.length;
        int[] val = new int[n + 2];
        val[0] = val[n + 1] = 1;
        for (int i = 0; i < n; i++) val[i + 1] = nums[i];
        int[][] dp = new int[n + 2][n + 2];
        for (int len = 2; len <= n + 1; len++) {
            for (int left = 0; left <= n - len + 1; left++) {
                int right = left + len;
                for (int k = left + 1; k < right; k++) {
                    int coins = val[left] * val[k] * val[right];
                    dp[left][right] = Math.max(dp[left][right], dp[left][k] + dp[k][right] + coins);
                }
            }
        }
        return dp[0][n + 1];
    }
}