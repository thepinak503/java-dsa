package com.dsa.stage14.greedy;

import java.util.Arrays;

public class ActivitySelection {

    public int maxActivities(int[] start, int[] finish) {
        validateArrays(start, finish);
        int n = start.length;
        if (n == 0) {
            return 0;
        }
        Integer[] order = sortedByFinish(start, finish);
        int count = 0;
        long lastFinish = Long.MIN_VALUE;
        for (int index : order) {
            if (start[index] >= lastFinish) {
                count++;
                lastFinish = finish[index];
            }
        }
        return count;
    }

    public int maxActivitiesBrute(int[] start, int[] finish) {
        validateArrays(start, finish);
        int n = start.length;
        if (n > 20) {
            throw new IllegalArgumentException("Brute force supports at most 20 activities");
        }
        int best = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            int count = Integer.bitCount(mask);
            if (count <= best) {
                continue;
            }
            if (isCompatible(start, finish, mask, n)) {
                best = count;
            }
        }
        return best;
    }

    private boolean isCompatible(int[] start, int[] finish, int mask, int n) {
        for (int i = 0; i < n; i++) {
            if ((mask & (1 << i)) == 0) {
                continue;
            }
            for (int j = i + 1; j < n; j++) {
                if ((mask & (1 << j)) == 0) {
                    continue;
                }
                boolean iBeforeJ = finish[i] <= start[j];
                boolean jBeforeI = finish[j] <= start[i];
                if (!iBeforeJ && !jBeforeI) {
                    return false;
                }
            }
        }
        return true;
    }

    private Integer[] sortedByFinish(int[] start, int[] finish) {
        Integer[] order = new Integer[start.length];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> {
            int cmp = Integer.compare(finish[a], finish[b]);
            if (cmp != 0) {
                return cmp;
            }
            return Integer.compare(start[a], start[b]);
        });
        return order;
    }

    private void validateArrays(int[] start, int[] finish) {
        if (start == null || finish == null) {
            throw new IllegalArgumentException("Start and finish arrays must not be null");
        }
        if (start.length != finish.length) {
            throw new IllegalArgumentException("Start and finish arrays must have the same length");
        }
        for (int i = 0; i < start.length; i++) {
            if (start[i] > finish[i]) {
                throw new IllegalArgumentException("Activity start must not be after its finish");
            }
        }
    }
}
