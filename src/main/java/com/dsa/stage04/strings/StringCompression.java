package com.dsa.stage04.strings;

public class StringCompression {

    public static String runLengthCompress(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        if (text.isEmpty()) {
            return "";
        }
        StringBuilder compressed = new StringBuilder();
        int index = 0;
        while (index < text.length()) {
            char current = text.charAt(index);
            int next = index + 1;
            while (next < text.length() && text.charAt(next) == current) {
                next++;
            }
            compressed.append(current).append(next - index);
            index = next;
        }
        return compressed.toString();
    }

    public static int inPlaceCompress(char[] chars) {
        if (chars == null) {
            throw new IllegalArgumentException("Characters must not be null");
        }
        int length = chars.length;
        if (length == 0) {
            return 0;
        }
        int compressedLength = 0;
        int index = 0;
        while (index < length) {
            char current = chars[index];
            int next = index + 1;
            while (next < length && chars[next] == current) {
                next++;
            }
            int count = next - index;
            compressedLength += 1 + (count == 1 ? 0 : Integer.toString(count).length());
            index = next;
        }
        if (compressedLength >= length) {
            return length;
        }
        int read = 0;
        int write = 0;
        while (read < length) {
            char current = chars[read];
            int next = read + 1;
            while (next < length && chars[next] == current) {
                next++;
            }
            int count = next - read;
            chars[write] = current;
            write++;
            if (count > 1) {
                String digits = Integer.toString(count);
                for (int digitIndex = 0; digitIndex < digits.length(); digitIndex++) {
                    chars[write] = digits.charAt(digitIndex);
                    write++;
                }
            }
            read = next;
        }
        return write;
    }
}
