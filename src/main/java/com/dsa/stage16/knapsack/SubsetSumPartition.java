package com.dsa.stage16.knapsack;

public class SubsetSumPartition {
    public static boolean subsetSumExists(int[] nums, int target) {
        if (nums == null || target < 0) return false;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int t = target; t >= num; t--) {
                dp[t] = dp[t] || dp[t - num];
            }
        }
        return dp[target];
    }
    public static boolean canPartition(int[] nums) {
        if (nums == null) return false;
        int sum = 0;
        for (int num : nums) sum += num;
        if (sum % 2 != 0) return false;
        return subsetSumExists(nums, sum / 2);
    }
    public static int minimumDifference(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int sum = 0;
        for (int num : nums) sum += num;
        boolean[] dp = new boolean[sum / 2 + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int t = sum / 2; t >= num; t--) {
                dp[t] = dp[t] || dp[t - num];
            }
        }
        for (int t = sum / 2; t >= 0; t--) {
            if (dp[t]) return sum - 2 * t;
        }
        return sum;
    }
}