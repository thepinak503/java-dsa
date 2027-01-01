package com.dsa.stage01.operators;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BitwiseOpsTest {
    @Test
    void basicBitwiseOperatorsCombineBits() {
        assertEquals(8, BitwiseOps.and(12, 10));
        assertEquals(14, BitwiseOps.or(12, 10));
        assertEquals(6, BitwiseOps.xor(12, 10));
        assertEquals(-1, BitwiseOps.not(0));
        assertEquals(-6, BitwiseOps.not(5));
        assertEquals(0, BitwiseOps.and(5, 2));
        assertEquals(7, BitwiseOps.or(5, 2));
    }

    @Test
    void shiftsMoveBits() {
        assertEquals(8, BitwiseOps.leftShift(1, 3));
        assertEquals(16, BitwiseOps.leftShift(2, 3));
        assertEquals(2, BitwiseOps.signedRightShift(8, 2));
        assertEquals(-4, BitwiseOps.signedRightShift(-8, 1));
        assertEquals(2147483644, BitwiseOps.unsignedRightShift(-8, 1));
        assertEquals(-1, BitwiseOps.signedRightShift(-1, 31));
        assertEquals(1, BitwiseOps.unsignedRightShift(-1, 31));
    }

    @Test
    void zeroShiftDistanceReturnsOriginalValue() {
        assertEquals(7, BitwiseOps.leftShift(7, 0));
        assertEquals(-7, BitwiseOps.signedRightShift(-7, 0));
        assertEquals(-7, BitwiseOps.unsignedRightShift(-7, 0));
    }

    @Test
    void shiftMethodsRejectOutOfRangeDistances() {
        assertThrows(IllegalArgumentException.class, () -> BitwiseOps.leftShift(1, -1));
        assertThrows(IllegalArgumentException.class, () -> BitwiseOps.leftShift(1, 32));
        assertThrows(IllegalArgumentException.class, () -> BitwiseOps.signedRightShift(1, 32));
        assertThrows(IllegalArgumentException.class, () -> BitwiseOps.unsignedRightShift(1, -1));
    }

    @Test
    void isEvenUsesLowestBit() {
        assertTrue(BitwiseOps.isEven(0));
        assertTrue(BitwiseOps.isEven(2));
        assertTrue(BitwiseOps.isEven(-2));
        assertTrue(BitwiseOps.isEven(-100));
        assertFalse(BitwiseOps.isEven(1));
        assertFalse(BitwiseOps.isEven(-1));
        assertFalse(BitwiseOps.isEven(7));
    }

    @Test
    void getSetClearToggleBitHandleSingleBits() {
        assertEquals(1, BitwiseOps.getBit(5, 0));
        assertEquals(0, BitwiseOps.getBit(5, 1));
        assertEquals(1, BitwiseOps.getBit(5, 2));
        assertEquals(0, BitwiseOps.getBit(5, 31));
        assertEquals(1, BitwiseOps.getBit(-1, 31));

        assertEquals(7, BitwiseOps.setBit(5, 1));
        assertEquals(5, BitwiseOps.setBit(5, 0));
        assertEquals(4, BitwiseOps.clearBit(5, 0));
        assertEquals(5, BitwiseOps.clearBit(5, 1));
        assertEquals(4, BitwiseOps.toggleBit(5, 0));
        assertEquals(7, BitwiseOps.toggleBit(5, 1));
        assertEquals(Integer.MIN_VALUE, BitwiseOps.setBit(0, 31));
    }

    @Test
    void bitPositionMustBeBetweenZeroAndThirtyOne() {
        assertThrows(IllegalArgumentException.class, () -> BitwiseOps.getBit(5, -1));
        assertThrows(IllegalArgumentException.class, () -> BitwiseOps.getBit(5, 32));
        assertThrows(IllegalArgumentException.class, () -> BitwiseOps.setBit(5, 32));
        assertThrows(IllegalArgumentException.class, () -> BitwiseOps.clearBit(5, -1));
        assertThrows(IllegalArgumentException.class, () -> BitwiseOps.toggleBit(5, 32));
    }

    @Test
    void swapViaXorExchangesValues() {
        assertArrayEquals(new int[]{5, 3}, BitwiseOps.swapViaXor(3, 5));
        assertArrayEquals(new int[]{0, 0}, BitwiseOps.swapViaXor(0, 0));
        assertArrayEquals(new int[]{-2, 9}, BitwiseOps.swapViaXor(9, -2));
        assertArrayEquals(new int[]{Integer.MIN_VALUE, 7},
                BitwiseOps.swapViaXor(7, Integer.MIN_VALUE));
    }
}
