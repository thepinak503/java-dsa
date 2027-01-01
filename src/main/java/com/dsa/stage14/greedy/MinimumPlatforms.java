package com.dsa.stage14.greedy;

import java.util.Arrays;

public class MinimumPlatforms {

    public int minPlatforms(int[] arrivals, int[] departures) {
        validate(arrivals, departures);
        int n = arrivals.length;
        if (n == 0) {
            return 0;
        }
        int[] sortedArrivals = arrivals.clone();
        int[] sortedDepartures = departures.clone();
        Arrays.sort(sortedArrivals);
        Arrays.sort(sortedDepartures);
        int platforms = 0;
        int maxPlatforms = 0;
        int arrivalIndex = 0;
        int departureIndex = 0;
        while (arrivalIndex < n) {
            boolean departureFirst = departureIndex < n
                    && sortedDepartures[departureIndex] < sortedArrivals[arrivalIndex];
            if (departureFirst) {
                platforms--;
                departureIndex++;
            } else {
                platforms++;
                maxPlatforms = Math.max(maxPlatforms, platforms);
                arrivalIndex++;
            }
        }
        return maxPlatforms;
    }

    private void validate(int[] arrivals, int[] departures) {
        if (arrivals == null || departures == null) {
            throw new IllegalArgumentException("Arrivals and departures must not be null");
        }
        if (arrivals.length != departures.length) {
            throw new IllegalArgumentException("Arrivals and departures must have the same length");
        }
        for (int i = 0; i < arrivals.length; i++) {
            if (arrivals[i] > departures[i]) {
                throw new IllegalArgumentException("Arrival must not be after departure");
            }
        }
    }
}
