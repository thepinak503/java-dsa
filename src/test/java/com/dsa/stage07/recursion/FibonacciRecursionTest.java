package com.dsa.stage07.recursion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FibonacciRecursionTest {
    @Test
    void naiveRecursiveFibonacciHandlesSmallValues() {
        assertEquals(0, FibonacciRecursion.fibNaive(0));
        assertEquals(1, FibonacciRecursion.fibNaive(1));
        assertEquals(1, FibonacciRecursion.fibNaive(2));
        assertEquals(2, FibonacciRecursion.fibNaive(3));
        assertEquals(3, FibonacciRecursion.fibNaive(4));
        assertEquals(5, FibonacciRecursion.fibNaive(5));
        assertEquals(8, FibonacciRecursion.fibNaive(6));
    }
    @Test
    void memoizedFibonacciMatchesNaive() {
        for (int i = 0; i <= 20; i++) {
            assertEquals(FibonacciRecursion.fibNaive(i), FibonacciRecursion.fibMemo(i));
        }
    }
    @Test
    void iterativeFibonacciMatchesMemoized() {
        for (int i = 0; i <= 40; i++) {
            assertEquals(FibonacciRecursion.fibMemo(i), FibonacciRecursion.fibIterative(i));
        }
    }
    @Test
    void iterativeHandlesLargerValues() {
        assertEquals(832040, FibonacciRecursion.fibIterative(30));
        assertEquals(102334155, FibonacciRecursion.fibIterative(40));
    }
}