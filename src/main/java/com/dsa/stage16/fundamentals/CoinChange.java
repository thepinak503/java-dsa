package com.dsa.stage16.fundamentals;

public class CoinChange {
    public static int minCoins(int[] coins, int amount) {
        if (coins == null || amount < 0) return -1;
        int[] dp = new int[amount + 1];
        java.util.Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) dp[i] = Math.min(dp[i], dp[i - coin] + 1);
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }
    public static int countWays(int[] coins, int amount) {
        if (coins == null || amount < 0) return 0;
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) dp[i] += dp[i - coin];
        }
        return dp[amount];
    }
    public static int minCoinsBrute(int[] coins, int amount) {
        if (amount == 0) return 0;
        int min = Integer.MAX_VALUE;
        for (int coin : coins) {
            if (coin <= amount) {
                int res = minCoinsBrute(coins, amount - coin);
                if (res != -1) min = Math.min(min, res + 1);
            }
        }
        return min == Integer.MAX_VALUE ? -1 : min;
    }
}