package com.dsa.stage16.advanced;

import java.util.Arrays;

public class BitmaskDp {
    public static int tspMinCost(int[][] cost) {
        if (cost == null || cost.length == 0) return 0;
        int n = cost.length;
        int N = 1 << n;
        int[][] dp = new int[N][n];
        for (int[] row : dp) Arrays.fill(row, Integer.MAX_VALUE / 2);
        dp[1][0] = 0;
        for (int mask = 1; mask < N; mask++) {
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0) continue;
                for (int v = 0; v < n; v++) {
                    if ((mask & (1 << v)) != 0) continue;
                    int nextMask = mask | (1 << v);
                    dp[nextMask][v] = Math.min(dp[nextMask][v], dp[mask][u] + cost[u][v]);
                }
            }
        }
        int min = Integer.MAX_VALUE;
        for (int u = 1; u < n; u++) {
            min = Math.min(min, dp[N - 1][u] + cost[u][0]);
        }
        return min;
    }
}