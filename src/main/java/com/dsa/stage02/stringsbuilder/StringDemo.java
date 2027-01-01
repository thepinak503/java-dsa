package com.dsa.stage02.stringsbuilder;

public class StringDemo {
    public static String concatAll(String[] parts) {
        if (parts == null) {
            throw new IllegalArgumentException("Parts must not be null");
        }
        String result = "";
        for (String part : parts) {
            if (part == null) {
                throw new IllegalArgumentException("Parts must not contain null");
            }
            result += part;
        }
        return result;
    }

    public static int countOccurrences(String text, char target) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        int count = 0;
        for (int index = 0; index < text.length(); index++) {
            if (text.charAt(index) == target) {
                count++;
            }
        }
        return count;
    }

    public static String reverse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        StringBuilder builder = new StringBuilder();
        for (int index = text.length() - 1; index >= 0; index--) {
            builder.append(text.charAt(index));
        }
        return builder.toString();
    }

    public static boolean isPalindrome(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(text.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(text.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(text.charAt(left)) != Character.toLowerCase(text.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static String[] splitAndTrim(String csv) {
        if (csv == null) {
            throw new IllegalArgumentException("Csv must not be null");
        }
        String trimmed = csv.trim();
        if (trimmed.isEmpty()) {
            return new String[0];
        }
        String[] parts = trimmed.split(",");
        for (int index = 0; index < parts.length; index++) {
            parts[index] = parts[index].trim();
        }
        return parts;
    }
}
