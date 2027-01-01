package com.dsa.stage04.arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DuplicateDetection {

    public boolean containsDuplicate(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        Set<Integer> seen = new HashSet<>();
        for (int value : arr) {
            if (!seen.add(value)) {
                return true;
            }
        }
        return false;
    }

    public int firstDuplicate(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        Set<Integer> seen = new HashSet<>();
        for (int value : arr) {
            if (!seen.add(value)) {
                return value;
            }
        }
        return -1;
    }

    public List<Integer> findAllDuplicates(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();
        for (int value : arr) {
            if (!seen.add(value)) {
                duplicates.add(value);
            }
        }
        List<Integer> result = new ArrayList<>(duplicates);
        Collections.sort(result);
        return result;
    }
}
