package com.dsa.stage01.operators;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LogicalOpsTest {
    @Test
    void andSkipsRightSideWhenLeftIsFalse() {
        int[] counter = {0};
        assertFalse(LogicalOps.evaluateAnd(false, counter));
        assertEquals(0, counter[0]);
    }

    @Test
    void andEvaluatesRightSideWhenLeftIsTrue() {
        int[] counter = {0};
        assertTrue(LogicalOps.evaluateAnd(true, counter));
        assertEquals(1, counter[0]);
    }

    @Test
    void orSkipsRightSideWhenLeftIsTrue() {
        int[] counter = {0};
        assertTrue(LogicalOps.evaluateOr(true, counter));
        assertEquals(0, counter[0]);
    }

    @Test
    void orEvaluatesRightSideWhenLeftIsFalse() {
        int[] counter = {0};
        assertFalse(LogicalOps.evaluateOr(false, counter));
        assertEquals(1, counter[0]);
    }

    @Test
    void shortCircuitMethodsRejectInvalidCounter() {
        assertThrows(IllegalArgumentException.class, () -> LogicalOps.evaluateAnd(true, null));
        assertThrows(IllegalArgumentException.class, () -> LogicalOps.evaluateOr(false, new int[0]));
    }

    @Test
    void prefixIncrementReturnsNewValue() {
        assertArrayEquals(new int[]{6, 6}, LogicalOps.prefixIncrement(5));
        assertArrayEquals(new int[]{0, 0}, LogicalOps.prefixIncrement(-1));
    }

    @Test
    void postfixIncrementReturnsOldValue() {
        assertArrayEquals(new int[]{5, 6}, LogicalOps.postfixIncrement(5));
        assertArrayEquals(new int[]{-1, 0}, LogicalOps.postfixIncrement(-1));
    }

    @Test
    void decrementOperatorsBehaveCorrectly() {
        assertArrayEquals(new int[]{4, 4}, LogicalOps.prefixDecrement(5));
        assertArrayEquals(new int[]{5, 4}, LogicalOps.postfixDecrement(5));
        assertArrayEquals(new int[]{-1, -1}, LogicalOps.prefixDecrement(0));
        assertArrayEquals(new int[]{0, -1}, LogicalOps.postfixDecrement(0));
    }

    @Test
    void compoundAssignmentOperatorsUpdateCurrentValue() {
        assertEquals(8, LogicalOps.addAssign(5, 3));
        assertEquals(2, LogicalOps.subtractAssign(5, 3));
        assertEquals(15, LogicalOps.multiplyAssign(5, 3));
        assertEquals(5, LogicalOps.divideAssign(15, 3));
        assertEquals(2, LogicalOps.remainderAssign(17, 3));
        assertEquals(-15, LogicalOps.multiplyAssign(5, -3));
    }

    @Test
    void compoundDivisionRejectsZeroDivisor() {
        assertThrows(IllegalArgumentException.class, () -> LogicalOps.divideAssign(10, 0));
        assertThrows(IllegalArgumentException.class, () -> LogicalOps.remainderAssign(10, 0));
    }

    @Test
    void unaryOperatorsNegateAndInvert() {
        assertFalse(LogicalOps.logicalNot(true));
        assertTrue(LogicalOps.logicalNot(false));
        assertEquals(-5, LogicalOps.negate(5));
        assertEquals(5, LogicalOps.negate(-5));
        assertEquals(0, LogicalOps.negate(0));
    }
}
