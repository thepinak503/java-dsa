package com.dsa.stage03.combinatorics;

public final class ProbabilityBasics {
    private ProbabilityBasics() {
    }

    public static int[] diceSumProbability(int target) {
        int favorable = 0;
        for (int first = 1; first <= 6; first++) {
            for (int second = 1; second <= 6; second++) {
                if (first + second == target) {
                    favorable++;
                }
            }
        }
        if (favorable == 0) {
            return new int[]{0, 1};
        }
        int divisor = gcd(favorable, 36);
        return new int[]{favorable / divisor, 36 / divisor};
    }

    public static double atLeastOneHeads(int tosses) {
        if (tosses < 0) {
            throw new IllegalArgumentException("Number of tosses must be non-negative");
        }
        if (tosses == 0) {
            return 0.0;
        }
        return 1.0 - Math.pow(0.5, tosses);
    }

    public static long[] atLeastOneHeadsFraction(int tosses) {
        if (tosses < 0) {
            throw new IllegalArgumentException("Number of tosses must be non-negative");
        }
        if (tosses > 62) {
            throw new IllegalArgumentException("Tosses are too large for an exact long fraction");
        }
        if (tosses == 0) {
            return new long[]{0, 1};
        }
        long totalOutcomes = 1L << tosses;
        return new long[]{totalOutcomes - 1, totalOutcomes};
    }

    public static double birthdayCollisionProbability(int people, int days) {
        if (people < 0) {
            throw new IllegalArgumentException("Number of people must be non-negative");
        }
        if (days <= 0) {
            throw new IllegalArgumentException("Number of days must be positive");
        }
        if (people <= 1) {
            return 0.0;
        }
        if (people > days) {
            return 1.0;
        }
        double noCollision = 1.0;
        for (int i = 0; i < people; i++) {
            noCollision *= (days - i) / (double) days;
        }
        return 1.0 - noCollision;
    }

    private static int gcd(int first, int second) {
        int a = first;
        int b = second;
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }
}
