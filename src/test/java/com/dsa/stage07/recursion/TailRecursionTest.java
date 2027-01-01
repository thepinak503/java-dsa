package com.dsa.stage07.recursion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TailRecursionTest {
    @Test
    void tailRecursiveSumMatchesIterative() {
        for (int n = 0; n <= 20; n++) {
            assertEquals(TailRecursion.sumIterative(n), TailRecursion.sumTail(n));
        }
    }
    @Test
    void sumIterativeHandlesKnownValues() {
        assertEquals(0, TailRecursion.sumIterative(0));
        assertEquals(1, TailRecursion.sumIterative(1));
        assertEquals(10, TailRecursion.sumIterative(4));
        assertEquals(55, TailRecursion.sumIterative(10));
    }
}