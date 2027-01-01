package com.dsa.stage17;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CoordinateCompression {
    public static int[] compress(int[] arr) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        int[] unique = Arrays.stream(sorted).distinct().toArray();
        int[] res = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            res[i] = Arrays.binarySearch(unique, arr[i]);
        }
        return res;
    }
    public static int[] compressWithMap(int[] arr) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        int[] unique = Arrays.stream(sorted).distinct().toArray();
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < unique.length; i++) map.put(unique[i], i);
        int[] res = new int[arr.length];
        for (int i = 0; i < arr.length; i++) res[i] = map.get(arr[i]);
        return res;
    }
    public static int[] decompress(int[] compressed, int[] unique) {
        int[] res = new int[compressed.length];
        for (int i = 0; i < compressed.length; i++) res[i] = unique[compressed[i]];
        return res;
    }
}