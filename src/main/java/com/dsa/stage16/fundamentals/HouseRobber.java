package com.dsa.stage16.fundamentals;

public class HouseRobber {
    public static int rob(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int n = nums.length;
        if (n == 1) return nums[0];
        int a = nums[0], b = Math.max(nums[0], nums[1]);
        for (int i = 2; i < n; i++) {
            int c = Math.max(b, a + nums[i]);
            a = b; b = c;
        }
        return b;
    }
    public static int robCircular(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        if (nums.length == 1) return nums[0];
        return Math.max(robRange(nums, 0, nums.length - 2), robRange(nums, 1, nums.length - 1));
    }
    private static int robRange(int[] nums, int start, int end) {
        int a = 0, b = 0;
        for (int i = start; i <= end; i++) {
            int c = Math.max(b, a + nums[i]);
            a = b; b = c;
        }
        return b;
    }
}