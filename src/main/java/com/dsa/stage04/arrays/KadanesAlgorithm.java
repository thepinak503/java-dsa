package com.dsa.stage04.arrays;

public class KadanesAlgorithm {

    public long maxSubarraySumBrute(int[] arr) {
        validateNotEmpty(arr);
        long best = Long.MIN_VALUE;
        for (int start = 0; start < arr.length; start++) {
            long sum = 0L;
            for (int end = start; end < arr.length; end++) {
                sum += arr[end];
                if (sum > best) {
                    best = sum;
                }
            }
        }
        return best;
    }

    public long maxSubarraySum(int[] arr) {
        validateNotEmpty(arr);
        long current = arr[0];
        long best = arr[0];
        for (int i = 1; i < arr.length; i++) {
            current = Math.max(arr[i], current + arr[i]);
            best = Math.max(best, current);
        }
        return best;
    }

    public long[] maxSubarrayWithIndices(int[] arr) {
        validateNotEmpty(arr);
        long current = arr[0];
        long best = arr[0];
        int currentStart = 0;
        int bestStart = 0;
        int bestEnd = 0;
        for (int i = 1; i < arr.length; i++) {
            if (current + arr[i] < arr[i]) {
                current = arr[i];
                currentStart = i;
            } else {
                current += arr[i];
            }
            if (current > best) {
                best = current;
                bestStart = currentStart;
                bestEnd = i;
            }
        }
        return new long[]{bestStart, bestEnd, best};
    }

    private void validateNotEmpty(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (arr.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
    }
}
