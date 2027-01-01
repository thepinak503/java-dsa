package com.dsa.stage07.recursion;

import java.util.ArrayList;
import java.util.List;

public class CallStackTracer {
    public static List<String> factorialTrace(int n) {
        List<String> trace = new ArrayList<>();
        factorialWithTrace(n, trace);
        return trace;
    }
    private static int factorialWithTrace(int n, List<String> trace) {
        trace.add("fact(" + n + ")");
        if (n <= 1) return 1;
        int result = n * factorialWithTrace(n - 1, trace);
        return result;
    }
}