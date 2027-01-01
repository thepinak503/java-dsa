package com.dsa.stage16.advanced;

import java.util.Arrays;

public class StockTradingDp {
    public static int maxProfitUnlimited(int[] prices) {
        if (prices == null || prices.length <= 1) return 0;
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) profit += prices[i] - prices[i - 1];
        }
        return profit;
    }
    public static int maxProfitWithCooldown(int[] prices) {
        if (prices == null || prices.length <= 1) return 0;
        int n = prices.length;
        int[] hold = new int[n];
        int[] sold = new int[n];
        int[] rest = new int[n];
        hold[0] = -prices[0];
        for (int i = 1; i < n; i++) {
            hold[i] = Math.max(hold[i - 1], rest[i - 1] - prices[i]);
            sold[i] = hold[i - 1] + prices[i];
            rest[i] = Math.max(rest[i - 1], sold[i - 1]);
        }
        return Math.max(sold[n - 1], rest[n - 1]);
    }
    public static int maxProfitWithFee(int[] prices, int fee) {
        if (prices == null || prices.length <= 1) return 0;
        int cash = 0, hold = -prices[0];
        for (int i = 1; i < prices.length; i++) {
            int oldCash = cash;
            cash = Math.max(cash, hold + prices[i] - fee);
            hold = Math.max(hold, oldCash - prices[i]);
        }
        return cash;
    }
    public static int maxProfitAtMostK(int k, int[] prices) {
        if (prices == null || prices.length <= 1 || k <= 0) return 0;
        int n = prices.length;
        if (k >= n / 2) return maxProfitUnlimited(prices);
        int[][] buy = new int[k + 1][n];
        int[][] sell = new int[k + 1][n];
        for (int i = 1; i <= k; i++) {
            buy[i][0] = -prices[0];
            for (int j = 1; j < n; j++) {
                buy[i][j] = Math.max(buy[i][j - 1], sell[i - 1][j - 1] - prices[j]);
                sell[i][j] = Math.max(sell[i][j - 1], buy[i][j - 1] + prices[j]);
            }
        }
        return sell[k][n - 1];
    }
}