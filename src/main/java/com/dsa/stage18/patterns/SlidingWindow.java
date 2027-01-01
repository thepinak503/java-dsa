package com.dsa.stage18.patterns;

import java.util.HashMap;
import java.util.Map;

public class SlidingWindow {
    public static int maxSumFixedWindow(int[] arr, int k) {
        if (arr == null || k <= 0 || k > arr.length) return 0;
        int sum = 0;
        for (int i = 0; i < k; i++) sum += arr[i];
        int max = sum;
        for (int i = k; i < arr.length; i++) {
            sum += arr[i] - arr[i - k];
            if (sum > max) max = sum;
        }
        return max;
    }
    public static int minSubarrayLengthWithSumAtLeast(int[] arr, int target) {
        int left = 0, sum = 0, minLen = Integer.MAX_VALUE;
        for (int right = 0; right < arr.length; right++) {
            sum += arr[right];
            while (sum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= arr[left++];
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
    public static int longestSubstringWithoutRepeating(String s) {
        int left = 0, maxLen = 0;
        int[] lastSeen = new int[256];
        java.util.Arrays.fill(lastSeen, -1);
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (lastSeen[c] >= left) left = lastSeen[c] + 1;
            lastSeen[c] = right;
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
    public static int[] findAnagramStarts(String s, String p) {
        if (p.length() > s.length()) return new int[0];
        int[] need = new int[26];
        for (char c : p.toCharArray()) need[c - 'a']++;
        int[] window = new int[26];
        java.util.List<Integer> res = new java.util.ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            window[s.charAt(i) - 'a']++;
            if (i >= p.length()) window[s.charAt(i - p.length()) - 'a']--;
            if (java.util.Arrays.equals(window, need)) res.add(i - p.length() + 1);
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }
}