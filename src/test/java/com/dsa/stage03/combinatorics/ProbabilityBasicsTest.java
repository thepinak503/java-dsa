package com.dsa.stage03.combinatorics;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ProbabilityBasicsTest {

    @Test
    void diceSumProbabilityReturnsReducedExactFractions() {
        assertArrayEquals(new int[]{1, 36}, ProbabilityBasics.diceSumProbability(2));
        assertArrayEquals(new int[]{1, 18}, ProbabilityBasics.diceSumProbability(3));
        assertArrayEquals(new int[]{1, 12}, ProbabilityBasics.diceSumProbability(4));
        assertArrayEquals(new int[]{1, 9}, ProbabilityBasics.diceSumProbability(5));
        assertArrayEquals(new int[]{5, 36}, ProbabilityBasics.diceSumProbability(6));
        assertArrayEquals(new int[]{1, 6}, ProbabilityBasics.diceSumProbability(7));
        assertArrayEquals(new int[]{5, 36}, ProbabilityBasics.diceSumProbability(8));
        assertArrayEquals(new int[]{1, 9}, ProbabilityBasics.diceSumProbability(9));
        assertArrayEquals(new int[]{1, 12}, ProbabilityBasics.diceSumProbability(10));
        assertArrayEquals(new int[]{1, 18}, ProbabilityBasics.diceSumProbability(11));
        assertArrayEquals(new int[]{1, 36}, ProbabilityBasics.diceSumProbability(12));
    }

    @Test
    void diceSumProbabilityHandlesImpossibleTargets() {
        assertArrayEquals(new int[]{0, 1}, ProbabilityBasics.diceSumProbability(1));
        assertArrayEquals(new int[]{0, 1}, ProbabilityBasics.diceSumProbability(0));
        assertArrayEquals(new int[]{0, 1}, ProbabilityBasics.diceSumProbability(13));
        assertArrayEquals(new int[]{0, 1}, ProbabilityBasics.diceSumProbability(-5));
    }

    @Test
    void diceProbabilitiesSumToOneAndAreReduced() {
        int commonNumerator = 0;
        int commonDenominator = 36;
        for (int target = 2; target <= 12; target++) {
            int[] fraction = ProbabilityBasics.diceSumProbability(target);
            assertEquals(1, gcd(fraction[0], fraction[1]));
            assertEquals(0, 36 % fraction[1]);
            commonNumerator += fraction[0] * (commonDenominator / fraction[1]);
        }
        assertEquals(commonDenominator, commonNumerator);
    }

    @Test
    void atLeastOneHeadsHandlesKnownValues() {
        assertEquals(0.0, ProbabilityBasics.atLeastOneHeads(0), 1e-12);
        assertEquals(0.5, ProbabilityBasics.atLeastOneHeads(1), 1e-12);
        assertEquals(0.75, ProbabilityBasics.atLeastOneHeads(2), 1e-12);
        assertEquals(0.875, ProbabilityBasics.atLeastOneHeads(3), 1e-12);
        assertEquals(0.9990234375, ProbabilityBasics.atLeastOneHeads(10), 1e-12);
    }

    @Test
    void atLeastOneHeadsFractionReturnsExactFractions() {
        assertArrayEquals(new long[]{0, 1}, ProbabilityBasics.atLeastOneHeadsFraction(0));
        assertArrayEquals(new long[]{1, 2}, ProbabilityBasics.atLeastOneHeadsFraction(1));
        assertArrayEquals(new long[]{3, 4}, ProbabilityBasics.atLeastOneHeadsFraction(2));
        assertArrayEquals(new long[]{7, 8}, ProbabilityBasics.atLeastOneHeadsFraction(3));
        assertArrayEquals(new long[]{1023, 1024}, ProbabilityBasics.atLeastOneHeadsFraction(10));
        assertArrayEquals(
                new long[]{(1L << 62) - 1, 1L << 62},
                ProbabilityBasics.atLeastOneHeadsFraction(62));
    }

    @Test
    void atLeastOneHeadsFractionMatchesApproximation() {
        for (int tosses = 0; tosses <= 40; tosses++) {
            long[] fraction = ProbabilityBasics.atLeastOneHeadsFraction(tosses);
            double fromFraction = (double) fraction[0] / fraction[1];
            assertEquals(fromFraction, ProbabilityBasics.atLeastOneHeads(tosses), 1e-12);
        }
    }

    @Test
    void atLeastOneHeadsRejectsNegativeTossesAndHugeFractions() {
        assertThrows(IllegalArgumentException.class, () -> ProbabilityBasics.atLeastOneHeads(-1));
        assertThrows(IllegalArgumentException.class, () -> ProbabilityBasics.atLeastOneHeadsFraction(-1));
        assertThrows(IllegalArgumentException.class, () -> ProbabilityBasics.atLeastOneHeadsFraction(63));
    }

    @Test
    void birthdayCollisionProbabilityHandlesKnownValues() {
        assertEquals(0.0, ProbabilityBasics.birthdayCollisionProbability(0, 365), 1e-12);
        assertEquals(0.0, ProbabilityBasics.birthdayCollisionProbability(1, 365), 1e-12);
        assertEquals(1.0 / 365.0, ProbabilityBasics.birthdayCollisionProbability(2, 365), 1e-9);
        assertEquals(0.5072972343, ProbabilityBasics.birthdayCollisionProbability(23, 365), 1e-6);
        assertEquals(0.9703735796, ProbabilityBasics.birthdayCollisionProbability(50, 365), 1e-6);
        assertEquals(1.0, ProbabilityBasics.birthdayCollisionProbability(2, 1), 1e-12);
        assertEquals(1.0, ProbabilityBasics.birthdayCollisionProbability(366, 365), 1e-12);
        assertEquals(1.0, ProbabilityBasics.birthdayCollisionProbability(100, 10), 1e-12);
    }

    @Test
    void birthdayCollisionProbabilityRejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> ProbabilityBasics.birthdayCollisionProbability(-1, 365));
        assertThrows(IllegalArgumentException.class, () -> ProbabilityBasics.birthdayCollisionProbability(10, 0));
        assertThrows(IllegalArgumentException.class, () -> ProbabilityBasics.birthdayCollisionProbability(10, -365));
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
