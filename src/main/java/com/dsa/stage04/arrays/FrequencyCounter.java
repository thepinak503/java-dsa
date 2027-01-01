package com.dsa.stage04.arrays;

import java.util.LinkedHashMap;
import java.util.Map;

public class FrequencyCounter {

    public Map<Integer, Integer> frequencyMap(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        Map<Integer, Integer> frequencies = new LinkedHashMap<>();
        for (int value : arr) {
            Integer current = frequencies.get(value);
            if (current == null) {
                frequencies.put(value, 1);
            } else {
                frequencies.put(value, current + 1);
            }
        }
        return frequencies;
    }

    public int maxFrequency(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        int highest = 0;
        for (int count : frequencyMap(arr).values()) {
            if (count > highest) {
                highest = count;
            }
        }
        return highest;
    }
}
