package com.dsa.stage03.numbers;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

public class ArmstrongNumberTest {

    @Test
    void recognizesSingleDigitNumbers() {
        for (int digit = 0; digit <= 9; digit++) {
            assertTrue(ArmstrongNumber.isArmstrong(digit));
        }
    }

    @Test
    void recognizesKnownArmstrongNumbers() {
        assertTrue(ArmstrongNumber.isArmstrong(153));
        assertTrue(ArmstrongNumber.isArmstrong(370));
        assertTrue(ArmstrongNumber.isArmstrong(371));
        assertTrue(ArmstrongNumber.isArmstrong(407));
        assertTrue(ArmstrongNumber.isArmstrong(1634));
        assertTrue(ArmstrongNumber.isArmstrong(8208));
        assertTrue(ArmstrongNumber.isArmstrong(9474));
        assertTrue(ArmstrongNumber.isArmstrong(54748));
    }

    @Test
    void rejectsNumbersThatAreNotArmstrong() {
        assertFalse(ArmstrongNumber.isArmstrong(10));
        assertFalse(ArmstrongNumber.isArmstrong(100));
        assertFalse(ArmstrongNumber.isArmstrong(123));
        assertFalse(ArmstrongNumber.isArmstrong(154));
        assertFalse(ArmstrongNumber.isArmstrong(3700));
        assertFalse(ArmstrongNumber.isArmstrong(9475));
        assertFalse(ArmstrongNumber.isArmstrong(Integer.MAX_VALUE));
    }

    @Test
    void armstrongsUpToReturnsExpectedLists() {
        assertEquals(List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9), ArmstrongNumber.armstrongsUpTo(9));
        assertEquals(
                List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 153, 370, 371, 407),
                ArmstrongNumber.armstrongsUpTo(999));
        assertEquals(
                List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 153, 370, 371, 407, 1634, 8208, 9474),
                ArmstrongNumber.armstrongsUpTo(9999));
        assertEquals(List.of(0), ArmstrongNumber.armstrongsUpTo(0));
        assertEquals(List.of(0, 1), ArmstrongNumber.armstrongsUpTo(1));
    }

    @Test
    void rejectsNegativeInput() {
        assertThrows(IllegalArgumentException.class, () -> ArmstrongNumber.isArmstrong(-1));
        assertThrows(IllegalArgumentException.class, () -> ArmstrongNumber.armstrongsUpTo(-1));
    }
}
