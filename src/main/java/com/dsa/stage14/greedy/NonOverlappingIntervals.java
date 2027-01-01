package com.dsa.stage14.greedy;

import java.util.Arrays;

public class NonOverlappingIntervals {

    public int eraseOverlapIntervals(int[][] intervals) {
        validate(intervals);
        int n = intervals.length;
        if (n <= 1) {
            return 0;
        }
        int[][] sorted = new int[n][2];
        for (int i = 0; i < n; i++) {
            sorted[i][0] = intervals[i][0];
            sorted[i][1] = intervals[i][1];
        }
        Arrays.sort(sorted, (a, b) -> {
            int cmp = Integer.compare(a[1], b[1]);
            return cmp != 0 ? cmp : Integer.compare(a[0], b[0]);
        });
        int kept = 1;
        long lastEnd = sorted[0][1];
        for (int i = 1; i < n; i++) {
            if (sorted[i][0] >= lastEnd) {
                kept++;
                lastEnd = sorted[i][1];
            }
        }
        return n - kept;
    }

    public int eraseOverlapIntervalsBrute(int[][] intervals) {
        validate(intervals);
        int n = intervals.length;
        if (n > 20) {
            throw new IllegalArgumentException("Brute force supports at most 20 intervals");
        }
        int bestKept = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            int count = Integer.bitCount(mask);
            if (count <= bestKept) {
                continue;
            }
            if (isNonOverlapping(intervals, mask, n)) {
                bestKept = count;
            }
        }
        return n - bestKept;
    }

    private boolean isNonOverlapping(int[][] intervals, int mask, int n) {
        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) == 0) {
                continue;
            }
            for (int j = i + 1; j < n; j++) {
                if ((mask & (1 << j)) == 0) {
                    continue;
                }
                boolean iBeforeJ = intervals[i][1] <= intervals[j][0];
                boolean jBeforeI = intervals[j][1] <= intervals[i][0];
                if (!iBeforeJ && !jBeforeI) {
                    return false;
                }
            }
        }
        return true;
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
