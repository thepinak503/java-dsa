package com.dsa.stage20.collections;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.ConcurrentModificationException;

import static org.junit.jupiter.api.Assertions.*;

public class FailFastDemoTest {

    @Test
    void removeDuringIterationThrowsWhenEarlierElementIsRemoved() {
        List<String> items = new ArrayList<>(List.of("alpha", "beta", "gamma"));
        assertThrows(ConcurrentModificationException.class,
                () -> FailFastDemo.removeDuringIteration(items, "alpha"));
    }

    @Test
    void removeDuringIterationDoesNotThrowWhenMiddleElementIsRemoved() {
        List<String> items = new ArrayList<>(List.of("alpha", "beta", "gamma"));
        assertDoesNotThrow(() -> FailFastDemo.removeDuringIteration(items, "beta"));
        assertEquals(List.of("alpha", "gamma"), items);
    }

    @Test
    void removeDuringIterationDoesNothingWhenTargetIsMissing() {
        List<String> items = new ArrayList<>(List.of("alpha", "beta"));
        assertDoesNotThrow(() -> FailFastDemo.removeDuringIteration(items, "missing"));
        assertEquals(List.of("alpha", "beta"), items);
    }

    @Test
    void removeDuringIterationHandlesEmptyList() {
        List<String> items = new ArrayList<>();
        assertDoesNotThrow(() -> FailFastDemo.removeDuringIteration(items, "alpha"));
        assertEquals(List.of(), items);
    }

    @Test
    void addDuringIterationThrowsWhenTargetIsFound() {
        List<String> items = new ArrayList<>(List.of("alpha", "beta"));
        assertThrows(ConcurrentModificationException.class,
                () -> FailFastDemo.addDuringIteration(items, "beta", "added"));
    }

    @Test
    void addDuringIterationDoesNothingWhenTargetMissing() {
        List<String> items = new ArrayList<>(List.of("alpha", "beta"));
        assertDoesNotThrow(() -> FailFastDemo.addDuringIteration(items, "missing", "added"));
        assertEquals(List.of("alpha", "beta"), items);
    }

    @Test
    void removeWithIteratorRemovesAllOccurrences() {
        List<String> items = new ArrayList<>(List.of("alpha", "beta", "alpha", "gamma"));
        List<String> result = FailFastDemo.removeWithIterator(items, "alpha");
        assertEquals(List.of("beta", "gamma"), result);
        assertEquals(List.of("alpha", "beta", "alpha", "gamma"), items);
    }

    @Test
    void removeWithIteratorHandlesEmptyListAndMissingTarget() {
        List<String> items = new ArrayList<>();
        assertEquals(List.of(), FailFastDemo.removeWithIterator(items, "alpha"));
        assertEquals(List.of("alpha", "beta"), FailFastDemo.removeWithIterator(new ArrayList<>(List.of("alpha", "beta")), "missing"));
    }

    @Test
    void removeAllWithRemoveIfRemovesAllOccurrences() {
        List<String> items = new ArrayList<>(List.of("alpha", "beta", "alpha", "gamma"));
        List<String> result = FailFastDemo.removeAllWithRemoveIf(items, "alpha");
        assertEquals(List.of("beta", "gamma"), result);
    }

    @Test
    void requiresNonNullList() {
        assertThrows(IllegalArgumentException.class, () -> FailFastDemo.removeDuringIteration(null, "alpha"));
        assertThrows(IllegalArgumentException.class, () -> FailFastDemo.addDuringIteration(null, "alpha", "added"));
        assertThrows(IllegalArgumentException.class, () -> FailFastDemo.removeWithIterator(null, "alpha"));
        assertThrows(IllegalArgumentException.class, () -> FailFastDemo.removeAllWithRemoveIf(null, "alpha"));
    }

    @Test
    void requiresNonNullTarget() {
        List<String> items = new ArrayList<>(List.of("alpha", "beta"));
        assertThrows(IllegalArgumentException.class, () -> FailFastDemo.removeDuringIteration(items, null));
        assertThrows(IllegalArgumentException.class, () -> FailFastDemo.addDuringIteration(items, null, "added"));
        assertThrows(IllegalArgumentException.class, () -> FailFastDemo.removeWithIterator(items, null));
        assertThrows(IllegalArgumentException.class, () -> FailFastDemo.removeAllWithRemoveIf(items, null));
    }

    @Test
    void addDuringIterationRequiresNonNullValueToAdd() {
        List<String> items = new ArrayList<>(List.of("alpha", "beta"));
        assertThrows(IllegalArgumentException.class, () -> FailFastDemo.addDuringIteration(items, "alpha", null));
    }
}