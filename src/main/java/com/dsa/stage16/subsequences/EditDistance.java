package com.dsa.stage16.subsequences;

public class EditDistance {
    public static int minDistance(String s1, String s2) {
        if (s1 == null) s1 = "";
        if (s2 == null) s2 = "";
        int m = s1.length(), n = s2.length();
        int[] dp = new int[n + 1];
        for (int j = 0; j <= n; j++) dp[j] = j;
        for (int i = 1; i <= m; i++) {
            int prev = dp[0];
            dp[0] = i;
            for (int j = 1; j <= n; j++) {
                int temp = dp[j];
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[j] = prev;
                } else {
                    dp[j] = 1 + Math.min(Math.min(dp[j - 1], dp[j]), prev);
                }
                prev = temp;
            }
        }
        return dp[n];
    }
    public static int minDistanceBrute(String s1, String s2) {
        return minDistanceBruteHelper(s1, s2, s1.length(), s2.length());
    }
    private static int minDistanceBruteHelper(String s1, String s2, int m, int n) {
        if (m == 0) return n;
        if (n == 0) return m;
        if (s1.charAt(m - 1) == s2.charAt(n - 1)) {
            return minDistanceBruteHelper(s1, s2, m - 1, n - 1);
        }
        return 1 + Math.min(
            minDistanceBruteHelper(s1, s2, m, n - 1),      // Insert
            Math.min(
                minDistanceBruteHelper(s1, s2, m - 1, n),      // Delete
                minDistanceBruteHelper(s1, s2, m - 1, n - 1)   // Replace
            )
        );
    }
}