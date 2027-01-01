package com.dsa.stage01.patterns;

public class StarPatterns {
    public static String rightTriangle(int rows) {
        requirePositive(rows);
        StringBuilder builder = new StringBuilder();
        for (int row = 1; row <= rows; row++) {
            if (row > 1) {
                builder.append("\n");
            }
            appendStars(builder, row);
        }
        return builder.toString();
    }

    public static String invertedTriangle(int rows) {
        requirePositive(rows);
        StringBuilder builder = new StringBuilder();
        for (int row = rows; row >= 1; row--) {
            if (row < rows) {
                builder.append("\n");
            }
            appendStars(builder, row);
        }
        return builder.toString();
    }

    public static String pyramid(int rows) {
        requirePositive(rows);
        StringBuilder builder = new StringBuilder();
        for (int row = 1; row <= rows; row++) {
            if (row > 1) {
                builder.append("\n");
            }
            appendSpaces(builder, rows - row);
            appendStars(builder, 2 * row - 1);
        }
        return builder.toString();
    }

    public static String diamond(int rows) {
        requirePositive(rows);
        StringBuilder builder = new StringBuilder(pyramid(rows));
        for (int row = rows - 1; row >= 1; row--) {
            builder.append("\n");
            appendSpaces(builder, rows - row);
            appendStars(builder, 2 * row - 1);
        }
        return builder.toString();
    }

    private static void appendSpaces(StringBuilder builder, int count) {
        for (int index = 0; index < count; index++) {
            builder.append(' ');
        }
    }

    private static void appendStars(StringBuilder builder, int count) {
        for (int index = 0; index < count; index++) {
            builder.append('*');
        }
    }

    private static void requirePositive(int rows) {
        if (rows < 1) {
            throw new IllegalArgumentException("rows must be positive");
        }
    }
}
