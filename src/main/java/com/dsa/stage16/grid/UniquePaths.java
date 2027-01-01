package com.dsa.stage16.grid;

public class UniquePaths {
    public static int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        java.util.Arrays.fill(dp, 1);
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[j] += dp[j - 1];
            }
        }
        return dp[n - 1];
    }
    public static int uniquePathsBrute(int m, int n) {
        return uniquePathsBruteHelper(0, 0, m, n);
    }
    private static int uniquePathsBruteHelper(int r, int c, int m, int n) {
        if (r == m - 1 && c == n - 1) return 1;
        if (r >= m || c >= n) return 0;
        return uniquePathsBruteHelper(r + 1, c, m, n) + uniquePathsBruteHelper(r, c + 1, m, n);
    }
}