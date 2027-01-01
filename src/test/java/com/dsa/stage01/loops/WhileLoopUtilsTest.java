package com.dsa.stage01.loops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class WhileLoopUtilsTest {
    @Test
    void reverseDigitsReversesPositiveNumbers() {
        assertEquals(321L, WhileLoopUtils.reverseDigits(123));
        assertEquals(21L, WhileLoopUtils.reverseDigits(1200));
        assertEquals(5L, WhileLoopUtils.reverseDigits(5));
        assertEquals(0L, WhileLoopUtils.reverseDigits(0));
    }

    @Test
    void reverseDigitsKeepsSignAndHandlesLargeResults() {
        assertEquals(-321L, WhileLoopUtils.reverseDigits(-123));
        assertEquals(7000000001L, WhileLoopUtils.reverseDigits(1000000007));
        assertEquals(-8463847412L, WhileLoopUtils.reverseDigits(Integer.MIN_VALUE));
    }

    @Test
    void countDigitsCountsAllDigits() {
        assertEquals(1, WhileLoopUtils.countDigits(0));
        assertEquals(1, WhileLoopUtils.countDigits(7));
        assertEquals(1, WhileLoopUtils.countDigits(-7));
        assertEquals(4, WhileLoopUtils.countDigits(1000));
        assertEquals(2, WhileLoopUtils.countDigits(-99));
        assertEquals(10, WhileLoopUtils.countDigits(Integer.MIN_VALUE));
    }

    @Test
    void collatzStepsCountsStepsUntilOne() {
        assertEquals(0, WhileLoopUtils.collatzSteps(1));
        assertEquals(1, WhileLoopUtils.collatzSteps(2));
        assertEquals(8, WhileLoopUtils.collatzSteps(6));
        assertEquals(111, WhileLoopUtils.collatzSteps(27));
    }

    @Test
    void collatzStepsRejectsNonPositiveInput() {
        assertThrows(IllegalArgumentException.class, () -> WhileLoopUtils.collatzSteps(0));
        assertThrows(IllegalArgumentException.class, () -> WhileLoopUtils.collatzSteps(-5));
    }
}
