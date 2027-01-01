package com.dsa.stage06.searching;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BinarySearchOnAnswerTest {

    @Test
    void sqrtFloorMatchesKnownValues() {
        assertEquals(0, BinarySearchOnAnswer.sqrtFloor(0));
        assertEquals(1, BinarySearchOnAnswer.sqrtFloor(1));
        assertEquals(1, BinarySearchOnAnswer.sqrtFloor(2));
        assertEquals(1, BinarySearchOnAnswer.sqrtFloor(3));
        assertEquals(2, BinarySearchOnAnswer.sqrtFloor(4));
        assertEquals(2, BinarySearchOnAnswer.sqrtFloor(8));
        assertEquals(3, BinarySearchOnAnswer.sqrtFloor(9));
        assertEquals(3, BinarySearchOnAnswer.sqrtFloor(15));
        assertEquals(4, BinarySearchOnAnswer.sqrtFloor(16));
        assertEquals(46340, BinarySearchOnAnswer.sqrtFloor(Integer.MAX_VALUE));
    }

    @Test
    void minEatingSpeedMatchesKnownValues() {
        assertEquals(4, BinarySearchOnAnswer.minEatingSpeed(new int[]{3, 6, 7, 11}, 8));
        assertEquals(30, BinarySearchOnAnswer.minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5));
        assertEquals(23, BinarySearchOnAnswer.minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 6));
        assertEquals(1, BinarySearchOnAnswer.minEatingSpeed(new int[]{1, 1, 1}, 100));
        assertEquals(5, BinarySearchOnAnswer.minEatingSpeed(new int[]{5}, 1));
        assertEquals(3, BinarySearchOnAnswer.minEatingSpeed(new int[]{3, 3, 3}, 3));
        assertEquals(1, BinarySearchOnAnswer.minEatingSpeed(new int[]{2, 2, 2}, 6));
    }

    @Test
    void minCapacityToShipMatchesKnownValues() {
        int[] weights = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        assertEquals(15, BinarySearchOnAnswer.minCapacityToShip(weights, 5));
        assertEquals(55, BinarySearchOnAnswer.minCapacityToShip(weights, 1));
        assertEquals(10, BinarySearchOnAnswer.minCapacityToShip(weights, 10));
        assertEquals(10, BinarySearchOnAnswer.minCapacityToShip(weights, 20));
        assertEquals(6, BinarySearchOnAnswer.minCapacityToShip(new int[]{3, 2, 2, 4, 1, 4}, 3));
        assertEquals(7, BinarySearchOnAnswer.minCapacityToShip(new int[]{7}, 1));
    }

    @Test
    void invalidInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> BinarySearchOnAnswer.sqrtFloor(-1));
        assertThrows(IllegalArgumentException.class, () -> BinarySearchOnAnswer.sqrtFloor(Integer.MIN_VALUE));
        assertThrows(IllegalArgumentException.class, () -> BinarySearchOnAnswer.minEatingSpeed(null, 5));
        assertThrows(IllegalArgumentException.class, () -> BinarySearchOnAnswer.minEatingSpeed(new int[0], 5));
        assertThrows(IllegalArgumentException.class, () -> BinarySearchOnAnswer.minEatingSpeed(new int[]{1, 0}, 2));
        assertThrows(IllegalArgumentException.class, () -> BinarySearchOnAnswer.minEatingSpeed(new int[]{-2, 3}, 2));
        assertThrows(IllegalArgumentException.class, () -> BinarySearchOnAnswer.minEatingSpeed(new int[]{1, 2}, 1));
        assertThrows(IllegalArgumentException.class, () -> BinarySearchOnAnswer.minCapacityToShip(null, 2));
        assertThrows(IllegalArgumentException.class, () -> BinarySearchOnAnswer.minCapacityToShip(new int[0], 2));
        assertThrows(IllegalArgumentException.class, () -> BinarySearchOnAnswer.minCapacityToShip(new int[]{1, 0}, 2));
        assertThrows(IllegalArgumentException.class, () -> BinarySearchOnAnswer.minCapacityToShip(new int[]{1, 2}, 0));
    }

    @Test
    void answersAgreeWithBruteForceOnSeededRandomInputs() {
        Random random = new Random(707L);
        for (int trial = 0; trial < 120; trial++) {
            int n = 1 + random.nextInt(10);
            int[] piles = new int[n];
            for (int i = 0; i < n; i++) {
                piles[i] = 1 + random.nextInt(30);
            }
            int hours = n + random.nextInt(25);
            assertEquals(
                    bruteMinEatingSpeed(piles, hours),
                    BinarySearchOnAnswer.minEatingSpeed(piles, hours)
            );
            int[] weights = new int[n];
            for (int i = 0; i < n; i++) {
                weights[i] = 1 + random.nextInt(20);
            }
            int days = 1 + random.nextInt(n + 3);
            assertEquals(
                    bruteMinCapacity(weights, days),
                    BinarySearchOnAnswer.minCapacityToShip(weights, days)
            );
            int value = random.nextInt(1_000_000);
            assertEquals(bruteSqrtFloor(value), BinarySearchOnAnswer.sqrtFloor(value));
        }
    }

    private static int bruteMinEatingSpeed(int[] piles, int hours) {
        int maxPile = 0;
        for (int pile : piles) {
            maxPile = Math.max(maxPile, pile);
        }
        for (int speed = 1; speed <= maxPile; speed++) {
            int elapsed = 0;
            for (int pile : piles) {
                elapsed += (pile - 1) / speed + 1;
            }
            if (elapsed <= hours) {
                return speed;
            }
        }
        return maxPile;
    }

    private static int bruteMinCapacity(int[] weights, int days) {
        int maxWeight = 0;
        int total = 0;
        for (int weight : weights) {
            maxWeight = Math.max(maxWeight, weight);
            total += weight;
        }
        for (int capacity = maxWeight; capacity <= total; capacity++) {
            int usedDays = 1;
            int load = 0;
            for (int weight : weights) {
                if (load + weight > capacity) {
                    usedDays++;
                    load = weight;
                } else {
                    load += weight;
                }
            }
            if (usedDays <= days) {
                return capacity;
            }
        }
        return total;
    }

    private static int bruteSqrtFloor(int n) {
        int root = 0;
        while ((long) (root + 1) * (root + 1) <= n) {
            root++;
        }
        return root;
    }
}
