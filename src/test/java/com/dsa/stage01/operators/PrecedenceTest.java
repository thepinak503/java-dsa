package com.dsa.stage01.operators;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PrecedenceTest {
    @Test
    void multiplicationBindsBeforeAddition() {
        assertEquals(14, Precedence.arithmeticWithoutParentheses());
    }

    @Test
    void parenthesesOverrideDefaultPrecedence() {
        assertEquals(20, Precedence.arithmeticWithParentheses());
    }

    @Test
    void divisionAndRemainderAreLeftAssociative() {
        assertEquals(3, Precedence.leftAssociativeDivision());
    }

    @Test
    void arithmeticBindsBeforeRelationalAndLogicalOperators() {
        assertTrue(Precedence.relationalWithArithmetic());
    }

    @Test
    void andBindsTighterThanOr() {
        assertTrue(Precedence.andBeforeOr());
        assertFalse(Precedence.parenthesesChangeLogicalResult());
    }

    @Test
    void assignmentIsRightAssociative() {
        assertEquals(77, Precedence.assignmentRightToLeft());
    }

    @Test
    void castBindsTighterThanMultiplication() {
        assertEquals(6, Precedence.castBeforeMultiplication());
    }

    @Test
    void ternaryConditionIsEvaluatedBeforeSelectedBranchArithmetic() {
        assertEquals(90, Precedence.ternaryWithArithmetic());
    }
}
