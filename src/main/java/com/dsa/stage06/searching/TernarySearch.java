package com.dsa.stage06.searching;

import java.util.function.IntUnaryOperator;

public final class TernarySearch {

    private TernarySearch() {
    }

    public static int peakIndex(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        if (array.length == 0) {
            throw new IllegalArgumentException("array must not be empty");
        }
        int low = 0;
        int high = array.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (array[mid] < array[mid + 1]) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    public static int ternaryMax(IntUnaryOperator function, int left, int right) {
        if (function == null) {
            throw new IllegalArgumentException("function must not be null");
        }
        if (left > right) {
            throw new IllegalArgumentException("left must not exceed right");
        }
        int low = left;
        int high = right;
        while ((long) high - low > 2) {
            int third = (int) (((long) high - low) / 3);
            int firstPoint = low + third;
            int secondPoint = high - third;
            int firstValue = function.applyAsInt(firstPoint);
            int secondValue = function.applyAsInt(secondPoint);
            if (firstValue < secondValue) {
                low = firstPoint + 1;
            } else {
                high = secondPoint - 1;
            }
        }
        int best = function.applyAsInt(low);
        int span = high - low;
        for (int offset = 1; offset <= span; offset++) {
            int value = function.applyAsInt(low + offset);
            if (value > best) {
                best = value;
            }
        }
        return best;
    }
}
