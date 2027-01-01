package com.dsa.stage04.arrays;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class FrequencyCounterTest {

    private final FrequencyCounter counter = new FrequencyCounter();

    @Test
    void frequencyMapCountsEachValueInFirstSeenOrder() {
        Map<Integer, Integer> frequencies = counter.frequencyMap(new int[]{4, 1, 4, 2, 1, 4});
        assertEquals(3, frequencies.size());
        assertEquals(3, frequencies.get(4));
        assertEquals(2, frequencies.get(1));
        assertEquals(1, frequencies.get(2));
        assertArrayEquals(new Integer[]{4, 1, 2}, frequencies.keySet().toArray(new Integer[0]));
    }

    @Test
    void frequencyMapHandlesEmptyNegativeAndSingleElementArrays() {
        assertTrue(counter.frequencyMap(new int[0]).isEmpty());
        Map<Integer, Integer> negative = counter.frequencyMap(new int[]{-5, -5, 0});
        assertEquals(2, negative.get(-5));
        assertEquals(1, negative.get(0));
        assertEquals(Map.of(7, 1), counter.frequencyMap(new int[]{7}));
    }

    @Test
    void maxFrequencyReturnsLargestCount() {
        assertEquals(3, counter.maxFrequency(new int[]{1, 2, 1, 3, 1, 2}));
        assertEquals(1, counter.maxFrequency(new int[]{1, 2, 3}));
        assertEquals(0, counter.maxFrequency(new int[0]));
        assertEquals(4, counter.maxFrequency(new int[]{-1, -1, -1, -1}));
    }

    @Test
    void allMethodsRejectNull() {
        assertThrows(IllegalArgumentException.class, () -> counter.frequencyMap(null));
        assertThrows(IllegalArgumentException.class, () -> counter.maxFrequency(null));
    }
}
