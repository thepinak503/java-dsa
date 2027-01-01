package com.dsa.stage04.matrix;

import java.util.ArrayList;
import java.util.List;

public class MatrixTraversal {

    public static List<Integer> rowMajor(int[][] matrix) {
        int columns = validate(matrix);
        List<Integer> result = new ArrayList<>(matrix.length * columns);
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < columns; column++) {
                result.add(matrix[row][column]);
            }
        }
        return result;
    }

    public static List<Integer> columnMajor(int[][] matrix) {
        int columns = validate(matrix);
        List<Integer> result = new ArrayList<>(matrix.length * columns);
        for (int column = 0; column < columns; column++) {
            for (int row = 0; row < matrix.length; row++) {
                result.add(matrix[row][column]);
            }
        }
        return result;
    }

    public static List<Integer> mainDiagonal(int[][] matrix) {
        int columns = validate(matrix);
        int length = Math.min(matrix.length, columns);
        List<Integer> result = new ArrayList<>(length);
        for (int index = 0; index < length; index++) {
            result.add(matrix[index][index]);
        }
        return result;
    }

    public static List<Integer> antiDiagonal(int[][] matrix) {
        int columns = validate(matrix);
        int length = Math.min(matrix.length, columns);
        List<Integer> result = new ArrayList<>(length);
        for (int row = 0; row < length; row++) {
            result.add(matrix[row][columns - 1 - row]);
        }
        return result;
    }

    private static int validate(int[][] matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix must not be null");
        }
        if (matrix.length == 0) {
            return 0;
        }
        if (matrix[0] == null) {
            throw new IllegalArgumentException("Matrix rows must not be null");
        }
        int columns = matrix[0].length;
        for (int row = 0; row < matrix.length; row++) {
            if (matrix[row] == null || matrix[row].length != columns) {
                throw new IllegalArgumentException("Matrix must be rectangular and contain no null rows");
            }
        }
        return columns;
    }
}
