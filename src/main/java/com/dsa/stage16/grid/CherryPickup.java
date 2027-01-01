package com.dsa.stage16.grid;

public class CherryPickup {
    public static int cherryPickup(int[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int n = grid.length;
        int[][] dp = new int[n][n];
        for (int[] row : dp) java.util.Arrays.fill(row, Integer.MIN_VALUE);
        dp[0][0] = grid[0][0];
        for (int k = 1; k <= 2 * n - 2; k++) {
            int[][] newDp = new int[n][n];
            for (int[] row : newDp) java.util.Arrays.fill(row, Integer.MIN_VALUE);
            for (int r1 = Math.max(0, k - n + 1); r1 <= Math.min(n - 1, k); r1++) {
                int c1 = k - r1;
                if (c1 < 0 || c1 >= n || grid[r1][c1] == -1) continue;
                for (int r2 = Math.max(0, k - n + 1); r2 <= Math.min(n - 1, k); r2++) {
                    int c2 = k - r2;
                    if (c2 < 0 || c2 >= n || grid[r2][c2] == -1) continue;
                    int cherries = grid[r1][c1];
                    if (r1 != r2 || c1 != c2) cherries += grid[r2][c2];
                    int maxPrev = Integer.MIN_VALUE;
                    for (int dr1 = 0; dr1 <= 1; dr1++) {
                        for (int dr2 = 0; dr2 <= 1; dr2++) {
                            int prevR1 = r1 - dr1, prevR2 = r2 - dr2;
                            if (prevR1 >= 0 && prevR2 >= 0) {
                                maxPrev = Math.max(maxPrev, dp[prevR1][prevR2]);
                            }
                        }
                    }
                    if (maxPrev != Integer.MIN_VALUE) {
                        newDp[r1][r2] = maxPrev + cherries;
                    }
                }
            }
            dp = newDp;
        }
        return Math.max(0, dp[n - 1][n - 1]);
    }
}