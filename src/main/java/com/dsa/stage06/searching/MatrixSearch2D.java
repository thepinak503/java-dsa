package com.dsa.stage06.searching;

public final class MatrixSearch2D {

    private MatrixSearch2D() {
    }

    public static boolean searchRowColSorted(int[][] matrix, int target) {
        validate(matrix);
        if (matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        int row = 0;
        int column = matrix[0].length - 1;
        while (row < matrix.length && column >= 0) {
            int value = matrix[row][column];
            if (value == target) {
                return true;
            }
            if (value > target) {
                column--;
            } else {
                row++;
            }
        }
        return false;
    }

    public static boolean bruteForce(int[][] matrix, int target) {
        validate(matrix);
        for (int[] row : matrix) {
            for (int value : row) {
                if (value == target) {
                    return true;
                }
            }
        }
        return false;
    }

    private static void validate(int[][] matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("matrix must not be null");
        }
        if (matrix.length == 0) {
            return;
        }
        int columns = matrix[0].length;
        for (int[] row : matrix) {
            if (row == null) {
                throw new IllegalArgumentException("matrix rows must not be null");
            }
            if (row.length != columns) {
                throw new IllegalArgumentException("matrix must be rectangular");
            }
        }
    }
}
