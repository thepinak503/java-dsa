package com.dsa.stage03.divisors;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class DivisorsTest {

    @Test
    void listDivisorsReturnsSortedDivisors() {
        assertEquals(List.of(1), Divisors.listDivisors(1));
        assertEquals(List.of(1, 2, 3, 6), Divisors.listDivisors(6));
        assertEquals(List.of(1, 2, 3, 4, 6, 12), Divisors.listDivisors(12));
        assertEquals(List.of(1, 2, 4, 7, 14, 28), Divisors.listDivisors(28));
        assertEquals(List.of(1, 2, 3, 4, 6, 9, 12, 18, 36), Divisors.listDivisors(36));
        assertEquals(List.of(1, 13), Divisors.listDivisors(13));
        assertEquals(List.of(1, 7, 49), Divisors.listDivisors(49));
        assertEquals(List.of(1, 2, 4, 5, 10, 20, 25, 50, 100), Divisors.listDivisors(100));
    }

    @Test
    void countAndSumDivisorsHandleKnownValues() {
        assertEquals(1, Divisors.countDivisors(1));
        assertEquals(1L, Divisors.sumDivisors(1));
        assertEquals(6, Divisors.countDivisors(12));
        assertEquals(28L, Divisors.sumDivisors(12));
        assertEquals(9, Divisors.countDivisors(36));
        assertEquals(91L, Divisors.sumDivisors(36));
        assertEquals(6, Divisors.countDivisors(28));
        assertEquals(56L, Divisors.sumDivisors(28));
        assertEquals(9, Divisors.countDivisors(100));
        assertEquals(217L, Divisors.sumDivisors(100));
        assertEquals(2, Divisors.countDivisors(13));
        assertEquals(14L, Divisors.sumDivisors(13));
    }

    @Test
    void matchesBruteForceOnSmallNumbers() {
        for (int number = 1; number <= 500; number++) {
            List<Integer> expected = bruteDivisors(number);
            assertEquals(expected, Divisors.listDivisors(number));
            assertEquals(expected.size(), Divisors.countDivisors(number));
            long sum = 0;
            for (int divisor : expected) {
                sum += divisor;
            }
            assertEquals(sum, Divisors.sumDivisors(number));
        }
    }

    @Test
    void rejectsZeroAndNegativeNumbers() {
        assertThrows(IllegalArgumentException.class, () -> Divisors.listDivisors(0));
        assertThrows(IllegalArgumentException.class, () -> Divisors.listDivisors(-6));
        assertThrows(IllegalArgumentException.class, () -> Divisors.countDivisors(0));
        assertThrows(IllegalArgumentException.class, () -> Divisors.countDivisors(-1));
        assertThrows(IllegalArgumentException.class, () -> Divisors.sumDivisors(0));
        assertThrows(IllegalArgumentException.class, () -> Divisors.sumDivisors(-12));
    }

    private static List<Integer> bruteDivisors(int number) {
        List<Integer> divisors = new ArrayList<>();
        for (int divisor = 1; divisor <= number; divisor++) {
            if (number % divisor == 0) {
                divisors.add(divisor);
            }
        }
        return divisors;
    }
}
