package com.dsa.stage14.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {

    public int[][] merge(int[][] intervals) {
        validate(intervals);
        if (intervals.length == 0) {
            return new int[0][];
        }
        int[][] sorted = new int[intervals.length][2];
        for (int i = 0; i < intervals.length; i++) {
            sorted[i][0] = intervals[i][0];
            sorted[i][1] = intervals[i][1];
        }
        Arrays.sort(sorted, (a, b) -> {
            int cmp = Integer.compare(a[0], b[0]);
            return cmp != 0 ? cmp : Integer.compare(a[1], b[1]);
        });
        List<int[]> merged = new ArrayList<>();
        int currentStart = sorted[0][0];
        int currentEnd = sorted[0][1];
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= currentEnd) {
                currentEnd = Math.max(currentEnd, sorted[i][1]);
            } else {
                merged.add(new int[]{currentStart, currentEnd});
                currentStart = sorted[i][0];
                currentEnd = sorted[i][1];
            }
        }
        merged.add(new int[]{currentStart, currentEnd});
        return merged.toArray(new int[0][]);
    }

    private void validate(int[][] intervals) {
        if (intervals == null) {
            throw new IllegalArgumentException("Intervals must not be null");
        }
        for (int i = 0; i < intervals.length; i++) {
            int[] interval = intervals[i];
            if (interval == null || interval.length != 2) {
                throw new IllegalArgumentException("Each interval must be a two element array");
            }
            if (interval[0] > interval[1]) {
                throw new IllegalArgumentException("Interval start must not be after its end");
            }
        }
    }
}
