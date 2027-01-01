package com.dsa.stage06.searching;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MatrixSearch2DTest {

    @Test
    void staircaseFindsPresentAndRejectsAbsentTargets() {
        int[][] matrix = {
                {1, 4, 7, 11, 15},
                {2, 5, 8, 12, 19},
                {3, 6, 9, 16, 22},
                {10, 13, 14, 17, 24},
                {18, 21, 23, 26, 30}
        };
        assertTrue(MatrixSearch2D.searchRowColSorted(matrix, 1));
        assertTrue(MatrixSearch2D.searchRowColSorted(matrix, 5));
        assertTrue(MatrixSearch2D.searchRowColSorted(matrix, 15));
        assertTrue(MatrixSearch2D.searchRowColSorted(matrix, 23));
        assertTrue(MatrixSearch2D.searchRowColSorted(matrix, 30));
        assertFalse(MatrixSearch2D.searchRowColSorted(matrix, 0));
        assertFalse(MatrixSearch2D.searchRowColSorted(matrix, 20));
        assertFalse(MatrixSearch2D.searchRowColSorted(matrix, 31));
    }

    @Test
    void bruteForceMatchesFixedExamples() {
        int[][] matrix = {
                {1, 4, 7, 11, 15},
                {2, 5, 8, 12, 19},
                {3, 6, 9, 16, 22},
                {10, 13, 14, 17, 24},
                {18, 21, 23, 26, 30}
        };
        assertTrue(MatrixSearch2D.bruteForce(matrix, 1));
        assertTrue(MatrixSearch2D.bruteForce(matrix, 16));
        assertTrue(MatrixSearch2D.bruteForce(matrix, 30));
        assertFalse(MatrixSearch2D.bruteForce(matrix, 0));
        assertFalse(MatrixSearch2D.bruteForce(matrix, 20));
        assertFalse(MatrixSearch2D.bruteForce(matrix, 31));
    }

    @Test
    void handlesSingleElementEmptyAndZeroColumnMatrices() {
        int[][] single = {{7}};
        assertTrue(MatrixSearch2D.searchRowColSorted(single, 7));
        assertFalse(MatrixSearch2D.searchRowColSorted(single, 8));
        assertTrue(MatrixSearch2D.bruteForce(single, 7));
        assertFalse(MatrixSearch2D.bruteForce(single, 8));
        assertFalse(MatrixSearch2D.searchRowColSorted(new int[0][0], 1));
        assertFalse(MatrixSearch2D.bruteForce(new int[0][0], 1));
        assertFalse(MatrixSearch2D.searchRowColSorted(new int[][]{{}}, 1));
        assertFalse(MatrixSearch2D.bruteForce(new int[][]{{}}, 1));
        assertFalse(MatrixSearch2D.searchRowColSorted(new int[2][0], 1));
        assertFalse(MatrixSearch2D.bruteForce(new int[2][0], 1));
    }

    @Test
    void handlesNegativeValuesAndDuplicates() {
        int[][] matrix = {
                {-5, -5, 0},
                {-5, 0, 2},
                {0, 2, 2}
        };
        assertTrue(MatrixSearch2D.searchRowColSorted(matrix, -5));
        assertTrue(MatrixSearch2D.searchRowColSorted(matrix, 0));
        assertTrue(MatrixSearch2D.searchRowColSorted(matrix, 2));
        assertFalse(MatrixSearch2D.searchRowColSorted(matrix, -6));
        assertFalse(MatrixSearch2D.searchRowColSorted(matrix, 1));
        assertFalse(MatrixSearch2D.searchRowColSorted(matrix, 3));
        assertTrue(MatrixSearch2D.bruteForce(matrix, 0));
        assertFalse(MatrixSearch2D.bruteForce(matrix, 1));
    }

    @Test
    void staircaseAgreesWithBruteForceOnSeededRandomSortedMatrices() {
        Random random = new Random(606L);
        for (int trial = 0; trial < 60; trial++) {
            int rows = 1 + random.nextInt(5);
            int columns = 1 + random.nextInt(5);
            int total = rows * columns;
            int[] flat = new int[total];
            for (int i = 0; i < total; i++) {
                flat[i] = random.nextInt(31) - 15;
            }
            Arrays.sort(flat);
            int[][] matrix = new int[rows][columns];
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    matrix[row][column] = flat[row * columns + column];
                }
            }
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    assertTrue(MatrixSearch2D.searchRowColSorted(matrix, matrix[row][column]));
                }
            }
            for (int query = 0; query < 20; query++) {
                int target = random.nextInt(41) - 20;
                assertEquals(
                        MatrixSearch2D.bruteForce(matrix, target),
                        MatrixSearch2D.searchRowColSorted(matrix, target)
                );
            }
        }
    }

    @Test
    void invalidMatricesAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> MatrixSearch2D.searchRowColSorted(null, 1));
        assertThrows(IllegalArgumentException.class, () -> MatrixSearch2D.bruteForce(null, 1));
        int[][] ragged = {{1, 2}, {3}};
        int[][] nullRow = {{1, 2}, null};
        assertThrows(IllegalArgumentException.class, () -> MatrixSearch2D.searchRowColSorted(ragged, 1));
        assertThrows(IllegalArgumentException.class, () -> MatrixSearch2D.bruteForce(ragged, 1));
        assertThrows(IllegalArgumentException.class, () -> MatrixSearch2D.searchRowColSorted(nullRow, 1));
        assertThrows(IllegalArgumentException.class, () -> MatrixSearch2D.bruteForce(nullRow, 1));
    }
}
