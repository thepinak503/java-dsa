package com.dsa.stage01.loops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoopUtilsTest {
    @Test
    void sumToAddsNumbersFromOneToLimit() {
        assertEquals(0L, LoopUtils.sumTo(0));
        assertEquals(1L, LoopUtils.sumTo(1));
        assertEquals(15L, LoopUtils.sumTo(5));
        assertEquals(55L, LoopUtils.sumTo(10));
        assertEquals(5050L, LoopUtils.sumTo(100));
    }

    @Test
    void sumToRejectsNegativeLimit() {
        assertThrows(IllegalArgumentException.class, () -> LoopUtils.sumTo(-1));
    }

    @Test
    void factorialComputesExpectedValues() {
        assertEquals(1L, LoopUtils.factorial(0));
        assertEquals(1L, LoopUtils.factorial(1));
        assertEquals(2L, LoopUtils.factorial(2));
        assertEquals(120L, LoopUtils.factorial(5));
        assertEquals(3628800L, LoopUtils.factorial(10));
        assertEquals(2432902008176640000L, LoopUtils.factorial(20));
    }

    @Test
    void factorialRejectsOutOfRangeInput() {
        assertThrows(IllegalArgumentException.class, () -> LoopUtils.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> LoopUtils.factorial(21));
    }

    @Test
    void multiplicationTablePrintsTenRows() {
        String expected = "3 x 1 = 3\n"
                + "3 x 2 = 6\n"
                + "3 x 3 = 9\n"
                + "3 x 4 = 12\n"
                + "3 x 5 = 15\n"
                + "3 x 6 = 18\n"
                + "3 x 7 = 21\n"
                + "3 x 8 = 24\n"
                + "3 x 9 = 27\n"
                + "3 x 10 = 30";
        assertEquals(expected, LoopUtils.multiplicationTable(3));
    }

    @Test
    void multiplicationTableHandlesLargeNumberWithoutIntOverflow() {
        String table = LoopUtils.multiplicationTable(100000);
        assertTrue(table.endsWith("100000 x 10 = 1000000"));
    }

    @Test
    void multiplicationTableRejectsNonPositiveInput() {
        assertThrows(IllegalArgumentException.class, () -> LoopUtils.multiplicationTable(0));
        assertThrows(IllegalArgumentException.class, () -> LoopUtils.multiplicationTable(-3));
    }
}
