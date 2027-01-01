package com.dsa.stage18.patterns;

import java.util.ArrayList;
import java.util.List;

public class Kmp {
    public static int[] buildLps(String pattern) {
        int n = pattern.length();
        int[] lps = new int[n];
        int len = 0;
        for (int i = 1; i < n; ) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        return lps;
    }
    public static int firstIndexOf(String text, String pattern) {
        if (pattern.isEmpty()) return 0;
        int[] lps = buildLps(pattern);
        for (int i = 0, j = 0; i < text.length(); ) {
            if (text.charAt(i) == pattern.charAt(j)) { i++; j++; }
            if (j == pattern.length()) return i - j;
            if (i < text.length() && text.charAt(i) != pattern.charAt(j)) {
                if (j > 0) j = lps[j - 1];
                else i++;
            }
        }
        return -1;
    }
    public static List<Integer> findAll(String text, String pattern) {
        List<Integer> res = new ArrayList<>();
        if (pattern.isEmpty()) return res;
        int[] lps = buildLps(pattern);
        for (int i = 0, j = 0; i < text.length(); ) {
            if (text.charAt(i) == pattern.charAt(j)) { i++; j++; }
            if (j == pattern.length()) { res.add(i - j); j = lps[j - 1]; }
            else if (i < text.length() && text.charAt(i) != pattern.charAt(j)) {
                if (j > 0) j = lps[j - 1];
                else i++;
            }
        }
        return res;
    }
}