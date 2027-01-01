package com.dsa.stage10.hashing.problems;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class SubarraySumProblems {

    public int subarraySumEqualsK(int[] numbers, int target) {
        return Math.toIntExact(countSubarraysWithSumK(numbers, target));
    }

    public long countSubarraysWithSumK(int[] numbers, int target) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        Map<Long, Long> prefixCounts = new HashMap<>();
        prefixCounts.put(0L, 1L);
        long runningSum = 0L;
        long total = 0L;
        for (int value : numbers) {
            runningSum += value;
            long needed = runningSum - target;
            total += prefixCounts.getOrDefault(needed, 0L);
            prefixCounts.put(runningSum, prefixCounts.getOrDefault(runningSum, 0L) + 1L);
        }
        return total;
    }

    public boolean hasZeroSumSubarray(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        Set<Long> seenPrefixSums = new HashSet<>();
        seenPrefixSums.add(0L);
        long runningSum = 0L;
        for (int value : numbers) {
            runningSum += value;
            if (!seenPrefixSums.add(runningSum)) {
                return true;
            }
        }
        return false;
    }

    public int subarraySumEqualsKBrute(int[] numbers, int target) {
        return Math.toIntExact(countSubarraysWithSumKBrute(numbers, target));
    }

    public long countSubarraysWithSumKBrute(int[] numbers, int target) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        long total = 0L;
        for (int start = 0; start < numbers.length; start++) {
            long sum = 0L;
            for (int end = start; end < numbers.length; end++) {
                sum += numbers[end];
                if (sum == target) {
                    total++;
                }
            }
        }
        return total;
    }

    public boolean hasZeroSumSubarrayBrute(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        for (int start = 0; start < numbers.length; start++) {
            long sum = 0L;
            for (int end = start; end < numbers.length; end++) {
                sum += numbers[end];
                if (sum == 0L) {
                    return true;
                }
            }
        }
        return false;
    }
}
