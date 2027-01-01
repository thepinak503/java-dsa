package com.dsa.stage01.operators;

public class BitwiseOps {
    public static int and(int first, int second) {
        return first & second;
    }

    public static int or(int first, int second) {
        return first | second;
    }

    public static int xor(int first, int second) {
        return first ^ second;
    }

    public static int not(int value) {
        return ~value;
    }

    public static int leftShift(int value, int distance) {
        requireShiftDistance(distance);
        return value << distance;
    }

    public static int signedRightShift(int value, int distance) {
        requireShiftDistance(distance);
        return value >> distance;
    }

    public static int unsignedRightShift(int value, int distance) {
        requireShiftDistance(distance);
        return value >>> distance;
    }

    public static boolean isEven(int value) {
        return (value & 1) == 0;
    }

    public static int getBit(int value, int position) {
        requirePosition(position);
        return (value >>> position) & 1;
    }

    public static int setBit(int value, int position) {
        requirePosition(position);
        return value | (1 << position);
    }

    public static int clearBit(int value, int position) {
        requirePosition(position);
        return value & ~(1 << position);
    }

    public static int toggleBit(int value, int position) {
        requirePosition(position);
        return value ^ (1 << position);
    }

    public static int[] swapViaXor(int first, int second) {
        int left = first;
        int right = second;
        left = left ^ right;
        right = left ^ right;
        left = left ^ right;
        return new int[]{left, right};
    }

    private static void requirePosition(int position) {
        if (position < 0 || position > 31) {
            throw new IllegalArgumentException("position must be between 0 and 31");
        }
    }

    private static void requireShiftDistance(int distance) {
        if (distance < 0 || distance > 31) {
            throw new IllegalArgumentException("shift distance must be between 0 and 31");
        }
    }
}
