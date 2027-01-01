package com.dsa.stage01.variables;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class VariableBasicsTest {
    @Test
    void swapReturnsValuesInReversedOrder() {
        assertArrayEquals(new int[]{7, 3}, VariableBasics.swap(3, 7));
    }

    @Test
    void swapWorksWithEqualZeroAndNegativeValues() {
        assertArrayEquals(new int[]{5, 5}, VariableBasics.swap(5, 5));
        assertArrayEquals(new int[]{0, 0}, VariableBasics.swap(0, 0));
        assertArrayEquals(new int[]{-4, -9}, VariableBasics.swap(-9, -4));
    }

    @Test
    void swapInPlaceSwapsArrayElements() {
        int[] values = {1, 2, 3, 4};
        VariableBasics.swapInPlace(values, 0, 3);
        assertArrayEquals(new int[]{4, 2, 3, 1}, values);
    }

    @Test
    void swapInPlaceWithSameIndexLeavesArrayUnchanged() {
        int[] values = {1, 2, 3};
        VariableBasics.swapInPlace(values, 1, 1);
        assertArrayEquals(new int[]{1, 2, 3}, values);
    }

    @Test
    void swapInPlaceRejectsNullArrayAndInvalidIndices() {
        assertThrows(IllegalArgumentException.class, () -> VariableBasics.swapInPlace(null, 0, 1));
        int[] values = {1, 2};
        assertThrows(IllegalArgumentException.class, () -> VariableBasics.swapInPlace(values, -1, 0));
        assertThrows(IllegalArgumentException.class, () -> VariableBasics.swapInPlace(values, 0, 2));
    }

    @Test
    void totalWithTaxUsesConstantTaxRate() {
        assertEquals(0.0, VariableBasics.totalWithTax(0.0), 1e-9);
        assertEquals(100.0, VariableBasics.totalWithTax(100.0 / 1.18), 1e-9);
        assertEquals(118.0, VariableBasics.totalWithTax(100.0), 1e-9);
        assertEquals(23.6, VariableBasics.totalWithTax(20.0), 1e-9);
    }

    @Test
    void totalWithTaxRejectsNegativeSubtotal() {
        assertThrows(IllegalArgumentException.class, () -> VariableBasics.totalWithTax(-1.0));
    }

    @Test
    void canAttemptUsesMaxAttemptsConstant() {
        assertTrue(VariableBasics.canAttempt(0));
        assertTrue(VariableBasics.canAttempt(2));
        assertFalse(VariableBasics.canAttempt(3));
        assertFalse(VariableBasics.canAttempt(4));
    }

    @Test
    void canAttemptRejectsNegativeAttemptCount() {
        assertThrows(IllegalArgumentException.class, () -> VariableBasics.canAttempt(-1));
    }
}
