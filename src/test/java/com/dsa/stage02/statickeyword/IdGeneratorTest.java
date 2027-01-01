package com.dsa.stage02.statickeyword;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class IdGeneratorTest {
    @BeforeEach
    void resetSharedCounter() {
        IdGenerator.resetCounter();
    }

    @Test
    void counterStartsAtZeroAndIncrementsPerInstance() {
        assertEquals(0, IdGenerator.getCreatedCount());
        IdGenerator first = new IdGenerator();
        IdGenerator second = new IdGenerator();
        assertEquals("ID-1", first.getId());
        assertEquals("ID-2", second.getId());
        assertEquals(2, IdGenerator.getCreatedCount());
    }

    @Test
    void previewDoesNotChangeCounter() {
        new IdGenerator();
        assertEquals("ID-2", IdGenerator.previewNextId());
        assertEquals("ID-2", IdGenerator.previewNextId());
        assertEquals(1, IdGenerator.getCreatedCount());
    }

    @Test
    void resetCounterRestoresNextIdButKeepsExistingInstances() {
        IdGenerator first = new IdGenerator();
        IdGenerator.resetCounter();
        assertEquals(0, IdGenerator.getCreatedCount());
        IdGenerator second = new IdGenerator();
        assertEquals("ID-1", first.getId());
        assertEquals("ID-1", second.getId());
    }

    @Test
    void formatIdValidatesAndFormats() {
        assertEquals("ID-7", IdGenerator.formatId(7));
        assertEquals("ID-1", IdGenerator.formatId(1));
        assertThrows(IllegalArgumentException.class, () -> IdGenerator.formatId(0));
        assertThrows(IllegalArgumentException.class, () -> IdGenerator.formatId(-3));
    }
}
