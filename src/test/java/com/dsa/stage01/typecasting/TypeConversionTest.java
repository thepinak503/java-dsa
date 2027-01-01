package com.dsa.stage01.typecasting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TypeConversionTest {
    @Test
    void wideningConversionsPreserveValue() {
        assertEquals(5.0, TypeConversion.widenIntToDouble(5), 0.0);
        assertEquals(-42.0, TypeConversion.widenIntToDouble(-42), 0.0);
        assertEquals(Integer.MAX_VALUE, TypeConversion.widenIntToLong(Integer.MAX_VALUE));
        assertEquals(Integer.MIN_VALUE, TypeConversion.widenIntToLong(Integer.MIN_VALUE));
        assertEquals(1.5, TypeConversion.widenFloatToDouble(1.5f), 0.0);
    }

    @Test
    void narrowingToByteWrapsAround() {
        assertEquals(127, TypeConversion.narrowIntToByte(127));
        assertEquals(-128, TypeConversion.narrowIntToByte(128));
        assertEquals(-126, TypeConversion.narrowIntToByte(130));
        assertEquals(-1, TypeConversion.narrowIntToByte(255));
        assertEquals(0, TypeConversion.narrowIntToByte(256));
        assertEquals(127, TypeConversion.narrowIntToByte(-129));
        assertEquals(-128, TypeConversion.narrowIntToByte(-128));
    }

    @Test
    void narrowingToCharUsesSixteenBits() {
        assertEquals('A', TypeConversion.narrowIntToChar(65));
        assertEquals('\u0000', TypeConversion.narrowIntToChar(0));
        assertEquals('\uFFFF', TypeConversion.narrowIntToChar(65535));
        assertEquals('A', TypeConversion.narrowIntToChar(65601));
    }

    @Test
    void truncatingDoubleDropsFractionalPart() {
        assertEquals(9, TypeConversion.truncateDoubleToInt(9.99));
        assertEquals(-9, TypeConversion.truncateDoubleToInt(-9.99));
        assertEquals(0, TypeConversion.truncateDoubleToInt(0.0));
        assertEquals(100, TypeConversion.truncateDoubleToInt(100.5));
    }

    @Test
    void parseIntegerReadsTrimmedDecimalText() {
        assertEquals(42, TypeConversion.parseInteger("42"));
        assertEquals(-17, TypeConversion.parseInteger("  -17 "));
        assertEquals(0, TypeConversion.parseInteger("0"));
    }

    @Test
    void parseIntegerRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> TypeConversion.parseInteger(null));
        assertThrows(IllegalArgumentException.class, () -> TypeConversion.parseInteger(""));
        assertThrows(IllegalArgumentException.class, () -> TypeConversion.parseInteger("   "));
        assertThrows(IllegalArgumentException.class, () -> TypeConversion.parseInteger("abc"));
        assertThrows(IllegalArgumentException.class, () -> TypeConversion.parseInteger("3.5"));
        assertThrows(IllegalArgumentException.class, () -> TypeConversion.parseInteger("999999999999"));
    }

    @Test
    void parseDecimalReadsTrimmedText() {
        assertEquals(2.5, TypeConversion.parseDecimal(" 2.5 "), 0.0);
        assertEquals(-0.25, TypeConversion.parseDecimal("-0.25"), 0.0);
        assertEquals(10.0, TypeConversion.parseDecimal("10"), 0.0);
    }

    @Test
    void parseDecimalRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> TypeConversion.parseDecimal(null));
        assertThrows(IllegalArgumentException.class, () -> TypeConversion.parseDecimal(" "));
        assertThrows(IllegalArgumentException.class, () -> TypeConversion.parseDecimal("two"));
    }

    @Test
    void firstCharCodeReturnsLeadingCharacterCode() {
        assertEquals(65, TypeConversion.firstCharCode("A"));
        assertEquals(97, TypeConversion.firstCharCode("apple"));
        assertEquals(48, TypeConversion.firstCharCode("0"));
        assertThrows(IllegalArgumentException.class, () -> TypeConversion.firstCharCode(""));
        assertThrows(IllegalArgumentException.class, () -> TypeConversion.firstCharCode(null));
    }

    @Test
    void charFromCodeValidatesRange() {
        assertEquals('A', TypeConversion.charFromCode(65));
        assertEquals('\u0000', TypeConversion.charFromCode(0));
        assertEquals('\uFFFF', TypeConversion.charFromCode(65535));
        assertThrows(IllegalArgumentException.class, () -> TypeConversion.charFromCode(-1));
        assertThrows(IllegalArgumentException.class, () -> TypeConversion.charFromCode(65536));
    }
}
