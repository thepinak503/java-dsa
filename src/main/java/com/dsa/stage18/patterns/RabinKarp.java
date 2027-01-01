package com.dsa.stage18.patterns;

import java.util.ArrayList;
import java.util.List;

public class RabinKarp {
    private static final long MOD = 1_000_000_007L;
    private static final long BASE = 257;
    public static int firstIndexOf(String text, String pattern) {
        List<Integer> res = findAll(text, pattern);
        return res.isEmpty() ? -1 : res.get(0);
    }
    public static List<Integer> findAll(String text, String pattern) {
        List<Integer> res = new ArrayList<>();
        if (pattern.length() > text.length()) return res;
        long patternHash = 0, textHash = 0;
        long power = 1;
        int m = pattern.length();
        for (int i = 0; i < m; i++) {
            patternHash = (patternHash * BASE + pattern.charAt(i)) % MOD;
            textHash = (textHash * BASE + text.charAt(i)) % MOD;
            power = (power * BASE) % MOD;
        }
        if (patternHash == textHash && text.substring(0, m).equals(pattern)) {
            res.add(0);
        }
        for (int i = m; i < text.length(); i++) {
            textHash = (textHash - text.charAt(i - m) * power % MOD + MOD) % MOD;
            textHash = (textHash * BASE + text.charAt(i)) % MOD;
            if (textHash == patternHash) {
                int start = i - m + 1;
                if (text.substring(start, start + m).equals(pattern)) res.add(start);
            }
        }
        return res;
    }
}