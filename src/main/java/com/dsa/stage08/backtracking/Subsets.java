package com.dsa.stage08.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Subsets {
    public static List<List<Integer>> powerSet(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }
    private static void backtrack(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current));
        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);
            backtrack(nums, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }
    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        backtrackDup(nums, 0, new ArrayList<>(), result);
        return result;
    }
    private static void backtrackDup(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
        result.add(new ArrayList<>(current));
        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) continue;
            current.add(nums[i]);
            backtrackDup(nums, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }
    public static List<String> subsequences(String s) {
        List<String> result = new ArrayList<>();
        backtrackStr(s, 0, "", result);
        return result;
    }
    private static void backtrackStr(String s, int i, String current, List<String> result) {
        if (i == s.length()) {
            result.add(current);
            return;
        }
        backtrackStr(s, i + 1, current, result);
        backtrackStr(s, i + 1, current + s.charAt(i), result);
    }
}