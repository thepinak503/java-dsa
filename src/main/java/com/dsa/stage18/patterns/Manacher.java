package com.dsa.stage18.patterns;

public class Manacher {
    public static String longestPalindromicSubstring(String s) {
        if (s == null || s.length() < 2) return s;
        String t = "^#" + String.join("#", s.split("")) + "#$";
        int n = t.length();
        int[] p = new int[n];
        int C = 0, R = 0;
        for (int i = 1; i < n - 1; i++) {
            int mirr = 2 * C - i;
            if (i < R) p[i] = Math.min(R - i, p[mirr]);
            while (t.charAt(i + p[i] + 1) == t.charAt(i - p[i] - 1)) p[i]++;
            if (i + p[i] > R) { C = i; R = i + p[i]; }
        }
        int maxLen = 0, center = 0;
        for (int i = 1; i < n - 1; i++) {
            if (p[i] > maxLen) { maxLen = p[i]; center = i; }
        }
        return s.substring((center - maxLen) / 2, (center + maxLen) / 2);
    }
    public static int countPalindromicSubstrings(String s) {
        String t = "^#" + String.join("#", s.split("")) + "#$";
        int n = t.length();
        int[] p = new int[n];
        int C = 0, R = 0, count = 0;
        for (int i = 1; i < n - 1; i++) {
            int mirr = 2 * C - i;
            if (i < R) p[i] = Math.min(R - i, p[mirr]);
            while (t.charAt(i + p[i] + 1) == t.charAt(i - p[i] - 1)) p[i]++;
            if (i + p[i] > R) { C = i; R = i + p[i]; }
            count += (p[i] + 1) / 2;
        }
        return count;
    }
}