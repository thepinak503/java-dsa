package com.dsa.stage04.arrays;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DuplicateDetectionTest {

    private final DuplicateDetection detection = new DuplicateDetection();

    @Test
    void containsDuplicateDetectsPresenceOfRepeats() {
        assertTrue(detection.containsDuplicate(new int[]{1, 2, 3, 2}));
        assertFalse(detection.containsDuplicate(new int[]{1, 2, 3, 4}));
        assertTrue(detection.containsDuplicate(new int[]{-1, 0, -1}));
        assertFalse(detection.containsDuplicate(new int[0]));
        assertFalse(detection.containsDuplicate(new int[]{9}));
        assertTrue(detection.containsDuplicate(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE}));
    }

    @Test
    void firstDuplicateReturnsFirstValueThatRepeats() {
        assertEquals(2, detection.firstDuplicate(new int[]{5, 2, 8, 2, 5}));
        assertEquals(4, detection.firstDuplicate(new int[]{1, 2, 3, 4, 4, 1}));
        assertEquals(-1, detection.firstDuplicate(new int[]{1, 2, 3}));
        assertEquals(-1, detection.firstDuplicate(new int[0]));
        assertEquals(-7, detection.firstDuplicate(new int[]{-7, 0, 3, -7}));
    }

    @Test
    void findAllDuplicatesReturnsEachRepeatedValueOnceInAscendingOrder() {
        assertEquals(List.of(2, 5), detection.findAllDuplicates(new int[]{5, 2, 8, 2, 5, 5}));
        assertTrue(detection.findAllDuplicates(new int[]{1, 2, 3}).isEmpty());
        assertTrue(detection.findAllDuplicates(new int[0]).isEmpty());
        assertEquals(List.of(-3, 1), detection.findAllDuplicates(new int[]{1, -3, 1, -3, 4}));
        assertEquals(List.of(9), detection.findAllDuplicates(new int[]{9, 9, 9}));
    }

    @Test
    void allMethodsRejectNull() {
        assertThrows(IllegalArgumentException.class, () -> detection.containsDuplicate(null));
        assertThrows(IllegalArgumentException.class, () -> detection.firstDuplicate(null));
        assertThrows(IllegalArgumentException.class, () -> detection.findAllDuplicates(null));
    }
}
