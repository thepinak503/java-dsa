package com.dsa.stage01.conditionals;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SimpleCalculatorTest {
    @Test
    void switchExpressionEvaluatesArithmeticOperators() {
        assertEquals(5.0, SimpleCalculator.calculateWithSwitchExpression(2, 3, '+'), 0.0);
        assertEquals(-3.0, SimpleCalculator.calculateWithSwitchExpression(7, 10, '-'), 0.0);
        assertEquals(10.0, SimpleCalculator.calculateWithSwitchExpression(4, 2.5, '*'), 0.0);
        assertEquals(4.5, SimpleCalculator.calculateWithSwitchExpression(9, 2, '/'), 0.0);
        assertEquals(1.0, SimpleCalculator.calculateWithSwitchExpression(9, 4, '%'), 0.0);
    }

    @Test
    void switchExpressionRejectsDivisionByZero() {
        assertThrows(IllegalArgumentException.class,
                () -> SimpleCalculator.calculateWithSwitchExpression(9, 0, '/'));
        assertThrows(IllegalArgumentException.class,
                () -> SimpleCalculator.calculateWithSwitchExpression(9, 0, '%'));
    }

    @Test
    void switchExpressionRejectsUnsupportedOperator() {
        assertThrows(IllegalArgumentException.class,
                () -> SimpleCalculator.calculateWithSwitchExpression(1, 2, '^'));
        assertThrows(IllegalArgumentException.class,
                () -> SimpleCalculator.calculateWithSwitchExpression(1, 2, ' '));
    }

    @Test
    void classicSwitchGroupsWeekdaysAndWeekends() {
        for (int day = 1; day <= 5; day++) {
            assertEquals("Weekday", SimpleCalculator.describeDayTypeWithClassicSwitch(day));
        }
        assertEquals("Weekend", SimpleCalculator.describeDayTypeWithClassicSwitch(6));
        assertEquals("Weekend", SimpleCalculator.describeDayTypeWithClassicSwitch(7));
    }

    @Test
    void classicSwitchRejectsDaysOutsideOneToSeven() {
        assertThrows(IllegalArgumentException.class,
                () -> SimpleCalculator.describeDayTypeWithClassicSwitch(0));
        assertThrows(IllegalArgumentException.class,
                () -> SimpleCalculator.describeDayTypeWithClassicSwitch(8));
    }

    @Test
    void ternaryClassifiesParity() {
        assertEquals("even", SimpleCalculator.parityWithTernary(0));
        assertEquals("even", SimpleCalculator.parityWithTernary(-2));
        assertEquals("odd", SimpleCalculator.parityWithTernary(7));
        assertEquals("odd", SimpleCalculator.parityWithTernary(-3));
    }
}
