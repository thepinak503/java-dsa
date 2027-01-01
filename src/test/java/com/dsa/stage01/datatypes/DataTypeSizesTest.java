package com.dsa.stage01.datatypes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DataTypeSizesTest {
    @Test
    void primitiveConstantsHaveExpectedRanges() {
        assertEquals(8, DataTypeSizes.BYTE_BITS);
        assertEquals(16, DataTypeSizes.SHORT_BITS);
        assertEquals(32, DataTypeSizes.INT_BITS);
        assertEquals(64, DataTypeSizes.LONG_BITS);
        assertEquals(16, DataTypeSizes.CHAR_BITS);
        assertEquals(32, DataTypeSizes.FLOAT_BITS);
        assertEquals(64, DataTypeSizes.DOUBLE_BITS);
        assertEquals(-128, DataTypeSizes.BYTE_MIN);
        assertEquals(127, DataTypeSizes.BYTE_MAX);
        assertEquals(-32768, DataTypeSizes.SHORT_MIN);
        assertEquals(32767, DataTypeSizes.SHORT_MAX);
        assertEquals(Integer.MIN_VALUE, DataTypeSizes.INT_MIN);
        assertEquals(Integer.MAX_VALUE, DataTypeSizes.INT_MAX);
        assertEquals(Long.MIN_VALUE, DataTypeSizes.LONG_MIN);
        assertEquals(Long.MAX_VALUE, DataTypeSizes.LONG_MAX);
        assertEquals(0, DataTypeSizes.CHAR_MIN);
        assertEquals(65535, DataTypeSizes.CHAR_MAX);
    }

    @Test
    void bitsForReturnsWidthOfEachType() {
        assertEquals(8, DataTypeSizes.bitsFor("byte"));
        assertEquals(16, DataTypeSizes.bitsFor("short"));
        assertEquals(32, DataTypeSizes.bitsFor("int"));
        assertEquals(64, DataTypeSizes.bitsFor("long"));
        assertEquals(16, DataTypeSizes.bitsFor("char"));
        assertEquals(32, DataTypeSizes.bitsFor("float"));
        assertEquals(64, DataTypeSizes.bitsFor("double"));
    }

    @Test
    void bitsForIgnoresCaseAndSurroundingWhitespace() {
        assertEquals(32, DataTypeSizes.bitsFor("  INT  "));
        assertEquals(64, DataTypeSizes.bitsFor("Double"));
    }

    @Test
    void bitsForRejectsUnknownAndNullTypes() {
        assertThrows(IllegalArgumentException.class, () -> DataTypeSizes.bitsFor("string"));
        assertThrows(IllegalArgumentException.class, () -> DataTypeSizes.bitsFor("boolean"));
        assertThrows(IllegalArgumentException.class, () -> DataTypeSizes.bitsFor(""));
        assertThrows(IllegalArgumentException.class, () -> DataTypeSizes.bitsFor(null));
    }

    @Test
    void rangeDescriptionMatchesEachType() {
        assertEquals("byte: 8 bits, -128 to 127", DataTypeSizes.rangeDescription("byte"));
        assertEquals("short: 16 bits, -32768 to 32767", DataTypeSizes.rangeDescription("short"));
        assertEquals("int: 32 bits, -2147483648 to 2147483647", DataTypeSizes.rangeDescription("int"));
        assertEquals("long: 64 bits, -9223372036854775808 to 9223372036854775807",
                DataTypeSizes.rangeDescription("long"));
        assertEquals("char: 16 bits, 0 to 65535", DataTypeSizes.rangeDescription("char"));
        assertEquals("float: 32 bits, roughly +/-3.4E38", DataTypeSizes.rangeDescription("float"));
        assertEquals("double: 64 bits, roughly +/-1.8E308", DataTypeSizes.rangeDescription("double"));
    }

    @Test
    void rangeDescriptionRejectsUnknownAndNullTypes() {
        assertThrows(IllegalArgumentException.class, () -> DataTypeSizes.rangeDescription("number"));
        assertThrows(IllegalArgumentException.class, () -> DataTypeSizes.rangeDescription(null));
    }
}
