package com.dsa.stage18.patterns;

import java.util.HashMap;
import java.util.Map;

public class PrefixSumPatterns {
    public static int[] rangeSumQueries(int[] arr, int[][] queries) {
        int[] prefix = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) prefix[i + 1] = prefix[i] + arr[i];
        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int L = queries[i][0], R = queries[i][1];
            res[i] = prefix[R + 1] - prefix[L];
        }
        return res;
    }
    public static int subarraySumEqualsK(int[] arr, int k) {
        int count = 0, sum = 0;
        java.util.Map<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);
        for (int num : arr) {
            sum += num;
            count += freq.getOrDefault(sum - k, 0);
            freq.merge(sum, 1, Integer::sum);
        }
        return count;
    }
    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) prefix[i] = prefix[i - 1] * nums[i];
        suffix[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) suffix[i] = suffix[i + 1] * nums[i];
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            int left = i > 0 ? prefix[i - 1] : 1;
            int right = i < n - 1 ? suffix[i + 1] : 1;
            res[i] = left * right;
        }
        return res;
    }
    public static int pivotIndex(int[] nums) {
        int total = 0;
        for (int num : nums) total += num;
        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (leftSum == total - leftSum - nums[i]) return i;
            leftSum += nums[i];
        }
        return -1;
    }
}