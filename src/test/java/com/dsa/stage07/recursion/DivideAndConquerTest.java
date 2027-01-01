package com.dsa.stage07.recursion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DivideAndConquerTest {
    @Test
    void maxOfArrayFindsMaximum() {
        assertEquals(5, DivideAndConquer.maxOfArray(new int[]{5}));
        assertEquals(7, DivideAndConquer.maxOfArray(new int[]{1, 7, 3, 5}));
        assertEquals(-1, DivideAndConquer.maxOfArray(new int[]{-5, -1, -3}));
    }
    @Test
    void fastPowerComputesCorrectly() {
        assertEquals(1, DivideAndConquer.fastPower(5, 0));
        assertEquals(5, DivideAndConquer.fastPower(5, 1));
        assertEquals(25, DivideAndConquer.fastPower(5, 2));
        assertEquals(125, DivideAndConquer.fastPower(5, 3));
        assertEquals(1024, DivideAndConquer.fastPower(2, 10));
    }
    @Test
    void sumOfArrayComputesSum() {
        assertEquals(0, DivideAndConquer.sumOfArray(new int[]{}));
        assertEquals(5, DivideAndConquer.sumOfArray(new int[]{5}));
        assertEquals(15, DivideAndConquer.sumOfArray(new int[]{1, 2, 3, 4, 5}));
    }
}