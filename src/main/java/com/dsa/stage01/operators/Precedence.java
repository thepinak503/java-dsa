package com.dsa.stage01.operators;

public class Precedence {
    public static int arithmeticWithoutParentheses() {
        return 2 + 3 * 4;
    }

    public static int arithmeticWithParentheses() {
        return (2 + 3) * 4;
    }

    public static int leftAssociativeDivision() {
        return 20 / 4 / 2 + 7 % 3;
    }

    public static boolean relationalWithArithmetic() {
        return 3 + 4 > 6 && 10 % 3 == 1;
    }

    public static boolean andBeforeOr() {
        return true || false && false;
    }

    public static boolean parenthesesChangeLogicalResult() {
        return (true || false) && false;
    }

    public static int assignmentRightToLeft() {
        int first;
        int second;
        first = second = 7;
        return first * 10 + second;
    }

    public static int castBeforeMultiplication() {
        return (int) 3.9 * 2;
    }

    public static int ternaryWithArithmetic() {
        int score = 85;
        return score > 80 ? score + 5 : score * 2;
    }
}
