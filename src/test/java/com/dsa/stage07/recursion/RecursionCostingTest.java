package com.dsa.stage07.recursion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RecursionCostingTest {
    @Test
    void fibonacciCallCountMatchesKnownValues() {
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