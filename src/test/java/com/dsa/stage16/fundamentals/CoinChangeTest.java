package com.dsa.stage16.fundamentals;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class CoinChangeTest {
    @Test
    void minCoinsHandlesKnownValues() {
        assertEquals(3, CoinChange.minCoins(new int[]{1, 2, 5}, 11));
        assertEquals(-1, CoinChange.minCoins(new int[]{2}, 3));
        assertEquals(0, CoinChange.minCoins(new int[]{1, 2, 5}, 0));
        assertEquals(1, CoinChange.minCoins(new int[]{1}, 1));
    }
    @Test
    void countWaysHandlesKnownValues() {
        assertEquals(4, CoinChange.countWays(new int[]{1, 2, 5}, 5));
        assertEquals(0, CoinChange.countWays(new int[]{2}, 3));
        assertEquals(1, CoinChange.countWays(new int[]{1, 2, 5}, 0));
    }
    @Test
    void minCoinsMatchesBruteOnSmallInputs() {
        Random rand = new Random(456);
        for (int i = 0; i < 50; i++) {
            int[] coins = new int[rand.nextInt(4) + 1];
            for (int j = 0; j < coins.length; j++) coins[j] = rand.nextInt(5) + 1;
            int amount = rand.nextInt(15);
            assertEquals(CoinChange.minCoinsBrute(coins, amount), CoinChange.minCoins(coins, amount));
        }
    }
}