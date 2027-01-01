package com.dsa.stage18.patterns;

import java.util.ArrayList;
import java.util.List;

public class BoyerMooreHorspool {
    private static int[] buildShiftTable(String pattern) {
        int[] shift = new int[256];
        for (int i = 0; i < 256; i++) shift[i] = pattern.length();
        for (int i = 0; i < pattern.length() - 1; i++) {
            shift[pattern.charAt(i)] = pattern.length() - 1 - i;
        }
        return shift;
    }
    public static int search(String text, String pattern) {
        if (pattern.isEmpty()) return 0;
        if (text.length() < pattern.length()) return -1;
        int[] shift = buildShiftTable(pattern);
        int m = pattern.length(), n = text.length();
        int i = m - 1;
        while (i < n) {
            int j = m - 1;
            int k = i;
            while (j >= 0 && text.charAt(k) == pattern.charAt(j)) { k--; j--; }
            if (j < 0) return i - m + 1;
            i += shift[text.charAt(i)];
        }
        return -1;
    }
    public static List<Integer> findAll(String text, String pattern) {
        List<Integer> res = new ArrayList<>();
        if (pattern.isEmpty()) return res;
        int[] shift = buildShiftTable(pattern);
        int m = pattern.length(), n = text.length();
        int i = m - 1;
        while (i < n) {
            int j = m - 1;
            int k = i;
            while (j >= 0 && text.charAt(k) == pattern.charAt(j)) { k--; j--; }
            if (j < 0) { res.add(i - m + 1); i++; }
            else i += shift[text.charAt(i)];
        }
        return res;
    }
}