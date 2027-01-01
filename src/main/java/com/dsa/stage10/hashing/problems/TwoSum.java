package com.dsa.stage10.hashing.problems;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public int[] twoSum(int[] numbers, int target) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        Map<Integer, Integer> indexByValue = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            int complement = target - numbers[i];
            Integer partner = indexByValue.get(complement);
            if (partner != null) {
                return new int[]{partner, i};
            }
            indexByValue.putIfAbsent(numbers[i], i);
        }
        return new int[0];
    }

    public int[] twoSumBrute(int[] numbers, int target) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[0];
    }
}
