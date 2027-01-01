package com.dsa.stage16.fundamentals;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class FibonacciMemoTest {
    @Test
    void fibMatchesIterative() {
        for (int i = 0; i <= 20; i++) {
            assertEquals(FibonacciTabulation.fib(i), FibonacciMemo.fib(i));
            assertEquals(FibonacciTabulation.fib(i), FibonacciMemo.fibMemoMap(i));
        }
    }
    @Test
    void fibHandlesBaseCases() {
        assertEquals(0, FibonacciMemo.fib(0));
        assertEquals(1, FibonacciMemo.fib(1));
        assertEquals(1, FibonacciMemo.fib(2));
    }
    @Test
    void fibMemoMapMatchesMemo() {
        for (int i = 0; i <= 30; i++) {
            assertEquals(FibonacciMemo.fib(i), FibonacciMemo.fibMemoMap(i));
        }
    }
    @Test
    void randomComparison() {
        Random rand = new Random(42);
        for (int i = 0; i < 50; i++) {
            int n = rand.nextInt(25);
            assertEquals(FibonacciTabulation.fib(n), FibonacciMemo.fib(n));
        }
    }
}