package com.dsa.stage16.fundamentals;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FibonacciTabulationTest {
    @Test
    void fibHandlesKnownValues() {
        assertEquals(0, FibonacciTabulation.fib(0));
        assertEquals(1, FibonacciTabulation.fib(1));
        assertEquals(1, FibonacciTabulation.fib(2));
        assertEquals(5, FibonacciTabulation.fib(5));
        assertEquals(55, FibonacciTabulation.fib(10));
        assertEquals(832040, FibonacciTabulation.fib(30));
    }
    @Test
    void spaceOptimizedMatchesTabulation() {
        for (int i = 0; i <= 30; i++) {
            assertEquals(FibonacciTabulation.fib(i), FibonacciTabulation.fibSpaceOptimized(i));
        }
    }
}