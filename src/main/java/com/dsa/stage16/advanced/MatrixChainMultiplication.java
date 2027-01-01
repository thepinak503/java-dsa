package com.dsa.stage16.advanced;
import java.util.Arrays;

public class MatrixChainMultiplication {
    public static int minCost(int[] dimensions) {
        if (dimensions == null || dimensions.length < 2) return 0;
        int n = dimensions.length - 1;
        int[][] dp = new int[n][n];
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;
                for (int k = i; k < j; k++) {
                    int cost = dp[i][k] + dp[k + 1][j] + dimensions[i] * dimensions[k + 1] * dimensions[j + 1];
                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }
        return dp[0][n - 1];
    }
    public static int minCostMemo(int[] dimensions) {
        if (dimensions == null || dimensions.length < 2) return 0;
        int n = dimensions.length - 1;
        int[][] memo = new int[n][n];
        for (int[] row : memo) Arrays.fill(row, -1);
        return minCostMemoHelper(dimensions, 0, n - 1, memo);
    }
    private static int minCostMemoHelper(int[] dim, int i, int j, int[][] memo) {
        if (i >= j) return 0;
        if (memo[i][j] != -1) return memo[i][j];
        int min = Integer.MAX_VALUE;
        for (int k = i; k < j; k++) {
            int cost = minCostMemoHelper(dim, i, k, memo) + minCostMemoHelper(dim, k + 1, j, memo)
                + dim[i] * dim[k + 1] * dim[j + 1];
            min = Math.min(min, cost);
        }
        memo[i][j] = min;
        return min;
    }
    public static int minCostBrute(int[] dimensions) {
        return minCostBruteHelper(dimensions, 0, dimensions.length - 2);
    }
    private static int minCostBruteHelper(int[] dim, int i, int j) {
        if (i >= j) return 0;
        int min = Integer.MAX_VALUE;
        for (int k = i; k < j; k++) {
            int cost = minCostBruteHelper(dim, i, k) + minCostBruteHelper(dim, k + 1, j)
                + dim[i] * dim[k + 1] * dim[j + 1];
            min = Math.min(min, cost);
        }
        return min;
    }
}