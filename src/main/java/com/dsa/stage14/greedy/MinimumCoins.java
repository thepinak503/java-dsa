package com.dsa.stage14.greedy;

import java.util.Arrays;

public class MinimumCoins {

    public int greedyCoinChange(int[] coins, int amount) {
        validate(coins, amount);
        if (amount == 0) {
            return 0;
        }
        int[] sorted = coins.clone();
        Arrays.sort(sorted);
        int remaining = amount;
        int used = 0;
        for (int i = sorted.length - 1; i >= 0; i--) {
            int count = remaining / sorted[i];
            used += count;
            remaining -= count * sorted[i];
        }
        return remaining == 0 ? used : -1;
    }

    public int optimalCoins(int[] coins, int amount) {
        validate(coins, amount);
        if (amount == 0) {
            return 0;
        }
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int value = 1; value <= amount; value++) {
            for (int coin : coins) {
                if (coin <= value && dp[value - coin] != Integer.MAX_VALUE) {
                    dp[value] = Math.min(dp[value], dp[value - coin] + 1);
                }
            }
        }
        return dp[amount] == Integer.MAX_VALUE ? -1 : dp[amount];
    }

    public int[] greedyFailsPair() {
        return new int[]{3, 6};
    }

    public int[] greedyFailsPair(int coin) {
        if (coin < 3 || coin > Integer.MAX_VALUE / 2) {
            throw new IllegalArgumentException("Coin must be at least 3 and small enough to double safely");
        }
        return new int[]{coin, 2 * coin};
    }

    private void validate(int[] coins, int amount) {
        if (coins == null) {
            throw new IllegalArgumentException("Coins must not be null");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must not be negative");
        }
        for (int coin : coins) {
            if (coin <= 0) {
                throw new IllegalArgumentException("Each coin value must be positive");
            }
        }
    }
}
