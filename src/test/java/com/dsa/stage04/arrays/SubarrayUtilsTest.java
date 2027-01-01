package com.dsa.stage04.arrays;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SubarrayUtilsTest {

    private final SubarrayUtils utils = new SubarrayUtils();

    @Test
    void countSubarraysUsesClosedFormAndHandlesBoundaries() {
        assertEquals(0L, utils.countSubarrays(0));
        assertEquals(1L, utils.countSubarrays(1));
        assertEquals(6L, utils.countSubarrays(3));
        assertEquals(55L, utils.countSubarrays(10));
    }

    @Test
    void countSubarraysRejectsNegativeLength() {
        assertThrows(IllegalArgumentException.class, () -> utils.countSubarrays(-1));
    }

    @Test
    void generateAllSubarraysProducesContiguousSlicesInOrder() {
        List<int[]> subarrays = utils.generateAllSubarrays(new int[]{1, 2, 3});
        assertEquals(6, subarrays.size());
        assertArrayEquals(new int[]{1}, subarrays.get(0));
        assertArrayEquals(new int[]{1, 2}, subarrays.get(1));
        assertArrayEquals(new int[]{1, 2, 3}, subarrays.get(2));
        assertArrayEquals(new int[]{2}, subarrays.get(3));
        assertArrayEquals(new int[]{2, 3}, subarrays.get(4));
        assertArrayEquals(new int[]{3}, subarrays.get(5));
    }

    @Test
    void generateAllSubarraysHandlesEmptySingleAndNegativeValues() {
        assertTrue(utils.generateAllSubarrays(new int[0]).isEmpty());
        List<int[]> single = utils.generateAllSubarrays(new int[]{-4});
        assertEquals(1, single.size());
        assertArrayEquals(new int[]{-4}, single.get(0));
        List<int[]> negatives = utils.generateAllSubarrays(new int[]{-1, 0});
        assertEquals(3, negatives.size());
        assertArrayEquals(new int[]{-1, 0}, negatives.get(1));
    }

    @Test
    void generateAllSubarraysRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> utils.generateAllSubarrays(null));
    }

    @Test
    void sumBruteAddsValuesInInclusiveRange() {
        int[] arr = {2, -1, 5, 3};
        assertEquals(9L, utils.sumBrute(arr, 0, 3));
        assertEquals(4L, utils.sumBrute(arr, 1, 2));
        assertEquals(-1L, utils.sumBrute(arr, 1, 1));
        assertEquals(8L, utils.sumBrute(arr, 2, 3));
    }

    @Test
    void sumBruteRejectsInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> utils.sumBrute(null, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> utils.sumBrute(new int[]{1, 2}, -1, 1));
        assertThrows(IllegalArgumentException.class, () -> utils.sumBrute(new int[]{1, 2}, 1, 0));
        assertThrows(IllegalArgumentException.class, () -> utils.sumBrute(new int[]{1, 2}, 0, 2));
        assertThrows(IllegalArgumentException.class, () -> utils.sumBrute(new int[0], 0, 0));
    }
}
