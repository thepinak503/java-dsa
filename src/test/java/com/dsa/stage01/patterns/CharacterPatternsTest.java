package com.dsa.stage01.patterns;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CharacterPatternsTest {
    @Test
    void alphabetTriangleStartsEachRowAtA() {
        assertEquals("A", CharacterPatterns.alphabetTriangle(1));
        assertEquals("A\nA B\nA B C", CharacterPatterns.alphabetTriangle(3));
        assertEquals("A\nA B\nA B C\nA B C D", CharacterPatterns.alphabetTriangle(4));
    }

    @Test
    void alphabetTriangleSupportsFullAlphabet() {
        String result = CharacterPatterns.alphabetTriangle(26);
        String[] lines = result.split("\n");
        assertEquals(26, lines.length);
        assertTrue(lines[25].startsWith("A B C "));
        assertTrue(lines[25].endsWith("X Y Z"));
    }

    @Test
    void repeatedLetterTriangleRepeatsRowLetter() {
        assertEquals("A", CharacterPatterns.repeatedLetterTriangle(1));
        assertEquals("A\nB B\nC C C", CharacterPatterns.repeatedLetterTriangle(3));
        assertEquals("A\nB B\nC C C\nD D D D", CharacterPatterns.repeatedLetterTriangle(4));
    }

    @Test
    void repeatedLetterTriangleSupportsFullAlphabet() {
        String result = CharacterPatterns.repeatedLetterTriangle(26);
        String[] lines = result.split("\n");
        assertEquals(26, lines.length);
        assertEquals("Z Z Z Z Z Z Z Z Z Z Z Z Z Z Z Z Z Z Z Z Z Z Z Z Z Z", lines[25]);
    }

    @Test
    void characterPatternsRejectRowsOutsideOneToTwentySix() {
        assertThrows(IllegalArgumentException.class, () -> CharacterPatterns.alphabetTriangle(0));
        assertThrows(IllegalArgumentException.class, () -> CharacterPatterns.alphabetTriangle(27));
        assertThrows(IllegalArgumentException.class, () -> CharacterPatterns.repeatedLetterTriangle(-1));
        assertThrows(IllegalArgumentException.class,
                () -> CharacterPatterns.repeatedLetterTriangle(27));
    }
}
