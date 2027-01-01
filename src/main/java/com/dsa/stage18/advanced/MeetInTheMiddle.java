package com.dsa.stage18.advanced;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MeetInTheMiddle {
    public static int countSubsetsWithSum(int[] arr, int target) {
        if (arr == null) return 0;
        int n = arr.length;
        int mid = n / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, n);
        List<Integer> leftSums = getAllSubsetSums(left);
        List<Integer> rightSums = getAllSubsetSums(right);
        Collections.sort(rightSums);
        int count = 0;
        for (int ls : leftSums) {
            int need = target - ls;
            int lo = 0, hi = rightSums.size();
            while (lo < hi) {
                int midIdx = (lo + hi) / 2;
                if (rightSums.get(midIdx) < need) lo = midIdx + 1;
                else hi = midIdx;
            }
            int start = lo;
            lo = 0; hi = rightSums.size();
            while (lo < hi) {
                int midIdx = (lo + hi) / 2;
                if (rightSums.get(midIdx) <= need) lo = midIdx + 1;
                else hi = midIdx;
            }
            count += lo - start;
        }
        return count;
    }
    private static List<Integer> getAllSubsetSums(int[] arr) {
        int n = arr.length;
        List<Integer> sums = new ArrayList<>();
        for (int mask = 0; mask < (1 << n); mask++) {
            int sum = 0;
            for (int i = 0; i < n; i++) if ((mask & (1 << i)) != 0) sum += arr[i];
            sums.add(sum);
        }
        return sums;
    }
    public static int closestSubsetSum(int[] arr, int target) {
        int n = arr.length;
        int mid = n / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, n);
        List<Integer> leftSums = getAllSubsetSums(left);
        List<Integer> rightSums = getAllSubsetSums(right);
        Collections.sort(rightSums);
        int best = Integer.MAX_VALUE;
        for (int ls : leftSums) {
            int need = target - ls;
            int idx = Collections.binarySearch(rightSums, need);
            if (idx < 0) idx = -idx - 1;
            if (idx < rightSums.size()) best = Math.min(best, Math.abs(target - (ls + rightSums.get(idx))));
            if (idx > 0) best = Math.min(best, Math.abs(target - (ls + rightSums.get(idx - 1))));
        }
        return best;
    }
}