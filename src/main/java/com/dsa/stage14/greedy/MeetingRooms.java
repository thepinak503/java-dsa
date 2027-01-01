package com.dsa.stage14.greedy;

import java.util.Arrays;

public class MeetingRooms {

    public boolean canAttendAll(int[][] intervals) {
        validateIntervals(intervals);
        int n = intervals.length;
        if (n <= 1) {
            return true;
        }
        int[][] sorted = copySortedByStart(intervals);
        for (int i = 1; i < n; i++) {
            if (sorted[i][0] < sorted[i - 1][1]) {
                return false;
            }
        }
        return true;
    }

    public int minMeetingRooms(int[][] intervals) {
        validateIntervals(intervals);
        int n = intervals.length;
        if (n == 0) {
            return 0;
        }
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        int rooms = 0;
        int maxRooms = 0;
        int startIndex = 0;
        int endIndex = 0;
        while (startIndex < n) {
            boolean endFirst = endIndex < n && ends[endIndex] <= starts[startIndex];
            if (endFirst) {
                rooms--;
                endIndex++;
            } else {
                rooms++;
                maxRooms = Math.max(maxRooms, rooms);
                startIndex++;
            }
        }
        return maxRooms;
    }

    private int[][] copySortedByStart(int[][] intervals) {
        int[][] copy = new int[intervals.length][2];
        for (int i = 0; i < intervals.length; i++) {
            copy[i][0] = intervals[i][0];
            copy[i][1] = intervals[i][1];
        }
        Arrays.sort(copy, (a, b) -> {
            int cmp = Integer.compare(a[0], b[0]);
            return cmp != 0 ? cmp : Integer.compare(a[1], b[1]);
        });
        return copy;
    }

    private void validateIntervals(int[][] intervals) {
        if (intervals == null) {
            throw new IllegalArgumentException("Intervals must not be null");
        }
        for (int i = 0; i < intervals.length; i++) {
            int[] interval = intervals[i];
            if (interval == null || interval.length != 2) {
                throw new IllegalArgumentException("Each interval must be a two element array");
            }
            if (interval[0] >= interval[1]) {
                throw new IllegalArgumentException("Meeting start must be before its end");
            }
        }
    }
}
