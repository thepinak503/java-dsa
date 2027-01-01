package com.dsa.stage01.conditionals;

public class SimpleCalculator {
    public static double calculateWithSwitchExpression(double left, double right, char operator) {
        return switch (operator) {
            case '+' -> left + right;
            case '-' -> left - right;
            case '*' -> left * right;
            case '/' -> {
                if (right == 0) {
                    throw new IllegalArgumentException("division by zero");
                }
                yield left / right;
            }
            case '%' -> {
                if (right == 0) {
                    throw new IllegalArgumentException("division by zero");
                }
                yield left % right;
            }
            default -> throw new IllegalArgumentException("unsupported operator: " + operator);
        };
    }

    public static String describeDayTypeWithClassicSwitch(int dayOfWeek) {
        switch (dayOfWeek) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return "Weekday";
            case 6:
            case 7:
                return "Weekend";
            default:
                throw new IllegalArgumentException("dayOfWeek must be between 1 and 7");
        }
    }

    public static String parityWithTernary(int value) {
        return value % 2 == 0 ? "even" : "odd";
    }
}
