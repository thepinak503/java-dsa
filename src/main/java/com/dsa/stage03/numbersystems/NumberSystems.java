package com.dsa.stage03.numbersystems;

public final class NumberSystems {
    private static final char[] HEX_DIGITS = "0123456789ABCDEF".toCharArray();

    private NumberSystems() {
    }

    public static String toBinary(int value) {
        requireNonNegative(value);
        if (value == 0) {
            return "0";
        }
        StringBuilder bits = new StringBuilder();
        int current = value;
        while (current > 0) {
            bits.append(current & 1);
            current >>>= 1;
        }
        return bits.reverse().toString();
    }

    public static String toHex(int value) {
        requireNonNegative(value);
        if (value == 0) {
            return "0";
        }
        StringBuilder hex = new StringBuilder();
        int current = value;
        while (current > 0) {
            hex.append(HEX_DIGITS[current & 0xF]);
            current >>>= 4;
        }
        return hex.reverse().toString();
    }

    public static int fromBinary(String binary) {
        validateBinary(binary);
        long value = 0;
        for (int i = 0; i < binary.length(); i++) {
            int digit = binary.charAt(i) - '0';
            value = value * 2 + digit;
            if (value > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("Binary value does not fit in an int");
            }
        }
        return (int) value;
    }

    public static String addBinary(String first, String second) {
        validateBinary(first);
        validateBinary(second);
        int i = first.length() - 1;
        int j = second.length() - 1;
        int carry = 0;
        StringBuilder sum = new StringBuilder();
        while (i >= 0 || j >= 0 || carry > 0) {
            int total = carry;
            if (i >= 0) {
                total += first.charAt(i) - '0';
                i--;
            }
            if (j >= 0) {
                total += second.charAt(j) - '0';
                j--;
            }
            sum.append(total % 2);
            carry = total / 2;
        }
        String result = sum.reverse().toString();
        int firstOne = 0;
        while (firstOne < result.length() - 1 && result.charAt(firstOne) == '0') {
            firstOne++;
        }
        return result.substring(firstOne);
    }

    private static void validateBinary(String text) {
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Binary string must not be null or empty");
        }
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c != '0' && c != '1') {
                throw new IllegalArgumentException("Binary string contains a non-binary character");
            }
        }
    }

    private static void requireNonNegative(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Value must be non-negative");
        }
    }
}
