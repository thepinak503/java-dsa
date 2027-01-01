package com.dsa.stage01.datatypes;

import java.util.Locale;

public class DataTypeSizes {
    public static final int BYTE_BITS = 8;
    public static final int SHORT_BITS = 16;
    public static final int INT_BITS = 32;
    public static final int LONG_BITS = 64;
    public static final int CHAR_BITS = 16;
    public static final int FLOAT_BITS = 32;
    public static final int DOUBLE_BITS = 64;

    public static final byte BYTE_MIN = Byte.MIN_VALUE;
    public static final byte BYTE_MAX = Byte.MAX_VALUE;
    public static final short SHORT_MIN = Short.MIN_VALUE;
    public static final short SHORT_MAX = Short.MAX_VALUE;
    public static final int INT_MIN = Integer.MIN_VALUE;
    public static final int INT_MAX = Integer.MAX_VALUE;
    public static final long LONG_MIN = Long.MIN_VALUE;
    public static final long LONG_MAX = Long.MAX_VALUE;
    public static final char CHAR_MIN = Character.MIN_VALUE;
    public static final char CHAR_MAX = Character.MAX_VALUE;

    public static int bitsFor(String typeName) {
        String name = normalize(typeName);
        switch (name) {
            case "byte":
                return BYTE_BITS;
            case "short":
                return SHORT_BITS;
            case "int":
                return INT_BITS;
            case "long":
                return LONG_BITS;
            case "char":
                return CHAR_BITS;
            case "float":
                return FLOAT_BITS;
            case "double":
                return DOUBLE_BITS;
            default:
                throw new IllegalArgumentException("unknown type: " + typeName);
        }
    }

    public static String rangeDescription(String typeName) {
        String name = normalize(typeName);
        switch (name) {
            case "byte":
                return "byte: 8 bits, -128 to 127";
            case "short":
                return "short: 16 bits, -32768 to 32767";
            case "int":
                return "int: 32 bits, -2147483648 to 2147483647";
            case "long":
                return "long: 64 bits, -9223372036854775808 to 9223372036854775807";
            case "char":
                return "char: 16 bits, 0 to 65535";
            case "float":
                return "float: 32 bits, roughly +/-3.4E38";
            case "double":
                return "double: 64 bits, roughly +/-1.8E308";
            default:
                throw new IllegalArgumentException("unknown type: " + typeName);
        }
    }

    private static String normalize(String typeName) {
        if (typeName == null) {
            throw new IllegalArgumentException("typeName must not be null");
        }
        return typeName.trim().toLowerCase(Locale.ROOT);
    }
}
