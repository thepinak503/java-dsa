package com.dsa.stage01.patterns;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StarPatternsTest {
    @Test
    void rightTriangleGrowsByOneStarPerRow() {
        assertEquals("*", StarPatterns.rightTriangle(1));
        assertEquals("*\n**\n***", StarPatterns.rightTriangle(3));
        assertEquals("*\n**\n***\n****", StarPatterns.rightTriangle(4));
    }

    @Test
    void invertedTriangleShrinksByOneStarPerRow() {
        assertEquals("*", StarPatterns.invertedTriangle(1));
        assertEquals("***\n**\n*", StarPatterns.invertedTriangle(3));
        assertEquals("****\n***\n**\n*", StarPatterns.invertedTriangle(4));
    }

    @Test
    void pyramidCentersStarsWithLeadingSpaces() {
        assertEquals("*", StarPatterns.pyramid(1));
        assertEquals(" *\n***", StarPatterns.pyramid(2));
        assertEquals("  *\n ***\n*****", StarPatterns.pyramid(3));
    }

    @Test
    void diamondMirrorsPyramidAroundWidestRow() {
        assertEquals("*", StarPatterns.diamond(1));
        assertEquals(" *\n***\n *", StarPatterns.diamond(2));
        assertEquals("  *\n ***\n*****\n ***\n  *", StarPatterns.diamond(3));
    }

    @Test
    void allPatternsRejectNonPositiveRows() {
        assertThrows(IllegalArgumentException.class, () -> StarPatterns.rightTriangle(0));
        assertThrows(IllegalArgumentException.class, () -> StarPatterns.invertedTriangle(-1));
        assertThrows(IllegalArgumentException.class, () -> StarPatterns.pyramid(0));
        assertThrows(IllegalArgumentException.class, () -> StarPatterns.diamond(-2));
    }
}
