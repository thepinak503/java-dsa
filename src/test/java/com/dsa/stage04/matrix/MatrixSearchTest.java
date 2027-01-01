package com.dsa.stage04.matrix;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MatrixSearchTest {

    private static final int[][] SORTED = {
            {1, 4, 7, 11},
            {2, 5, 8, 12},
            {3, 6, 9, 16},
            {10, 13, 14, 17}
    };

    @Test
    void staircaseFindsPresentAndRejectsAbsentTargets() {
        assertTrue(MatrixSearch.searchStaircase(SORTED, 1));
        assertTrue(MatrixSearch.searchStaircase(SORTED, 17));
        assertTrue(MatrixSearch.searchStaircase(SORTED, 9));
        assertTrue(MatrixSearch.searchStaircase(SORTED, 10));
        assertFalse(MatrixSearch.searchStaircase(SORTED, 0));
        assertFalse(MatrixSearch.searchStaircase(SORTED, 15));
        assertFalse(MatrixSearch.searchStaircase(SORTED, 18));
    }

    @Test
    void bruteFindsPresentAndRejectsAbsentTargets() {
        assertTrue(MatrixSearch.searchBrute(SORTED, 1));
        assertTrue(MatrixSearch.searchBrute(SORTED, 17));
        assertTrue(MatrixSearch.searchBrute(SORTED, 9));
        assertTrue(MatrixSearch.searchBrute(SORTED, 10));
        assertFalse(MatrixSearch.searchBrute(SORTED, 0));
        assertFalse(MatrixSearch.searchBrute(SORTED, 15));
        assertFalse(MatrixSearch.searchBrute(SORTED, 18));
    }

    @Test
    void searchesHandleEmptySingleAndNegativeValues() {
        assertFalse(MatrixSearch.searchStaircase(new int[0][0], 1));
        assertFalse(MatrixSearch.searchBrute(new int[0][0], 1));
        assertFalse(MatrixSearch.searchStaircase(new int[2][0], 1));
        assertFalse(MatrixSearch.searchBrute(new int[2][0], 1));
        int[][] negative = {{-9, -5}, {-4, -1}};
        assertTrue(MatrixSearch.searchStaircase(negative, -9));
        assertTrue(MatrixSearch.searchStaircase(negative, -1));
        assertFalse(MatrixSearch.searchStaircase(negative, -6));
    }

    @Test
    void searchesRejectInvalidMatrices() {
        assertThrows(IllegalArgumentException.class, () -> MatrixSearch.searchStaircase(null, 1));
        assertThrows(IllegalArgumentException.class, () -> MatrixSearch.searchBrute(new int[][]{{1, 2}, {3}}, 1));
        assertThrows(IllegalArgumentException.class, () -> MatrixSearch.searchStaircase(new int[][]{null}, 1));
    }

    @Test
    void staircaseMatchesBruteForceOnSeededSortedMatrices() {
        Random random = new Random(9031L);
        for (int trial = 0; trial < 100; trial++) {
            int rows = random.nextInt(8) + 1;
            int columns = random.nextInt(8) + 1;
            int[][] matrix = new int[rows][columns];
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    matrix[row][column] = row * 100 + column * 10 + random.nextInt(5);
                }
            }
            for (int probe = 0; probe < 20; probe++) {
                int target = probe < 10
                        ? matrix[random.nextInt(rows)][random.nextInt(columns)]
                        : random.nextInt(rows * 100 + columns * 10 + 10) - 5;
                boolean expected = linearContains(matrix, target);
                assertEquals(expected, MatrixSearch.searchBrute(matrix, target));
                assertEquals(expected, MatrixSearch.searchStaircase(matrix, target));
            }
        }
    }

    private static boolean linearContains(int[][] matrix, int target) {
        for (int[] row : matrix) {
            for (int value : row) {
                if (value == target) {
                    return true;
                }
            }
        }
        return false;
    }
}
