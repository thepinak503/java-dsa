package com.dsa.stage04.arrays;

import java.util.HashSet;
import java.util.Set;

public class PrefixSums {

    public long[] build(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        long[] prefix = new long[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }
        return prefix;
    }

    public long rangeSum(long[] prefix, int left, int right) {
        if (prefix == null) {
            throw new IllegalArgumentException("Prefix array must not be null");
        }
        if (prefix.length == 0 || left < 0 || right < left || right >= prefix.length - 1) {
            throw new IllegalArgumentException("Invalid range");
        }
        return prefix[right + 1] - prefix[left];
    }

    public boolean hasZeroSumSubarray(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        Set<Long> seenSums = new HashSet<>();
        seenSums.add(0L);
        long running = 0L;
        for (int value : arr) {
            running += value;
            if (!seenSums.add(running)) {
                return true;
            }
        }
        return false;
    }
}
