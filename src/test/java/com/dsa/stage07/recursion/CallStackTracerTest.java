package com.dsa.stage07.recursion;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CallStackTracerTest {
    @Test
    void traceShowsCallStack() {
        List<String> trace = CallStackTracer.factorialTrace(3);
        assertEquals(List.of("fact(3)", "fact(2)", "fact(1)"), trace);
    }
    @Test
    void traceForFiveHasFiveEntries() {
        List<String> trace = CallStackTracer.factorialTrace(5);
        assertEquals(5, trace.size());
        assertEquals("fact(5)", trace.get(0));
        assertEquals("fact(1)", trace.get(4));
    }
}