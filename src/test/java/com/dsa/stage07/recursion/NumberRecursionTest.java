package com.dsa.stage07.recursion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NumberRecursionTest {
    @Test
    void factorialHandlesKnownValues() {
        assertEquals(1, NumberRecursion.factorial(0));
        assertEquals(1, NumberRecursion.factorial(1));
        assertEquals(120, NumberRecursion.factorial(5));
    }
    @Test
    void sumToHandlesKnownValues() {
        assertEquals(0, NumberRecursion.sumTo(0));
        assertEquals(1, NumberRecursion.sumTo(1));
        assertEquals(6, NumberRecursion.sumTo(3));
    }
    @Test
    void powerHandlesKnownValues() {
        assertEquals(1, NumberRecursion.power(5, 0));
        assertEquals(5, NumberRecursion.power(5, 1));
        assertEquals(25, NumberRecursion.power(5, 2));
        assertEquals(125, NumberRecursion.power(5, 3));
    }
    @Test
    void digitSumHandlesKnownValues() {
        assertEquals(0, NumberRecursion.digitSum(0));
        assertEquals(5, NumberRecursion.digitSum(5));
        assertEquals(10, NumberRecursion.digitSum(19));
        assertEquals(15, NumberRecursion.digitSum(12345));
    }
}