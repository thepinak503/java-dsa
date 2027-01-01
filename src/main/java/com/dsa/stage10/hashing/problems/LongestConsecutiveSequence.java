package com.dsa.stage10.hashing.problems;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {

    public int longestConsecutive(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        Set<Integer> values = new HashSet<>();
        for (int value : numbers) {
            values.add(value);
        }
        int longest = 0;
        for (int value : values) {
            if (values.contains(value - 1) && value != Integer.MIN_VALUE) {
                continue;
            }
            int length = 1;
            long current = value;
            while (current < Integer.MAX_VALUE && values.contains((int) (current + 1))) {
                current++;
                length++;
            }
            if (length > longest) {
                longest = length;
            }
        }
        return longest;
    }

    public int longestConsecutiveSort(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (numbers.length == 0) {
            return 0;
        }
        int[] sorted = Arrays.copyOf(numbers, numbers.length);
        Arrays.sort(sorted);
        int longest = 1;
        int currentRun = 1;
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i] == sorted[i - 1]) {
                continue;
            }
            if (sorted[i] == sorted[i - 1] + 1) {
                currentRun++;
            } else {
                currentRun = 1;
            }
            if (currentRun > longest) {
                longest = currentRun;
            }
        }
        return longest;
    }
}
