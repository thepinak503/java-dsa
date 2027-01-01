package com.dsa.stage16.subsequences;

import java.util.Arrays;

public class PalindromicPartitioning {
    public static int minCuts(String s) {
        if (s == null || s.length() <= 1) return 0;
        int n = s.length();
        boolean[][] isPal = new boolean[n][n];
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                isPal[i][j] = s.charAt(i) == s.charAt(j) && (j - i < 2 || isPal[i + 1][j - 1]);
            }
        }
        int[] cuts = new int[n];
        Arrays.fill(cuts, n);
        for (int i = 0; i < n; i++) {
            if (isPal[0][i]) { cuts[i] = 0; continue; }
            for (int j = 1; j <= i; j++) {
                if (isPal[j][i]) cuts[i] = Math.min(cuts[i], 1 + cuts[j - 1]);
            }
        }
        return cuts[n - 1];
    }
    public static int minCutsBrute(String s) {
        return minCutsBruteHelper(s, 0);
    }
    private static int minCutsBruteHelper(String s, int start) {
        if (start >= s.length()) return 0;
        int min = Integer.MAX_VALUE;
        for (int end = start; end < s.length(); end++) {
            if (isPalindrome(s, start, end)) {
                int next = minCutsBruteHelper(s, end + 1);
                if (next != Integer.MAX_VALUE) min = Math.min(min, 1 + next);
            }
        }
        return min;
    }
    private static boolean isPalindrome(String s, int l, int r) {
        while (l < r) if (s.charAt(l++) != s.charAt(r--)) return false;
        return true;
    }
}