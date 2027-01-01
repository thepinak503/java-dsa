package com.dsa.stage08.backtracking;

import java.util.ArrayList;
import java.util.List;

public class BacktrackingBasics {
    public static List<String> generateBinaryStrings(int n) {
        List<String> result = new ArrayList<>();
        backtrack("", n, result);
        return result;
    }
    private static void backtrack(String current, int n, List<String> result) {
        if (current.length() == n) {
            result.add(current);
            return;
        }
        backtrack(current + "0", n, result);
        backtrack(current + "1", n, result);
    }
}