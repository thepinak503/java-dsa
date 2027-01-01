package com.dsa.stage07.recursion;

public class StringRecursion {
    public static String reverse(String s) {
        if (s == null || s.length() <= 1) return s;
        return reverse(s.substring(1)) + s.charAt(0);
    }
    public static boolean isPalindrome(String s) {
        if (s == null) return false;
        return isPalindromeHelper(s, 0, s.length() - 1);
    }
    private static boolean isPalindromeHelper(String s, int l, int r) {
        if (l >= r) return true;
        if (s.charAt(l) != s.charAt(r)) return false;
        return isPalindromeHelper(s, l + 1, r - 1);
    }
    public static String removeCharacter(String s, char c) {
        if (s == null || s.isEmpty()) return s;
        if (s.charAt(0) == c) return removeCharacter(s.substring(1), c);
        return s.charAt(0) + removeCharacter(s.substring(1), c);
    }
    public static int countOccurrences(String s, char c) {
        if (s == null || s.isEmpty()) return 0;
        return (s.charAt(0) == c ? 1 : 0) + countOccurrences(s.substring(1), c);
    }
}