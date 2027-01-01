package com.dsa.stage04.arrays;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class DifferenceArrayTest {

    private final DifferenceArray differenceArray = new DifferenceArray();

    @Test
    void appliesSingleAndOverlappingUpdates() {
        int[] base = {1, 2, 3, 4, 5};
        int[][] updates = {{1, 3, 10}, {0, 2, -2}};
        int[] result = differenceArray.rangeAddUpdates(base, updates);
        assertArrayEquals(new int[]{-1, 10, 11, 14, 5}, result);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, base);
    }

    @Test
    void worksFromZeroArrayForRangeFillQueries() {
        int[] result = differenceArray.rangeAddUpdates(new int[5], new int[][]{{0, 4, 3}, {1, 2, 5}, {3, 3, -1}});
        assertArrayEquals(new int[]{3, 8, 8, 2, 3}, result);
    }

    @Test
    void handlesNoUpdatesEmptyBaseSingleElementAndDuplicates() {
        assertArrayEquals(new int[]{4, -2, 4}, differenceArray.rangeAddUpdates(new int[]{4, -2, 4}, new int[0][]));
        assertArrayEquals(new int[0], differenceArray.rangeAddUpdates(new int[0], new int[0][]));
        assertArrayEquals(new int[]{6}, differenceArray.rangeAddUpdates(new int[]{1}, new int[][]{{0, 0, 5}}));
        assertArrayEquals(new int[]{0, 0, 0}, differenceArray.rangeAddUpdates(new int[]{2, 2, 2}, new int[][]{{0, 2, -2}}));
    }

    @Test
    void rejectsInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> differenceArray.rangeAddUpdates(null, new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> differenceArray.rangeAddUpdates(new int[]{1}, null));
        assertThrows(IllegalArgumentException.class, () -> differenceArray.rangeAddUpdates(new int[]{1, 2}, new int[][]{{0, 1}}));
        assertThrows(IllegalArgumentException.class, () -> differenceArray.rangeAddUpdates(new int[]{1, 2}, new int[][]{{0, 1, 2, 3}}));
        assertThrows(IllegalArgumentException.class, () -> differenceArray.rangeAddUpdates(new int[]{1, 2}, new int[][]{{-1, 1, 1}}));
        assertThrows(IllegalArgumentException.class, () -> differenceArray.rangeAddUpdates(new int[]{1, 2}, new int[][]{{0, 2, 1}}));
        assertThrows(IllegalArgumentException.class, () -> differenceArray.rangeAddUpdates(new int[]{1, 2}, new int[][]{{2, 1, 1}}));
        assertThrows(IllegalArgumentException.class, () -> differenceArray.rangeAddUpdates(new int[]{1, 2}, new int[][]{{0, 0, 1}, null}));
    }

    @Test
    void seededRandomComparisonWithBruteForceUpdates() {
        Random random = new Random(99L);
        for (int trial = 0; trial < 100; trial++) {
            int n = 1 + random.nextInt(12);
            int[] base = new int[n];
            for (int i = 0; i < n; i++) {
                base[i] = random.nextInt(21) - 10;
            }
            int updateCount = random.nextInt(8);
            int[][] updates = new int[updateCount][3];
            int[] brute = new int[n];
            for (int i = 0; i < n; i++) {
                brute[i] = base[i];
            }
            for (int u = 0; u < updateCount; u++) {
                int left = random.nextInt(n);
                int right = left + random.nextInt(n - left);
                int delta = random.nextInt(11) - 5;
                updates[u][0] = left;
                updates[u][1] = right;
                updates[u][2] = delta;
                for (int i = left; i <= right; i++) {
                    brute[i] += delta;
                }
            }
            assertArrayEquals(brute, differenceArray.rangeAddUpdates(base, updates));
        }
    }
}
