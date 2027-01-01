package com.dsa.stage06.searching;

public final class BinarySearchOnAnswer {

    private BinarySearchOnAnswer() {
    }

    public static int sqrtFloor(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must not be negative");
        }
        int low = 0;
        int high = n;
        int answer = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            long square = (long) mid * mid;
            if (square <= n) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return answer;
    }

    public static int minEatingSpeed(int[] piles, int hours) {
        validatePositiveArray(piles, "piles");
        if (hours < piles.length) {
            throw new IllegalArgumentException("hours must be at least the number of piles");
        }
        int maxPile = 0;
        for (int pile : piles) {
            maxPile = Math.max(maxPile, pile);
        }
        int low = 1;
        int high = maxPile;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (canEatAll(piles, hours, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    public static int minCapacityToShip(int[] weights, int days) {
        validatePositiveArray(weights, "weights");
        if (days < 1) {
            throw new IllegalArgumentException("days must be positive");
        }
        int maxWeight = 0;
        long totalWeight = 0;
        for (int weight : weights) {
            maxWeight = Math.max(maxWeight, weight);
            totalWeight += weight;
        }
        if (totalWeight > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("total weight exceeds int range");
        }
        int low = maxWeight;
        int high = (int) totalWeight;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (canShip(weights, days, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    private static boolean canEatAll(int[] piles, int hours, int speed) {
        long elapsed = 0;
        for (int pile : piles) {
            elapsed += (pile - 1) / speed + 1;
            if (elapsed > hours) {
                return false;
            }
        }
        return true;
    }

    private static boolean canShip(int[] weights, int days, int capacity) {
        int usedDays = 1;
        long load = 0;
        for (int weight : weights) {
            if (load + weight > capacity) {
                usedDays++;
                load = weight;
                if (usedDays > days) {
                    return false;
                }
            } else {
                load += weight;
            }
        }
        return usedDays <= days;
    }

    private static void validatePositiveArray(int[] values, String name) {
        if (values == null) {
            throw new IllegalArgumentException(name + " must not be null");
        }
        if (values.length == 0) {
            throw new IllegalArgumentException(name + " must not be empty");
        }
        for (int value : values) {
            if (value <= 0) {
                throw new IllegalArgumentException(name + " must contain positive values");
            }
        }
    }
}
