package com.dsa.stage16.knapsack;

public class Knapsack01 {
    public static int maxValue(int[] weights, int[] values, int capacity) {
        if (weights == null || values == null || weights.length != values.length || capacity <= 0) return 0;
        int n = weights.length;
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < n; i++) {
            for (int w = capacity; w >= weights[i]; w--) {
                dp[w] = Math.max(dp[w], dp[w - weights[i]] + values[i]);
            }
        }
        return dp[capacity];
    }
    public static int maxValue2D(int[] weights, int[] values, int capacity) {
        if (weights == null || values == null || weights.length != values.length || capacity <= 0) return 0;
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = dp[i - 1][w];
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(dp[i][w], dp[i - 1][w - weights[i - 1]] + values[i - 1]);
                }
            }
        }
        return dp[n][capacity];
    }
    public static int maxValueBrute(int[] weights, int[] values, int capacity) {
        return maxValueBruteHelper(weights, values, capacity, 0);
    }
    private static int maxValueBruteHelper(int[] weights, int[] values, int capacity, int index) {
        if (index >= weights.length || capacity <= 0) return 0;
        int take = 0;
        if (weights[index] <= capacity) {
            take = values[index] + maxValueBruteHelper(weights, values, capacity - weights[index], index + 1);
        }
        int skip = maxValueBruteHelper(weights, values, capacity, index + 1);
        return Math.max(take, skip);
    }
}