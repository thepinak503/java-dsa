package com.dsa.stage07.recursion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RecursionToIterationTest {
    @Test
    void factorialIterativeMatchesRecursive() {
        for (int i = 0; i <= 12; i++) {
            assertEquals(com.dsa.stage07.recursion.RecursionBasics.factorial(i),
                    RecursionToIteration.factorialIterative(i));
        }
    }
    @Test
    void sumToIterativeMatchesRecursive() {
        for (int i = 0; i <= 20; i++) {
            assertEquals(com.dsa.stage07.recursion.RecursionBasics.sumTo(i),
                    RecursionToIteration.sumToIterative(i));
        }
    }
    @Test
    void fibIterativeMatchesMemoized() {
        for (int i = 0; i <= 20; i++) {
            assertEquals(com.dsa.stage07.recursion.FibonacciRecursion.fibMemo(i),
                    RecursionToIteration.fibIterative(i));
        }
    }
    @Test
    void reverseIterativeWorks() {
        assertNull(RecursionToIteration.reverseIterative(null));
        assertEquals("", RecursionToIteration.reverseIterative(""));
        assertEquals("a", RecursionToIteration.reverseIterative("a"));
        assertEquals("olleh", RecursionToIteration.reverseIterative("hello"));
    }
}