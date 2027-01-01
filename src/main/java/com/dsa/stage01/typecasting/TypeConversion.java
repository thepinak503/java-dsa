package com.dsa.stage01.typecasting;

public class TypeConversion {
    public static double widenIntToDouble(int value) {
        return value;
    }

    public static long widenIntToLong(int value) {
        return value;
    }

    public static double widenFloatToDouble(float value) {
        return value;
    }

    public static byte narrowIntToByte(int value) {
        return (byte) value;
    }

    public static char narrowIntToChar(int value) {
        return (char) value;
    }

    public static int truncateDoubleToInt(double value) {
        return (int) value;
    }

    public static int parseInteger(String text) {
        String trimmed = requireText(text);
        try {
            return Integer.parseInt(trimmed);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("invalid integer: " + text, exception);
        }
    }

    public static double parseDecimal(String text) {
        String trimmed = requireText(text);
        try {
            return Double.parseDouble(trimmed);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("invalid decimal: " + text, exception);
        }
    }

    public static int firstCharCode(String text) {
        if (text == null) {
            throw new IllegalArgumentException("text must not be null");
        }
        if (text.isEmpty()) {
            throw new IllegalArgumentException("text must not be empty");
        }
        return text.charAt(0);
    }

    public static char charFromCode(int code) {
        if (code < Character.MIN_VALUE || code > Character.MAX_VALUE) {
            throw new IllegalArgumentException("code must be between 0 and 65535");
        }
        return (char) code;
    }

    private static String requireText(String text) {
        if (text == null) {
            throw new IllegalArgumentException("text must not be null");
        }
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("text must not be blank");
        }
        return trimmed;
    }
}
