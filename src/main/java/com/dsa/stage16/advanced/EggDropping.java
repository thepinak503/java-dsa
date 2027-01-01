package com.dsa.stage16.advanced;

public class EggDropping {
    public static int minTrials(int eggs, int floors) {
        if (eggs <= 0 || floors <= 0) return 0;
        if (eggs >= floors) return floors;
        int[][] dp = new int[eggs + 1][floors + 1];
        for (int i = 1; i <= eggs; i++) dp[i][1] = 1;
        for (int f = 1; f <= floors; f++) dp[1][f] = f;
        for (int e = 2; e <= eggs; e++) {
            for (int f = 2; f <= floors; f++) {
                dp[e][f] = Integer.MAX_VALUE;
                for (int x = 1; x <= f; x++) {
                    int worst = 1 + Math.max(dp[e - 1][x - 1], dp[e][f - x]);
                    dp[e][f] = Math.min(dp[e][f], worst);
                }
            }
        }
        return dp[eggs][floors];
    }
    public static int minTrialsOptimized(int eggs, int floors) {
        if (eggs <= 0 || floors <= 0) return 0;
        int[] dp = new int[eggs + 1];
        int moves = 0;
        while (dp[eggs] < floors) {
            moves++;
            for (int e = eggs; e >= 1; e--) {
                dp[e] = dp[e] + dp[e - 1] + 1;
            }
        }
        return moves;
    }
    public static int minTrialsBrute(int eggs, int floors) {
        if (floors <= 1 || eggs == 1) return floors;
        int min = Integer.MAX_VALUE;
        for (int x = 1; x <= floors; x++) {
            int worst = 1 + Math.max(minTrialsBrute(eggs - 1, x - 1), minTrialsBrute(eggs, floors - x));
            min = Math.min(min, worst);
        }
        return min;
    }
}