package com.dsa.stage20.streams;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StreamCollectorsTest {

    @Test
    void groupWordsByLengthGroupsWordsPreservingOrder() {
        Map<Integer, List<String>> expected = Map.of(
                3, List.of("ant", "bee", "cat"),
                2, List.of("do"),
                1, List.of("e"));
        assertEquals(expected, StreamCollectors.groupWordsByLength(List.of("ant", "bee", "cat", "do", "e")));
    }

    @Test
    void groupWordsByLengthHandlesEmptyStringsEmptyListAndSingleWord() {
        assertEquals(Map.of(0, List.of(""), 1, List.of("a"), 2, List.of("bb")),
                StreamCollectors.groupWordsByLength(List.of("", "a", "bb")));
        assertEquals(Map.of(), StreamCollectors.groupWordsByLength(List.of()));
        assertEquals(Map.of(5, List.of("hello")), StreamCollectors.groupWordsByLength(List.of("hello")));
    }

    @Test
    void groupWordsByLengthRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> StreamCollectors.groupWordsByLength(null));
        assertThrows(IllegalArgumentException.class,
                () -> StreamCollectors.groupWordsByLength(Arrays.asList("a", null)));
    }

    @Test
    void partitionEvenOddSeparatesEvenAndOddIncludingNegativeValues() {
        Map<Boolean, List<Integer>> expected = Map.of(
                true, List.of(2, 4, -2, 0),
                false, List.of(1, 3, -3));
        assertEquals(expected, StreamCollectors.partitionEvenOdd(List.of(1, 2, 3, 4, -2, -3, 0)));
    }

    @Test
    void partitionEvenOddReturnsBothKeysForEmptyAndSingleElementLists() {
        Map<Boolean, List<Integer>> emptyExpected = Map.of(true, List.of(), false, List.of());
        assertEquals(emptyExpected, StreamCollectors.partitionEvenOdd(List.of()));
        assertEquals(Map.of(true, List.of(), false, List.of(5)),
                StreamCollectors.partitionEvenOdd(List.of(5)));
        assertEquals(Map.of(true, List.of(-8), false, List.of()),
                StreamCollectors.partitionEvenOdd(List.of(-8)));
    }

    @Test
    void partitionEvenOddRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> StreamCollectors.partitionEvenOdd(null));
        assertThrows(IllegalArgumentException.class,
                () -> StreamCollectors.partitionEvenOdd(Arrays.asList(1, null)));
    }

    @Test
    void countWordsByInitialCountsEachStartingCharacter() {
        Map<Character, Long> expected = Map.of('a', 3L, 'b', 2L);
        assertEquals(expected, StreamCollectors.countWordsByInitial(
                List.of("apple", "ant", "bat", "banana", "ant")));
    }

    @Test
    void countWordsByInitialHandlesEmptyAndSingleWordLists() {
        assertEquals(Map.of(), StreamCollectors.countWordsByInitial(List.of()));
        assertEquals(Map.of('z', 1L), StreamCollectors.countWordsByInitial(List.of("zebra")));
    }

    @Test
    void countWordsByInitialRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> StreamCollectors.countWordsByInitial(null));
        assertThrows(IllegalArgumentException.class,
                () -> StreamCollectors.countWordsByInitial(List.of("apple", "")));
        assertThrows(IllegalArgumentException.class,
                () -> StreamCollectors.countWordsByInitial(Arrays.asList("apple", null)));
    }

    @Test
    void joinWordsFormatsWithDelimiterAndBrackets() {
        assertEquals("[alpha, beta, gamma]",
                StreamCollectors.joinWords(List.of("alpha", "beta", "gamma"), ", "));
        assertEquals("[alpha]", StreamCollectors.joinWords(List.of("alpha"), ", "));
        assertEquals("[]", StreamCollectors.joinWords(List.of(), ", "));
        assertEquals("[ab]", StreamCollectors.joinWords(List.of("a", "b"), ""));
        assertEquals("[alpha beta]", StreamCollectors.joinWords(List.of("alpha", "beta"), " "));
    }

    @Test
    void joinWordsRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> StreamCollectors.joinWords(null, ", "));
        assertThrows(IllegalArgumentException.class, () -> StreamCollectors.joinWords(List.of("a"), null));
        assertThrows(IllegalArgumentException.class,
                () -> StreamCollectors.joinWords(Arrays.asList("a", null), ", "));
    }

    @Test
    void totalWordLengthSumsAllCharacters() {
        assertEquals(7, StreamCollectors.totalWordLength(List.of("hi", "there", "")));
        assertEquals(0, StreamCollectors.totalWordLength(List.of()));
        assertEquals(3, StreamCollectors.totalWordLength(List.of("abc")));
    }

    @Test
    void totalWordLengthRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> StreamCollectors.totalWordLength(null));
        assertThrows(IllegalArgumentException.class,
                () -> StreamCollectors.totalWordLength(Arrays.asList("a", null)));
    }

    @Test
    void countOccurrencesMergesDuplicateKeys() {
        Map<String, Integer> expected = Map.of("a", 3, "b", 2, "c", 1);
        assertEquals(expected, StreamCollectors.countOccurrences(
                List.of("a", "b", "a", "c", "b", "a")));
    }

    @Test
    void countOccurrencesHandlesEmptySingleAndEmptyStringKeys() {
        assertEquals(Map.of(), StreamCollectors.countOccurrences(List.of()));
        assertEquals(Map.of("x", 1), StreamCollectors.countOccurrences(List.of("x")));
        assertEquals(Map.of("", 2), StreamCollectors.countOccurrences(List.of("", "")));
    }

    @Test
    void countOccurrencesRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> StreamCollectors.countOccurrences(null));
        assertThrows(IllegalArgumentException.class,
                () -> StreamCollectors.countOccurrences(Arrays.asList("a", null)));
    }
}
