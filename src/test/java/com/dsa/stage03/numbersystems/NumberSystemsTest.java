package com.dsa.stage03.numbersystems;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;
import org.junit.jupiter.api.Test;

public class NumberSystemsTest {

    @Test
    void toBinaryHandlesKnownValues() {
        assertEquals("0", NumberSystems.toBinary(0));
        assertEquals("1", NumberSystems.toBinary(1));
        assertEquals("10", NumberSystems.toBinary(2));
        assertEquals("101", NumberSystems.toBinary(5));
        assertEquals("11111111", NumberSystems.toBinary(255));
        assertEquals("1000000000000000000000000000000", NumberSystems.toBinary(1 << 30));
        assertEquals("1111111111111111111111111111111", NumberSystems.toBinary(Integer.MAX_VALUE));
    }

    @Test
    void toBinaryRejectsNegativeInput() {
        assertThrows(IllegalArgumentException.class, () -> NumberSystems.toBinary(-1));
        assertThrows(IllegalArgumentException.class, () -> NumberSystems.toBinary(Integer.MIN_VALUE));
    }

    @Test
    void toBinaryMatchesIntegerToBinaryStringOnRandomValues() {
        Random random = new Random(101L);
        assertEquals(Integer.toBinaryString(Integer.MAX_VALUE), NumberSystems.toBinary(Integer.MAX_VALUE));
        for (int i = 0; i < 200; i++) {
            int value = random.nextInt(Integer.MAX_VALUE);
            assertEquals(Integer.toBinaryString(value), NumberSystems.toBinary(value));
        }
    }

    @Test
    void toHexHandlesKnownValues() {
        assertEquals("0", NumberSystems.toHex(0));
        assertEquals("F", NumberSystems.toHex(15));
        assertEquals("10", NumberSystems.toHex(16));
        assertEquals("FF", NumberSystems.toHex(255));
        assertEquals("BEE", NumberSystems.toHex(3054));
        assertEquals("7FFFFFFF", NumberSystems.toHex(Integer.MAX_VALUE));
    }

    @Test
    void toHexRejectsNegativeInput() {
        assertThrows(IllegalArgumentException.class, () -> NumberSystems.toHex(-1));
    }

    @Test
    void toHexMatchesIntegerToHexStringOnRandomValues() {
        Random random = new Random(202L);
        for (int i = 0; i < 200; i++) {
            int value = random.nextInt(Integer.MAX_VALUE);
            assertEquals(Integer.toHexString(value).toUpperCase(), NumberSystems.toHex(value));
        }
    }

    @Test
    void fromBinaryParsesValidStrings() {
        assertEquals(0, NumberSystems.fromBinary("0"));
        assertEquals(0, NumberSystems.fromBinary("0000"));
        assertEquals(1, NumberSystems.fromBinary("1"));
        assertEquals(10, NumberSystems.fromBinary("1010"));
        assertEquals(5, NumberSystems.fromBinary("000101"));
        assertEquals(Integer.MAX_VALUE, NumberSystems.fromBinary("1111111111111111111111111111111"));
    }

    @Test
    void fromBinaryHandlesRoundTrips() {
        Random random = new Random(303L);
        for (int i = 0; i < 200; i++) {
            int value = random.nextInt(Integer.MAX_VALUE);
            assertEquals(value, NumberSystems.fromBinary(NumberSystems.toBinary(value)));
        }
    }

    @Test
    void fromBinaryRejectsInvalidAndOverflowingInput() {
        assertThrows(IllegalArgumentException.class, () -> NumberSystems.fromBinary(null));
        assertThrows(IllegalArgumentException.class, () -> NumberSystems.fromBinary(""));
        assertThrows(IllegalArgumentException.class, () -> NumberSystems.fromBinary("102"));
        assertThrows(IllegalArgumentException.class, () -> NumberSystems.fromBinary("12"));
        assertThrows(IllegalArgumentException.class, () -> NumberSystems.fromBinary("-101"));
        assertThrows(IllegalArgumentException.class, () -> NumberSystems.fromBinary("10000000000000000000000000000000"));
    }

    @Test
    void addBinaryHandlesKnownValues() {
        assertEquals("0", NumberSystems.addBinary("0", "0"));
        assertEquals("1", NumberSystems.addBinary("0", "1"));
        assertEquals("10", NumberSystems.addBinary("1", "1"));
        assertEquals("11", NumberSystems.addBinary("10", "1"));
        assertEquals("10101", NumberSystems.addBinary("1010", "1011"));
        assertEquals("10000", NumberSystems.addBinary("1111", "1"));
        assertEquals("100000", NumberSystems.addBinary("11111", "1"));
        assertEquals("11", NumberSystems.addBinary("001", "0010"));
    }

    @Test
    void addBinaryMatchesNumericAdditionOnRandomValues() {
        Random random = new Random(404L);
        for (int i = 0; i < 200; i++) {
            int first = random.nextInt(1 << 20);
            int second = random.nextInt(1 << 20);
            String expected = Integer.toBinaryString(first + second);
            assertEquals(expected, NumberSystems.addBinary(NumberSystems.toBinary(first), NumberSystems.toBinary(second)));
        }
    }

    @Test
    void addBinaryRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> NumberSystems.addBinary(null, "1"));
        assertThrows(IllegalArgumentException.class, () -> NumberSystems.addBinary("1", null));
        assertThrows(IllegalArgumentException.class, () -> NumberSystems.addBinary("", "1"));
        assertThrows(IllegalArgumentException.class, () -> NumberSystems.addBinary("2", "1"));
        assertThrows(IllegalArgumentException.class, () -> NumberSystems.addBinary("1", "abc"));
    }
}
