package com.dsa.stage01.operators;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ArithmeticOpsTest {
    @Test
    void intDivisionTruncatesTowardZero() {
        assertEquals(3, ArithmeticOps.intDivision(7, 2));
        assertEquals(-3, ArithmeticOps.intDivision(-7, 2));
        assertEquals(-3, ArithmeticOps.intDivision(7, -2));
        assertEquals(3, ArithmeticOps.intDivision(-7, -2));
        assertEquals(0, ArithmeticOps.intDivision(1, 3));
    }

    @Test
    void doubleDivisionKeepsFraction() {
        assertEquals(3.5, ArithmeticOps.doubleDivision(7, 2), 0.0);
        assertEquals(-3.5, ArithmeticOps.doubleDivision(-7, 2), 0.0);
        assertEquals(2.0, ArithmeticOps.doubleDivision(8, 4), 0.0);
    }

    @Test
    void divisionByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> ArithmeticOps.intDivision(7, 0));
        assertThrows(IllegalArgumentException.class, () -> ArithmeticOps.doubleDivision(7, 0));
        assertThrows(IllegalArgumentException.class, () -> ArithmeticOps.remainder(7, 0));
        assertThrows(IllegalArgumentException.class, () -> ArithmeticOps.isDivisible(7, 0));
    }

    @Test
    void remainderKeepsSignOfDividend() {
        assertEquals(1, ArithmeticOps.remainder(7, 3));
        assertEquals(-1, ArithmeticOps.remainder(-7, 3));
        assertEquals(1, ArithmeticOps.remainder(7, -3));
        assertEquals(-1, ArithmeticOps.remainder(-7, -3));
        assertEquals(0, ArithmeticOps.remainder(12, 4));
    }

    @Test
    void isDivisibleChecksExactRemainder() {
        assertTrue(ArithmeticOps.isDivisible(12, 4));
        assertTrue(ArithmeticOps.isDivisible(0, 5));
        assertTrue(ArithmeticOps.isDivisible(-15, 3));
        assertFalse(ArithmeticOps.isDivisible(13, 4));
    }

    @Test
    void relationalHelpersCompareValues() {
        assertTrue(ArithmeticOps.isEqual(5, 5));
        assertFalse(ArithmeticOps.isEqual(5, 6));
        assertTrue(ArithmeticOps.isGreater(7, 3));
        assertFalse(ArithmeticOps.isGreater(3, 3));
        assertTrue(ArithmeticOps.isLessOrEqual(3, 3));
        assertTrue(ArithmeticOps.isLessOrEqual(-2, 0));
        assertFalse(ArithmeticOps.isLessOrEqual(4, 3));
    }

    @Test
    void isBetweenInclusiveHandlesBoundaries() {
        assertTrue(ArithmeticOps.isBetweenInclusive(5, 5, 10));
        assertTrue(ArithmeticOps.isBetweenInclusive(10, 5, 10));
        assertTrue(ArithmeticOps.isBetweenInclusive(7, 5, 10));
        assertFalse(ArithmeticOps.isBetweenInclusive(4, 5, 10));
        assertFalse(ArithmeticOps.isBetweenInclusive(11, 5, 10));
        assertTrue(ArithmeticOps.isBetweenInclusive(-3, -5, 0));
        assertTrue(ArithmeticOps.isBetweenInclusive(5, 5, 5));
    }

    @Test
    void isBetweenInclusiveRejectsInvertedRange() {
        assertThrows(IllegalArgumentException.class, () -> ArithmeticOps.isBetweenInclusive(5, 10, 5));
    }
}
