package com.dsa.stage18.advanced;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SweepLine {
    public static int maxOverlappingIntervals(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;
        int[][] events = new int[intervals.length * 2][2];
        for (int i = 0; i < intervals.length; i++) {
            events[2 * i] = new int[]{intervals[i][0], 1};
            events[2 * i + 1] = new int[]{intervals[i][1], -1};
        }
        Arrays.sort(events, (a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);
        int max = 0, curr = 0;
        for (int[] e : events) {
            curr += e[1];
            if (curr > max) max = curr;
        }
        return max;
    }
    public static int totalCoveredLength(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        int total = 0;
        int currStart = intervals[0][0];
        int currEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] > currEnd) {
                total += currEnd - currStart;
                currStart = intervals[i][0];
                currEnd = intervals[i][1];
            } else {
                currEnd = Math.max(currEnd, intervals[i][1]);
            }
        }
        total += currEnd - currStart;
        return total;
    }
}