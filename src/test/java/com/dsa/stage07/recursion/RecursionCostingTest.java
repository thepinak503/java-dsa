package com.dsa.stage07.recursion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RecursionCostingTest {
    @Test
    void fibonacciCallCountMatchesKnownValues() {
        // T(n) = 1 + T(n-1) + T(n-2), T(0) = T(1) = 1
        // T(0)=1, T(1)=1, T(2)=3, T(3)=5, T(4)=9, T(5)=15, T(10)=177
        assertEquals(1, RecursionCosting.fibonacciNaiveCallCount(0));
        assertEquals(1, RecursionCosting.fibonacciNaiveCallCount(1));
        assertEquals(3, RecursionCosting.fibonacciNaiveCallCount(2));
        assertEquals(5, RecursionCosting.fibonacciNaiveCallCount(3));
        assertEquals(9, RecursionCosting.fibonacciNaiveCallCount(4));
        assertEquals(15, RecursionCosting.fibonacciNaiveCallCount(5));
        assertEquals(177, RecursionCosting.fibonacciNaiveCallCount(10));
    }
    @Test
    void binarySearchMaxCallsGrowsLogarithmically() {
        assertEquals(1, RecursionCosting.binarySearchMaxCalls(1));
        assertEquals(2, RecursionCosting.binarySearchMaxCalls(2));
        assertEquals(2, RecursionCosting.binarySearchMaxCalls(3));
        assertEquals(3, RecursionCosting.binarySearchMaxCalls(4));
    }
}