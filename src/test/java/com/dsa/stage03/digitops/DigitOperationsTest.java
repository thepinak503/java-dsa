package com.dsa.stage03.digitops;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class DigitOperationsTest {

    @Test
    void extractDigitsReturnsMostSignificantFirst() {
        assertArrayEquals(new int[]{0}, DigitOperations.extractDigits(0));
        assertArrayEquals(new int[]{7}, DigitOperations.extractDigits(7));
        assertArrayEquals(new int[]{1, 2, 3, 4}, DigitOperations.extractDigits(1234));
        assertArrayEquals(new int[]{1, 0, 0, 0}, DigitOperations.extractDigits(1000));
        assertArrayEquals(new int[]{9, 8, 7, 6, 5, 4, 3, 2, 1}, DigitOperations.extractDigits(987654321));
    }

    @Test
    void extractDigitsRejectsNegativeInput() {
        assertThrows(IllegalArgumentException.class, () -> DigitOperations.extractDigits(-1));
    }

    @Test
    void reverseHandlesKnownValues() {
        assertEquals(0, DigitOperations.reverse(0));
        assertEquals(5, DigitOperations.reverse(5));
        assertEquals(321, DigitOperations.reverse(123));
        assertEquals(21, DigitOperations.reverse(120));
        assertEquals(1, DigitOperations.reverse(1000));
        assertEquals(123456789, DigitOperations.reverse(987654321));
        assertEquals(1000000001, DigitOperations.reverse(1000000001));
    }

    @Test
    void reverseThrowsOnOverflow() {
        assertThrows(ArithmeticException.class, () -> DigitOperations.reverse(2147483647));
        assertThrows(ArithmeticException.class, () -> DigitOperations.reverse(1000000009));
    }

    @Test
    void reverseRejectsNegativeInput() {
        assertThrows(IllegalArgumentException.class, () -> DigitOperations.reverse(-123));
    }

    @Test
    void sumDigitsHandlesKnownValues() {
        assertEquals(0, DigitOperations.sumDigits(0));
        assertEquals(9, DigitOperations.sumDigits(9));
        assertEquals(15, DigitOperations.sumDigits(12345));
        assertEquals(81, DigitOperations.sumDigits(999999999));
        assertEquals(1, DigitOperations.sumDigits(1000000000));
        assertEquals(46, DigitOperations.sumDigits(Integer.MAX_VALUE));
    }

    @Test
    void sumDigitsRejectsNegativeInput() {
        assertThrows(IllegalArgumentException.class, () -> DigitOperations.sumDigits(-5));
    }

    @Test
    void countDigitsHandlesKnownValues() {
        assertEquals(1, DigitOperations.countDigits(0));
        assertEquals(1, DigitOperations.countDigits(9));
        assertEquals(2, DigitOperations.countDigits(10));
        assertEquals(4, DigitOperations.countDigits(1000));
        assertEquals(10, DigitOperations.countDigits(Integer.MAX_VALUE));
    }

    @Test
    void countDigitsRejectsNegativeInput() {
        assertThrows(IllegalArgumentException.class, () -> DigitOperations.countDigits(-10));
    }
}
