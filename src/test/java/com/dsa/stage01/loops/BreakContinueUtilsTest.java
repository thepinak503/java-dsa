package com.dsa.stage01.loops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BreakContinueUtilsTest {
    @Test
    void firstDivisorGreaterThanFindsSmallestMatchingDivisor() {
        assertEquals(2, BreakContinueUtils.firstDivisorGreaterThan(28, 1));
        assertEquals(4, BreakContinueUtils.firstDivisorGreaterThan(28, 2));
        assertEquals(7, BreakContinueUtils.firstDivisorGreaterThan(28, 4));
        assertEquals(17, BreakContinueUtils.firstDivisorGreaterThan(17, 1));
        assertEquals(10, BreakContinueUtils.firstDivisorGreaterThan(10, 5));
    }

    @Test
    void firstDivisorGreaterThanReturnsMinusOneWhenNoneFits() {
        assertEquals(-1, BreakContinueUtils.firstDivisorGreaterThan(17, 17));
        assertEquals(-1, BreakContinueUtils.firstDivisorGreaterThan(17, 30));
    }

    @Test
    void firstDivisorGreaterThanRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> BreakContinueUtils.firstDivisorGreaterThan(1, 0));
        assertThrows(IllegalArgumentException.class, () -> BreakContinueUtils.firstDivisorGreaterThan(10, -1));
    }

    @Test
    void firstPrimeAboveFindsNextPrime() {
        assertEquals(2, BreakContinueUtils.firstPrimeAbove(0));
        assertEquals(2, BreakContinueUtils.firstPrimeAbove(1));
        assertEquals(3, BreakContinueUtils.firstPrimeAbove(2));
        assertEquals(11, BreakContinueUtils.firstPrimeAbove(10));
        assertEquals(101, BreakContinueUtils.firstPrimeAbove(100));
    }

    @Test
    void firstPrimeAboveRejectsNegativeLimit() {
        assertThrows(IllegalArgumentException.class, () -> BreakContinueUtils.firstPrimeAbove(-1));
    }

    @Test
    void sumSkippingMultiplesSkipsDivisibleNumbers() {
        assertEquals(37L, BreakContinueUtils.sumSkippingMultiples(10, 3));
        assertEquals(0L, BreakContinueUtils.sumSkippingMultiples(5, 1));
        assertEquals(0L, BreakContinueUtils.sumSkippingMultiples(0, 2));
        assertEquals(55L, BreakContinueUtils.sumSkippingMultiples(10, 11));
    }

    @Test
    void sumSkippingMultiplesRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> BreakContinueUtils.sumSkippingMultiples(-1, 2));
        assertThrows(IllegalArgumentException.class, () -> BreakContinueUtils.sumSkippingMultiples(5, 0));
    }

    @Test
    void firstDuplicatePairReturnsFirstMatchingIndices() {
        assertArrayEquals(new int[]{1, 2}, BreakContinueUtils.firstDuplicatePair(new int[]{1, 2, 2, 3}));
        assertArrayEquals(new int[]{0, 2}, BreakContinueUtils.firstDuplicatePair(new int[]{4, 5, 4, 5}));
        assertArrayEquals(new int[]{0, 1}, BreakContinueUtils.firstDuplicatePair(new int[]{-3, -3}));
        assertArrayEquals(new int[]{}, BreakContinueUtils.firstDuplicatePair(new int[]{1, 2, 3}));
        assertArrayEquals(new int[]{}, BreakContinueUtils.firstDuplicatePair(new int[]{}));
        assertArrayEquals(new int[]{}, BreakContinueUtils.firstDuplicatePair(new int[]{7}));
    }

    @Test
    void firstDuplicatePairRejectsNullArray() {
        assertThrows(IllegalArgumentException.class, () -> BreakContinueUtils.firstDuplicatePair(null));
    }
}
