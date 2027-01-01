package com.dsa.stage04.strings;

public class StringReversalPalindrome {

    public static void reverseInPlace(char[] chars) {
        if (chars == null) {
            throw new IllegalArgumentException("Characters must not be null");
        }
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            char temporary = chars[left];
            chars[left] = chars[right];
            chars[right] = temporary;
            left++;
            right--;
        }
    }

    public static String reverseString(String text) {
        requireText(text);
        char[] chars = text.toCharArray();
        reverseInPlace(chars);
        return new String(chars);
    }

    public static boolean isPalindrome(String text) {
        requireText(text);
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static boolean isPalindromeIgnoreCaseAndNonAlphanumeric(String text) {
        requireText(text);
        int left = 0;
        int right = text.length() - 1;
        while (true) {
            while (left < right && !Character.isLetterOrDigit(text.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(text.charAt(right))) {
                right--;
            }
            if (left >= right) {
                return true;
            }
            if (Character.toLowerCase(text.charAt(left)) != Character.toLowerCase(text.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
    }

    private static void requireText(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
    }
}
