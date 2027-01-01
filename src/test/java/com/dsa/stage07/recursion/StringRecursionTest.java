package com.dsa.stage07.recursion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StringRecursionTest {
    @Test
    void reverseHandlesNullAndEmpty() {
        assertNull(StringRecursion.reverse(null));
        assertEquals("", StringRecursion.reverse(""));
        assertEquals("a", StringRecursion.reverse("a"));
    }
    @Test
    void reverseWorks() {
        assertEquals("olleh", StringRecursion.reverse("hello"));
        assertEquals("dcba", StringRecursion.reverse("abcd"));
    }
    @Test
    void isPalindromeDetectsPalindromes() {
        assertTrue(StringRecursion.isPalindrome("racecar"));
        assertTrue(StringRecursion.isPalindrome("a"));
        assertTrue(StringRecursion.isPalindrome("aa"));
        assertTrue(StringRecursion.isPalindrome("aba"));
    }
    @Test
    void isPalindromeDetectsNonPalindromes() {
        assertFalse(StringRecursion.isPalindrome("hello"));
        assertFalse(StringRecursion.isPalindrome("ab"));
        assertFalse(StringRecursion.isPalindrome(null));
    }
    @Test
    void removeCharacterRemovesAllOccurrences() {
        assertEquals("hello", StringRecursion.removeCharacter("hello", 'x'));
        assertEquals("heo", StringRecursion.removeCharacter("hello", 'l'));
        assertEquals("", StringRecursion.removeCharacter("aaa", 'a'));
    }
    @Test
    void countOccurrencesCountsCorrectly() {
        assertEquals(0, StringRecursion.countOccurrences("hello", 'x'));
        assertEquals(2, StringRecursion.countOccurrences("hello", 'l'));
        assertEquals(3, StringRecursion.countOccurrences("aaa", 'a'));
    }
}