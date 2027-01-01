package com.dsa.stage03.numbers;

public final class PalindromeNumber {
    private PalindromeNumber() {
    }

    public static boolean isPalindrome(int number) {
        if (number < 0) {
            return false;
        }
        if (number < 10) {
            return true;
        }
        if (number % 10 == 0) {
            return false;
        }
        long reversedHalf = 0;
        int remaining = number;
        while (remaining > reversedHalf) {
            reversedHalf = reversedHalf * 10 + remaining % 10;
            remaining /= 10;
        }
        return remaining == reversedHalf || remaining == reversedHalf / 10;
    }
}
