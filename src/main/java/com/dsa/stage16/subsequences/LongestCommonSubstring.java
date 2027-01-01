package com.dsa.stage16.subsequences;

public class LongestCommonSubstring {
    public static int length(String s1, String s2) {
        if (s1 == null || s2 == null) return 0;
        int m = s1.length(), n = s2.length();
        int[] dp = new int[n + 1];
        int maxLen = 0;
        for (int i = 1; i <= m; i++) {
            for (int j = n; j >= 1; j--) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[j] = dp[j - 1] + 1;
                    maxLen = Math.max(maxLen, dp[j]);
                } else {
                    dp[j] = 0;
                }
            }
        }
        return maxLen;
    }
    public static String longestCommonSubstring(String s1, String s2) {
        if (s1 == null || s2 == null) return "";
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        int maxLen = 0, endIdx = 0;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    if (dp[i][j] > maxLen) {
                        maxLen = dp[i][j];
                        endIdx = i;
                    }
                }
            }
        }
        return s1.substring(endIdx - maxLen, endIdx);
    }
}