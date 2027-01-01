package com.dsa.stage04.matrix;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MatrixBasicsTest {

    @Test
    void createBuildsZeroFilledMatrix() {
        int[][] matrix = MatrixBasics.create(2, 3);
        assertArrayEquals(new int[]{0, 0, 0}, matrix[0]);
        assertArrayEquals(new int[]{0, 0, 0}, matrix[1]);
    }

    @Test
    void createBuildsMatrixWithInitialValue() {
        int[][] matrix = MatrixBasics.create(2, 2, -7);
        assertArrayEquals(new int[]{-7, -7}, matrix[0]);
        assertArrayEquals(new int[]{-7, -7}, matrix[1]);
    }

    @Test
    void createHandlesZeroDimensions() {
        assertEquals(0, MatrixBasics.create(0, 4).length);
        assertEquals(2, MatrixBasics.create(2, 0).length);
        assertEquals(0, MatrixBasics.create(2, 0)[0].length);
    }

    @Test
    void createRejectsNegativeDimensions() {
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.create(-1, 2));
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.create(2, -1));
    }

    @Test
    void rowSumAddsValuesIncludingNegatives() {
        int[][] matrix = {{1, 2, 3}, {-4, 5, -6}};
        assertEquals(6, MatrixBasics.rowSum(matrix, 0));
        assertEquals(-5, MatrixBasics.rowSum(matrix, 1));
    }

    @Test
    void rowSumRejectsInvalidInput() {
        int[][] matrix = {{1, 2}, {3, 4}};
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.rowSum(matrix, -1));
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.rowSum(matrix, 2));
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.rowSum(null, 0));
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.rowSum(new int[][]{{1}, {2, 3}}, 0));
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.rowSum(new int[][]{{1}, null}, 0));
    }

    @Test
    void columnSumAddsValuesIncludingNegatives() {
        int[][] matrix = {{1, 2, 3}, {-4, 5, -6}};
        assertEquals(-3, MatrixBasics.columnSum(matrix, 0));
        assertEquals(7, MatrixBasics.columnSum(matrix, 1));
        assertEquals(-3, MatrixBasics.columnSum(matrix, 2));
    }

    @Test
    void columnSumRejectsInvalidInput() {
        int[][] matrix = {{1, 2}, {3, 4}};
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.columnSum(matrix, -1));
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.columnSum(matrix, 2));
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.columnSum(new int[0][0], 0));
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.columnSum(new int[][]{{1}, {2, 3}}, 0));
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.columnSum(null, 0));
    }

    @Test
    void toStringFormatsRowsWithoutTrailingNewline() {
        int[][] matrix = {{1, 2, 3}, {-4, 5, 6}};
        assertEquals("1 2 3\n-4 5 6", MatrixBasics.toString(matrix));
        assertEquals("42", MatrixBasics.toString(new int[][]{{42}}));
        assertEquals("[]", MatrixBasics.toString(new int[0][0]));
    }

    @Test
    void toStringRejectsInvalidMatrices() {
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.toString(null));
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.toString(new int[][]{{1, 2}, {3}}));
        assertThrows(IllegalArgumentException.class, () -> MatrixBasics.toString(new int[][]{null}));
    }
}
