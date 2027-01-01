package com.dsa.stage20.streams;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StreamAdvancedTest {

    @Test
    void flattenCombinesNestedListsInOrder() {
        List<List<String>> nested = List.of(
                List.of("a", "b"),
                List.of(),
                List.of("c", "c"));
        assertEquals(List.of("a", "b", "c", "c"), StreamAdvanced.flatten(nested));
    }

    @Test
    void flattenHandlesEmptyAndSingleInnerLists() {
        assertEquals(List.of(), StreamAdvanced.flatten(List.<List<String>>of()));
        assertEquals(List.of(), StreamAdvanced.flatten(List.of(List.<String>of())));
        assertEquals(List.of("only"), StreamAdvanced.flatten(List.of(List.of("only"))));
    }

    @Test
    void flattenRejectsNullOuterOrInnerLists() {
        assertThrows(IllegalArgumentException.class, () -> StreamAdvanced.flatten(null));
        List<List<String>> withNull = Arrays.asList(List.of("a"), null);
        assertThrows(IllegalArgumentException.class, () -> StreamAdvanced.flatten(withNull));
    }

    @Test
    void productMultipliesAllElements() {
        assertEquals(24, StreamAdvanced.product(List.of(2, 3, 4)));
        assertEquals(7, StreamAdvanced.product(List.of(7)));
        assertEquals(-6, StreamAdvanced.product(List.of(-2, 3)));
        assertEquals(0, StreamAdvanced.product(List.of(2, 0, 5)));
        assertEquals(-1, StreamAdvanced.product(List.of(1, -1)));
    }

    @Test
    void productReturnsIdentityForEmptyList() {
        assertEquals(1, StreamAdvanced.product(List.of()));
    }

    @Test
    void productRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> StreamAdvanced.product(null));
        assertThrows(IllegalArgumentException.class,
                () -> StreamAdvanced.product(Arrays.asList(1, null, 2)));
    }

    @Test
    void firstEvenSquareReturnsFirstMatchIncludingNegativeEven() {
        assertEquals(Optional.of(4), StreamAdvanced.firstEvenSquare(List.of(3, 5, 2, 4)));
        assertEquals(Optional.of(16), StreamAdvanced.firstEvenSquare(List.of(-4, 2)));
        assertEquals(Optional.of(0), StreamAdvanced.firstEvenSquare(List.of(0, 2)));
        assertEquals(Optional.of(4), StreamAdvanced.firstEvenSquare(List.of(2)));
    }

    @Test
    void firstEvenSquareReturnsEmptyWhenNoEvenExists() {
        assertEquals(Optional.empty(), StreamAdvanced.firstEvenSquare(List.of(1, 3, 5)));
        assertEquals(Optional.empty(), StreamAdvanced.firstEvenSquare(List.of()));
    }

    @Test
    void firstEvenSquareRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> StreamAdvanced.firstEvenSquare(null));
        assertThrows(IllegalArgumentException.class,
                () -> StreamAdvanced.firstEvenSquare(Arrays.asList(2, null)));
    }

    @Test
    void sumOfEvenSquaresInHalfOpenRangeUsesExclusiveEnd() {
        assertEquals(20, StreamAdvanced.sumOfEvenSquaresInHalfOpenRange(1, 6));
        assertEquals(24, StreamAdvanced.sumOfEvenSquaresInHalfOpenRange(-4, 4));
        assertEquals(4, StreamAdvanced.sumOfEvenSquaresInHalfOpenRange(2, 3));
        assertEquals(0, StreamAdvanced.sumOfEvenSquaresInHalfOpenRange(3, 4));
        assertEquals(0, StreamAdvanced.sumOfEvenSquaresInHalfOpenRange(5, 5));
        assertEquals(0, StreamAdvanced.sumOfEvenSquaresInHalfOpenRange(0, 1));
    }

    @Test
    void sumOfEvenSquaresInHalfOpenRangeRejectsInvertedRange() {
        assertThrows(IllegalArgumentException.class,
                () -> StreamAdvanced.sumOfEvenSquaresInHalfOpenRange(6, 1));
    }

    @Test
    void squaresInClosedRangeIncludesBothEndpoints() {
        assertEquals(List.of(1, 4, 9, 16), StreamAdvanced.squaresInClosedRange(1, 4));
        assertEquals(List.of(4), StreamAdvanced.squaresInClosedRange(2, 2));
        assertEquals(List.of(4, 1, 0, 1), StreamAdvanced.squaresInClosedRange(-2, 1));
    }

    @Test
    void squaresInClosedRangeRejectsInvertedRange() {
        assertThrows(IllegalArgumentException.class, () -> StreamAdvanced.squaresInClosedRange(5, 4));
    }

    @Test
    void sumOfSquaresParallelMatchesClosedFormForAssociativeReduction() {
        assertEquals(0L, StreamAdvanced.sumOfSquaresParallel(0));
        assertEquals(1L, StreamAdvanced.sumOfSquaresParallel(1));
        assertEquals(385L, StreamAdvanced.sumOfSquaresParallel(10));
        assertEquals(338350L, StreamAdvanced.sumOfSquaresParallel(100));
        assertEquals(333338333350000L, StreamAdvanced.sumOfSquaresParallel(100000));
    }

    @Test
    void sumOfSquaresParallelRejectsNegativeCount() {
        assertThrows(IllegalArgumentException.class, () -> StreamAdvanced.sumOfSquaresParallel(-1));
    }
}
