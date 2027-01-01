package com.dsa.stage17;

import java.util.Arrays;

public class MoAlgorithm {
    public static int[] rangeSum(int[] arr, int[][] queries) {
        if (arr == null || queries == null) return new int[0];
        int n = arr.length, q = queries.length;
        int[] ans = new int[q];
        int blockSize = (int) Math.sqrt(n);
        Integer[] order = new Integer[q];
        for (int i = 0; i < q; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> {
            int blockA = queries[a][0] / blockSize;
            int blockB = queries[b][0] / blockSize;
            if (blockA != blockB) return blockA - blockB;
            return (blockA & 1) == 0 ? queries[a][1] - queries[b][1] : queries[b][1] - queries[a][1];
        });
        int currL = 0, currR = -1, currSum = 0;
        for (int idx : order) {
            int L = queries[idx][0], R = queries[idx][1];
            while (currL > L) currSum += arr[--currL];
            while (currR < R) currSum += arr[++currR];
            while (currL < L) currSum -= arr[currL++];
            while (currR > R) currSum -= arr[currR--];
            ans[idx] = currSum;
        }
        return ans;
    }
    public static int[] countDistinct(int[] arr, int[][] queries) {
        if (arr == null || queries == null) return new int[0];
        int n = arr.length, q = queries.length;
        int[] ans = new int[q];
        int blockSize = (int) Math.sqrt(n);
        Integer[] order = new Integer[q];
        for (int i = 0; i < q; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> {
            int blockA = queries[a][0] / blockSize;
            int blockB = queries[b][0] / blockSize;
            if (blockA != blockB) return blockA - blockB;
            return (blockA & 1) == 0 ? queries[a][1] - queries[b][1] : queries[b][1] - queries[a][1];
        });
        int maxVal = Arrays.stream(arr).max().orElse(0);
        int[] freq = new int[maxVal + 1];
        int distinct = 0, currL = 0, currR = -1;
        for (int idx : order) {
            int L = queries[idx][0], R = queries[idx][1];
            while (currL > L) { if (freq[arr[--currL]]++ == 0) distinct++; }
            while (currR < R) { if (freq[arr[++currR]]++ == 0) distinct++; }
            while (currL < L) { if (--freq[arr[currL++]] == 0) distinct--; }
            while (currR > R) { if (--freq[arr[currR--]] == 0) distinct--; }
            ans[idx] = distinct;
        }
        return ans;
    }
}