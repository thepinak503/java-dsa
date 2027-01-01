package com.dsa.stage18.patterns;

import java.util.ArrayList;
import java.util.List;

public class ZAlgorithm {
    public static int[] zArray(String s) {
        int n = s.length();
        int[] z = new int[n];
        int L = 0, R = 0;
        for (int i = 1; i < n; i++) {
            if (i <= R) z[i] = Math.min(R - i + 1, z[i - L]);
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) z[i]++;
            if (i + z[i] - 1 > R) { L = i; R = i + z[i] - 1; }
        }
        z[0] = n;
        return z;
    }
    public static int firstIndexOf(String text, String pattern) {
        if (pattern.isEmpty()) return 0;
        String s = pattern + "$" + text;
        int[] z = zArray(s);
        for (int i = pattern.length() + 1; i < s.length(); i++) {
            if (z[i] >= pattern.length()) return i - pattern.length() - 1;
        }
        return -1;
    }
    public static List<Integer> findAll(String text, String pattern) {
        List<Integer> res = new java.util.ArrayList<>();
        if (pattern.isEmpty()) return res;
        String s = pattern + "$" + text;
        int[] z = zArray(s);
        for (int i = pattern.length() + 1; i < s.length(); i++) {
            if (z[i] >= pattern.length()) res.add(i - pattern.length() - 1);
        }
        return res;
    }
}