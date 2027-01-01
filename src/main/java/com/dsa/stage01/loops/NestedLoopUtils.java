package com.dsa.stage01.loops;

public class NestedLoopUtils {
    public static String multiplicationGrid(int size) {
        if (size < 1) {
            throw new IllegalArgumentException("size must be positive");
        }
        StringBuilder builder = new StringBuilder();
        for (int row = 1; row <= size; row++) {
            if (row > 1) {
                builder.append("\n");
            }
            for (int column = 1; column <= size; column++) {
                if (column > 1) {
                    builder.append(" ");
                }
                builder.append(row * column);
            }
        }
        return builder.toString();
    }

    public static int countPairs(int[] values, int target) {
        if (values == null) {
            throw new IllegalArgumentException("values must not be null");
        }
        int count = 0;
        for (int first = 0; first < values.length; first++) {
            for (int second = first + 1; second < values.length; second++) {
                if ((long) values[first] + values[second] == target) {
                    count++;
                }
            }
        }
        return count;
    }
}
