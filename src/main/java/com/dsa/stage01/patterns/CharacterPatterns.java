package com.dsa.stage01.patterns;

public class CharacterPatterns {
    public static String alphabetTriangle(int rows) {
        requireRows(rows);
        StringBuilder builder = new StringBuilder();
        for (int row = 1; row <= rows; row++) {
            if (row > 1) {
                builder.append("\n");
            }
            for (int offset = 0; offset < row; offset++) {
                if (offset > 0) {
                    builder.append(" ");
                }
                builder.append((char) ('A' + offset));
            }
        }
        return builder.toString();
    }

    public static String repeatedLetterTriangle(int rows) {
        requireRows(rows);
        StringBuilder builder = new StringBuilder();
        for (int row = 1; row <= rows; row++) {
            if (row > 1) {
                builder.append("\n");
            }
            char letter = (char) ('A' + row - 1);
            for (int count = 1; count <= row; count++) {
                if (count > 1) {
                    builder.append(" ");
                }
                builder.append(letter);
            }
        }
        return builder.toString();
    }

    private static void requireRows(int rows) {
        if (rows < 1 || rows > 26) {
            throw new IllegalArgumentException("rows must be between 1 and 26");
        }
    }
}
