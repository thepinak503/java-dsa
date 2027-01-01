package com.dsa.stage07.recursion;

import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RecursionBasicsTest {
    @Test
    void countDownReturnsCorrectSequence() {
        assertEquals(Collections.emptyList(), RecursionBasics.countDown(0));
        assertEquals(Collections.emptyList(), RecursionBasics.countDown(-5));
        assertEquals(List.of(3, 2, 1), RecursionBasics.countDown(3));
        assertEquals(List.of(5, 4, 3, 2, 1), RecursionBasics.countDown(5));
    }
    @Test
    void sumToHandlesKnownValues() {
        assertEquals(0, RecursionBasics.sumTo(0));
        assertEquals(1, RecursionBasics.sumTo(1));
        assertEquals(6, RecursionBasics.sumTo(3));
        assertEquals(55, RecursionBasics.sumTo(10));
    }
    @Test
    void sumToRejectsNegative() {
        assertEquals(0, RecursionBasics.sumTo(-5));
    }
    @Test
    void factorialHandlesKnownValues() {
        assertEquals(1, RecursionBasics.factorial(0));
        assertEquals(1, RecursionBasics.factorial(1));
        assertEquals(120, RecursionBasics.factorial(5));
        assertEquals(3628800, RecursionBasics.factorial(10));
    }
    @Test
    void iterativeAndRecursiveFactorialAgree() {
        for (int i = 0; i <= 12; i++) {
            assertEquals(RecursionBasics.factorialIterative(i), RecursionBasics.factorial(i));
        }
    }
}