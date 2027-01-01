package com.dsa.stage01.conditionals;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GradeClassifierTest {
    @Test
    void classifyReturnsExpectedLetterForBoundaryScores() {
        assertEquals('A', GradeClassifier.classify(100));
        assertEquals('A', GradeClassifier.classify(90));
        assertEquals('B', GradeClassifier.classify(89));
        assertEquals('B', GradeClassifier.classify(80));
        assertEquals('C', GradeClassifier.classify(79));
        assertEquals('C', GradeClassifier.classify(70));
        assertEquals('D', GradeClassifier.classify(69));
        assertEquals('D', GradeClassifier.classify(60));
        assertEquals('F', GradeClassifier.classify(59));
        assertEquals('F', GradeClassifier.classify(0));
    }

    @Test
    void classifyRejectsScoresOutsideZeroToHundred() {
        assertThrows(IllegalArgumentException.class, () -> GradeClassifier.classify(-1));
        assertThrows(IllegalArgumentException.class, () -> GradeClassifier.classify(101));
    }

    @Test
    void isPassingUsesSixtyAsBoundary() {
        assertTrue(GradeClassifier.isPassing(60));
        assertTrue(GradeClassifier.isPassing(100));
        assertFalse(GradeClassifier.isPassing(59));
        assertFalse(GradeClassifier.isPassing(0));
    }

    @Test
    void isPassingRejectsInvalidScores() {
        assertThrows(IllegalArgumentException.class, () -> GradeClassifier.isPassing(-5));
        assertThrows(IllegalArgumentException.class, () -> GradeClassifier.isPassing(150));
    }

    @Test
    void feedbackMapsEachLetterToMessage() {
        assertEquals("Excellent", GradeClassifier.feedback(95));
        assertEquals("Good", GradeClassifier.feedback(85));
        assertEquals("Good", GradeClassifier.feedback(72));
        assertEquals("Needs improvement", GradeClassifier.feedback(65));
        assertEquals("Fail", GradeClassifier.feedback(30));
    }

    @Test
    void feedbackRejectsInvalidScores() {
        assertThrows(IllegalArgumentException.class, () -> GradeClassifier.feedback(-1));
        assertThrows(IllegalArgumentException.class, () -> GradeClassifier.feedback(101));
    }
}
