package com.dsa.stage16.subsequences;
import java.util.Arrays;

public class DistinctSubsequences {
    public static int countDistinct(String s) {
        if (s == null) return 0;
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        int[] last = new int[256];
        Arrays.fill(last, -1);
        for (int i = 1; i <= n; i++) {
            dp[i] = 2 * dp[i - 1];
            char ch = s.charAt(i - 1);
            if (last[ch] != -1) dp[i] -= dp[last[ch]];
            last[ch] = i - 1;
        }
        return dp[n];
    }
    public static int countDistinctMod(String s, int mod) {
        if (s == null) return 0;
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        int[] last = new int[256];
        Arrays.fill(last, -1);
        for (int i = 1; i <= n; i++) {
            dp[i] = (2 * dp[i - 1]) % mod;
            char ch = s.charAt(i - 1);
            if (last[ch] != -1) dp[i] = (dp[i] - dp[last[ch]] + mod) % mod;
            last[ch] = i - 1;
        }
        return dp[n];
    }
}