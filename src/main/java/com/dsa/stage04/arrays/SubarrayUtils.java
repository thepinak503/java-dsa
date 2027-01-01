package com.dsa.stage04.arrays;

import java.util.ArrayList;
import java.util.List;

public class SubarrayUtils {

    public long countSubarrays(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Length must not be negative: " + n);
        }
        return (long) n * (n + 1) / 2;
    }

    public List<int[]> generateAllSubarrays(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        List<int[]> subarrays = new ArrayList<>();
        for (int start = 0; start < arr.length; start++) {
            for (int end = start; end < arr.length; end++) {
                int[] subarray = new int[end - start + 1];
                for (int i = start; i <= end; i++) {
                    subarray[i - start] = arr[i];
                }
                subarrays.add(subarray);
            }
        }
        return subarrays;
    }

    public long sumBrute(int[] arr, int left, int right) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (left < 0 || right >= arr.length || left > right) {
            throw new IllegalArgumentException("Invalid subarray range");
        }
        long total = 0L;
        for (int i = left; i <= right; i++) {
            total += arr[i];
        }
        return total;
    }
}
