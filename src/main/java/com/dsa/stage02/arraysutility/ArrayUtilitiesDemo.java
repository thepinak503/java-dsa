package com.dsa.stage02.arraysutility;

import java.util.Arrays;

public class ArrayUtilitiesDemo {
    public static int[] sortedCopy(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Values must not be null");
        }
        int[] copy = Arrays.copyOf(values, values.length);
        Arrays.sort(copy);
        return copy;
    }

    public static int binarySearch(int[] sortedValues, int key) {
        if (sortedValues == null) {
            throw new IllegalArgumentException("Values must not be null");
        }
        return Arrays.binarySearch(sortedValues, key);
    }

    public static int[] filled(int length, int value) {
        if (length < 0) {
            throw new IllegalArgumentException("Length must not be negative");
        }
        int[] result = new int[length];
        Arrays.fill(result, value);
        return result;
    }

    public static int[] resized(int[] values, int newLength) {
        if (values == null) {
            throw new IllegalArgumentException("Values must not be null");
        }
        if (newLength < 0) {
            throw new IllegalArgumentException("New length must not be negative");
        }
        return Arrays.copyOf(values, newLength);
    }

    public static boolean sameContent(int[] first, int[] second) {
        return Arrays.equals(first, second);
    }

    public static String deepString(int[][] matrix) {
        return Arrays.deepToString(matrix);
    }
}
