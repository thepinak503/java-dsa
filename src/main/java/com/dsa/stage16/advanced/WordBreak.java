package com.dsa.stage16.advanced;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WordBreak {
    public static boolean wordBreak(String s, List<String> wordDict) {
        if (s == null || wordDict == null) return false;
        Set<String> dict = new HashSet<>(wordDict);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }
    public static int wordBreakCount(String s, List<String> wordDict) {
        if (s == null || wordDict == null) return 0;
        Set<String> dict = new HashSet<>(wordDict);
        int[] dp = new int[s.length() + 1];
        dp[0] = 1;
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] > 0 && dict.contains(s.substring(j, i))) {
                    dp[i] += dp[j];
                }
            }
        }
        return dp[s.length()];
    }
}