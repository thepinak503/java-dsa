package com.dsa.stage01.recursion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RecursiveBasicsTest {
    @Test
    void factorialUsesBaseCaseAndRecursiveStep() {
        assertEquals(1L, RecursiveBasics.factorial(0));
        assertEquals(1L, RecursiveBasics.factorial(1));
        assertEquals(2L, RecursiveBasics.factorial(2));
        assertEquals(120L, RecursiveBasics.factorial(5));
        assertEquals(3628800L, RecursiveBasics.factorial(10));
        assertEquals(2432902008176640000L, RecursiveBasics.factorial(20));
    }

    @Test
    void factorialRejectsOutOfRangeInput() {
        assertThrows(IllegalArgumentException.class, () -> RecursiveBasics.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> RecursiveBasics.factorial(21));
    }

    @Test
    void sumToRecursivelyAddsDownToOne() {
        assertEquals(0L, RecursiveBasics.sumTo(0));
        assertEquals(1L, RecursiveBasics.sumTo(1));
        assertEquals(15L, RecursiveBasics.sumTo(5));
        assertEquals(55L, RecursiveBasics.sumTo(10));
        assertEquals(5050L, RecursiveBasics.sumTo(100));
    }

    @Test
    void sumToRejectsNegativeLimit() {
        assertThrows(IllegalArgumentException.class, () -> RecursiveBasics.sumTo(-1));
    }

    @Test
    void naiveFibonacciMatchesSequence() {
        assertEquals(0L, RecursiveBasics.naiveFibonacci(0));
        assertEquals(1L, RecursiveBasics.naiveFibonacci(1));
        assertEquals(1L, RecursiveBasics.naiveFibonacci(2));
        assertEquals(2L, RecursiveBasics.naiveFibonacci(3));
        assertEquals(55L, RecursiveBasics.naiveFibonacci(10));
        assertEquals(6765L, RecursiveBasics.naiveFibonacci(20));
    }

    @Test
    void naiveFibonacciRejectsOutOfRangeInput() {
        assertThrows(IllegalArgumentException.class, () -> RecursiveBasics.naiveFibonacci(-1));
        assertThrows(IllegalArgumentException.class, () -> RecursiveBasics.naiveFibonacci(93));
    }
}
