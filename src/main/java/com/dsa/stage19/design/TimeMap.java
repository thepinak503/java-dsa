package com.dsa.stage19.design;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TimeMap {
    private final Map<String, List<Entry>> store = new HashMap<>();
    private static class Entry {
        int timestamp;
        String value;
        Entry(int t, String v) { timestamp = t; value = v; }
    }
    public void set(String key, String value, int timestamp) {
        store.computeIfAbsent(key, k -> new ArrayList<>()).add(new Entry(timestamp, value));
    }
    public String get(String key, int timestamp) {
        List<Entry> list = store.get(key);
        if (list == null) return "";
        int left = 0, right = list.size() - 1;
        String res = "";
        while (left <= right) {
            int mid = (left + right) / 2;
            if (list.get(mid).timestamp <= timestamp) {
                res = list.get(mid).value;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return res;
    }
}