package com.dsa.stage01.patterns;

import java.math.BigInteger;

public class NumberPatterns {
    public static String numberTriangle(int rows) {
        requireRows(rows, 1, 100);
        StringBuilder builder = new StringBuilder();
        for (int row = 1; row <= rows; row++) {
            if (row > 1) {
                builder.append("\n");
            }
            for (int value = 1; value <= row; value++) {
                if (value > 1) {
                    builder.append(" ");
                }
                builder.append(value);
            }
        }
        return builder.toString();
    }

    public static String pascalTriangle(int rows) {
        requireRows(rows, 1, 30);
        StringBuilder builder = new StringBuilder();
        for (int row = 0; row < rows; row++) {
            if (row > 0) {
                builder.append("\n");
            }
            BigInteger coefficient = BigInteger.ONE;
            for (int column = 0; column <= row; column++) {
                if (column > 0) {
                    builder.append(" ");
                }
                builder.append(coefficient);
                coefficient = coefficient.multiply(BigInteger.valueOf(row - column))
                    .divide(BigInteger.valueOf(column + 1));
            }
        }
        return builder.toString();
    }

    private static void requireRows(int rows, int minimum, int maximum) {
        if (rows < minimum || rows > maximum) {
            throw new IllegalArgumentException("rows must be between " + minimum + " and " + maximum);
        }
    }
}
