package com.dsa.stage03.numbers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;
import org.junit.jupiter.api.Test;

public class FibonacciTest {

    @Test
    void allImplementationsMatchKnownValues() {
        long[] expected = {0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610};
        for (int n = 0; n < expected.length; n++) {
            assertEquals(expected[n], Fibonacci.naive(n));
            assertEquals(expected[n], Fibonacci.memoized(n));
            assertEquals(expected[n], Fibonacci.iterative(n));
            assertEquals(expected[n], Fibonacci.fastDoubling(n));
        }
    }

    @Test
    void largerIndicesFitInLong() {
        assertEquals(12586269025L, Fibonacci.iterative(50));
        assertEquals(12586269025L, Fibonacci.memoized(50));
        assertEquals(12586269025L, Fibonacci.fastDoubling(50));
        assertEquals(7540113804746346429L, Fibonacci.iterative(92));
        assertEquals(7540113804746346429L, Fibonacci.memoized(92));
        assertEquals(7540113804746346429L, Fibonacci.fastDoubling(92));
    }

    @Test
    void implementationsAgreeOnRandomIndices() {
        Random random = new Random(1515L);
        for (int i = 0; i < 100; i++) {
            int n = random.nextInt(26);
            long naiveValue = Fibonacci.naive(n);
            assertEquals(naiveValue, Fibonacci.memoized(n));
            assertEquals(naiveValue, Fibonacci.iterative(n));
            assertEquals(naiveValue, Fibonacci.fastDoubling(n));
        }
        for (int i = 0; i < 100; i++) {
            int n = random.nextInt(93);
            long iterativeValue = Fibonacci.iterative(n);
            assertEquals(iterativeValue, Fibonacci.memoized(n));
            assertEquals(iterativeValue, Fibonacci.fastDoubling(n));
        }
    }

    @Test
    void negativeIndexesAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> Fibonacci.naive(-1));
        assertThrows(IllegalArgumentException.class, () -> Fibonacci.memoized(-1));
        assertThrows(IllegalArgumentException.class, () -> Fibonacci.iterative(-1));
        assertThrows(IllegalArgumentException.class, () -> Fibonacci.fastDoubling(-1));
        assertThrows(IllegalArgumentException.class, () -> Fibonacci.fastDoublingMod(-1, 100));
    }

    @Test
    void fastDoublingModHandlesKnownValues() {
        assertEquals(0L, Fibonacci.fastDoublingMod(0, 1000));
        assertEquals(1L, Fibonacci.fastDoublingMod(1, 1000));
        assertEquals(55L, Fibonacci.fastDoublingMod(10, 1000));
        assertEquals(25L, Fibonacci.fastDoublingMod(50, 1000));
        assertEquals(0L, Fibonacci.fastDoublingMod(100, 1));
        assertEquals(0L, Fibonacci.fastDoublingMod(0, 1));
    }

    @Test
    void fastDoublingModMatchesIterativeModuloForSmallIndices() {
        long[] moduli = {2, 7, 1000, 1000000007L, 999999999999999989L};
        for (int n = 0; n <= 92; n++) {
            long exact = Fibonacci.iterative(n);
            for (long modulus : moduli) {
                assertEquals(exact % modulus, Fibonacci.fastDoublingMod(n, modulus));
            }
        }
    }

    @Test
    void fastDoublingModMatchesIterativeModuloOnRandomInputs() {
        Random random = new Random(1616L);
        for (int i = 0; i < 150; i++) {
            int n = random.nextInt(500);
            long modulus = Math.floorMod(random.nextLong(), 1000000000000000000L) + 2;
            assertEquals(iterativeModulo(n, modulus), Fibonacci.fastDoublingMod(n, modulus));
        }
    }

    @Test
    void fastDoublingModRejectsNonPositiveModulus() {
        assertThrows(IllegalArgumentException.class, () -> Fibonacci.fastDoublingMod(10, 0));
        assertThrows(IllegalArgumentException.class, () -> Fibonacci.fastDoublingMod(10, -5));
    }

    private static long iterativeModulo(int n, long modulus) {
        long previous = 0;
        long current = 1 % modulus;
        for (int i = 0; i < n; i++) {
            long next = (previous + current) % modulus;
            previous = current;
            current = next;
        }
        return previous;
    }
}
