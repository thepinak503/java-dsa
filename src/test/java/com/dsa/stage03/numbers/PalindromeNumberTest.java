package com.dsa.stage03.numbers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;
import org.junit.jupiter.api.Test;

public class PalindromeNumberTest {

    @Test
    void recognizesPalindromes() {
        assertTrue(PalindromeNumber.isPalindrome(0));
        assertTrue(PalindromeNumber.isPalindrome(1));
        assertTrue(PalindromeNumber.isPalindrome(7));
        assertTrue(PalindromeNumber.isPalindrome(11));
        assertTrue(PalindromeNumber.isPalindrome(121));
        assertTrue(PalindromeNumber.isPalindrome(1221));
        assertTrue(PalindromeNumber.isPalindrome(12321));
        assertTrue(PalindromeNumber.isPalindrome(1001));
        assertTrue(PalindromeNumber.isPalindrome(1000000001));
        assertTrue(PalindromeNumber.isPalindrome(2147447412));
    }

    @Test
    void rejectsNonPalindromes() {
        assertFalse(PalindromeNumber.isPalindrome(10));
        assertFalse(PalindromeNumber.isPalindrome(12));
        assertFalse(PalindromeNumber.isPalindrome(123));
        assertFalse(PalindromeNumber.isPalindrome(1234));
        assertFalse(PalindromeNumber.isPalindrome(1000));
        assertFalse(PalindromeNumber.isPalindrome(2147483647));
        assertFalse(PalindromeNumber.isPalindrome(2147447411));
    }

    @Test
    void rejectsNegativeNumbers() {
        assertFalse(PalindromeNumber.isPalindrome(-1));
        assertFalse(PalindromeNumber.isPalindrome(-121));
        assertFalse(PalindromeNumber.isPalindrome(Integer.MIN_VALUE));
    }

    @Test
    void matchesStringComparisonOnRandomValues() {
        Random random = new Random(505L);
        for (int i = 0; i < 500; i++) {
            int value = random.nextInt(1000000);
            String text = Integer.toString(value);
            boolean expected = text.equals(new StringBuilder(text).reverse().toString());
            assertEquals(expected, PalindromeNumber.isPalindrome(value));
        }
    }
}
