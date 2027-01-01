package com.dsa.stage16.fundamentals;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DecodeWaysTest {
    @Test
    void numDecodingsHandlesKnownValues() {
        assertEquals(2, DecodeWays.numDecodings("12"));
        assertEquals(3, DecodeWays.numDecodings("226"));
        assertEquals(0, DecodeWays.numDecodings("06"));
        assertEquals(0, DecodeWays.numDecodings("0"));
        assertEquals(1, DecodeWays.numDecodings("1"));
        assertEquals(3, DecodeWays.numDecodings("111"));
    }
    @Test
    void numDecodingsHandlesEdgeCases() {
        assertEquals(0, DecodeWays.numDecodings(null));
        assertEquals(0, DecodeWays.numDecodings(""));
        assertEquals(1, DecodeWays.numDecodings("10"));
        assertEquals(1, DecodeWays.numDecodings("20"));
        assertEquals(1, DecodeWays.numDecodings("101"));
    }
}