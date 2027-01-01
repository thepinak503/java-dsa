package com.dsa.stage20.streams;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StreamBasicsTest {

    @Test
    void evenSquaresSortedDistinctFiltersMapsSortsAndRemovesDuplicates() {
        List<Integer> input = List.of(5, 2, -2, 4, 2, 3, 0);
        assertEquals(List.of(0, 4, 16), StreamBasics.evenSquaresSortedDistinct(input, 10));
    }

    @Test
    void evenSquaresSortedDistinctRespectsLimit() {
        List<Integer> input = List.of(5, 2, -2, 4, 2, 3, 0);
        assertEquals(List.of(0, 4), StreamBasics.evenSquaresSortedDistinct(input, 2));
        assertEquals(List.of(), StreamBasics.evenSquaresSortedDistinct(input, 0));
    }

    @Test
    void evenSquaresSortedDistinctHandlesEmptySingleAndNoMatches() {
        assertEquals(List.of(), StreamBasics.evenSquaresSortedDistinct(List.of(), 5));
        assertEquals(List.of(4), StreamBasics.evenSquaresSortedDistinct(List.of(2), 5));
        assertEquals(List.of(), StreamBasics.evenSquaresSortedDistinct(List.of(3), 5));
        assertEquals(List.of(16), StreamBasics.evenSquaresSortedDistinct(List.of(-4, 4, 4), 5));
    }

    @Test
    void evenSquaresSortedDistinctRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class,
                () -> StreamBasics.evenSquaresSortedDistinct(List.of(1, 2), -1));
        assertThrows(IllegalArgumentException.class,
                () -> StreamBasics.evenSquaresSortedDistinct(null, 1));
        assertThrows(IllegalArgumentException.class,
                () -> StreamBasics.evenSquaresSortedDistinct(Arrays.asList(1, null, 2), 1));
    }

    @Test
    void normalizedWordsTrimsLowercasesDeduplicatesAndSorts() {
        List<String> input = List.of("  Banana ", "apple", "APPLE", "", "   ", "Cherry");
        assertEquals(List.of("apple", "banana", "cherry"), StreamBasics.normalizedWords(input, 0));
    }

    @Test
    void normalizedWordsRespectsSkipAndBoundaries() {
        List<String> input = List.of("  Banana ", "apple", "APPLE", "", "   ", "Cherry");
        assertEquals(List.of("banana", "cherry"), StreamBasics.normalizedWords(input, 1));
        assertEquals(List.of(), StreamBasics.normalizedWords(input, 3));
        assertEquals(List.of(), StreamBasics.normalizedWords(input, 100));
        assertEquals(List.of(), StreamBasics.normalizedWords(List.of("   "), 0));
        assertEquals(List.of(), StreamBasics.normalizedWords(List.of(), 0));
        assertEquals(List.of("only"), StreamBasics.normalizedWords(List.of(" ONLY "), 0));
    }

    @Test
    void normalizedWordsRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class,
                () -> StreamBasics.normalizedWords(List.of("a"), -1));
        assertThrows(IllegalArgumentException.class,
                () -> StreamBasics.normalizedWords(null, 0));
        assertThrows(IllegalArgumentException.class,
                () -> StreamBasics.normalizedWords(Arrays.asList("a", null), 0));
    }

    @Test
    void skipAndLimitHandlesNormalAndBoundaryCases() {
        List<String> input = List.of("a", "b", "a", "c");
        assertEquals(List.of("b", "a"), StreamBasics.skipAndLimit(input, 1, 2));
        assertEquals(List.of(), StreamBasics.skipAndLimit(input, 0, 0));
        assertEquals(List.of("c"), StreamBasics.skipAndLimit(input, 3, 10));
        assertEquals(List.of(), StreamBasics.skipAndLimit(input, 4, 2));
        assertEquals(List.of(), StreamBasics.skipAndLimit(input, 99, 2));
        assertEquals(List.of(), StreamBasics.skipAndLimit(List.of(), 0, 5));
        assertEquals(List.of("x"), StreamBasics.skipAndLimit(List.of("x"), 0, 1));
    }

    @Test
    void skipAndLimitRejectsInvalidInput() {
        List<String> input = List.of("a", "b");
        assertThrows(IllegalArgumentException.class, () -> StreamBasics.skipAndLimit(input, -1, 1));
        assertThrows(IllegalArgumentException.class, () -> StreamBasics.skipAndLimit(input, 1, -1));
        assertThrows(IllegalArgumentException.class, () -> StreamBasics.skipAndLimit(null, 0, 1));
        assertThrows(IllegalArgumentException.class,
                () -> StreamBasics.skipAndLimit(Arrays.asList("a", null), 0, 2));
    }
}
