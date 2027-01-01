package com.dsa.stage01.patterns;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NumberPatternsTest {
    @Test
    void numberTrianglePrintsIncreasingRows() {
        assertEquals("1", NumberPatterns.numberTriangle(1));
        assertEquals("1\n1 2\n1 2 3", NumberPatterns.numberTriangle(3));
        assertEquals("1\n1 2\n1 2 3\n1 2 3 4", NumberPatterns.numberTriangle(4));
    }

    @Test
    void numberTriangleRejectsRowsOutsideAllowedRange() {
        assertThrows(IllegalArgumentException.class, () -> NumberPatterns.numberTriangle(0));
        assertThrows(IllegalArgumentException.class, () -> NumberPatterns.numberTriangle(-1));
        assertThrows(IllegalArgumentException.class, () -> NumberPatterns.numberTriangle(101));
    }

    @Test
    void pascalTriangleBuildsBinomialRows() {
        assertEquals("1", NumberPatterns.pascalTriangle(1));
        assertEquals("1\n1 1", NumberPatterns.pascalTriangle(2));
        assertEquals("1\n1 1\n1 2 1", NumberPatterns.pascalTriangle(3));
        assertEquals("1\n1 1\n1 2 1\n1 3 3 1\n1 4 6 4 1", NumberPatterns.pascalTriangle(5));
    }

    @Test
    void pascalTriangleHandlesLargestAllowedSize() {
        String result = NumberPatterns.pascalTriangle(30);
        String[] lines = result.split("\n");
        assertEquals(30, lines.length);
        assertEquals("1 29 406 3654 23751 118755 475020 1560780 4292145 10015005 20030010 "
                + "34597290 51895935 67863915 77558760 77558760 67863915 51895935 34597290 "
                + "20030010 10015005 4292145 1560780 475020 118755 23751 3654 406 29 1", lines[29]);
    }

    @Test
    void pascalTriangleRejectsRowsOutsideAllowedRange() {
        assertThrows(IllegalArgumentException.class, () -> NumberPatterns.pascalTriangle(0));
        assertThrows(IllegalArgumentException.class, () -> NumberPatterns.pascalTriangle(-1));
        assertThrows(IllegalArgumentException.class, () -> NumberPatterns.pascalTriangle(31));
    }
}
