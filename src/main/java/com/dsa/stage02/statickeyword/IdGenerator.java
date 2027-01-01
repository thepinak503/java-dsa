package com.dsa.stage02.statickeyword;

public class IdGenerator {
    private static final String PREFIX = "ID-";
    private static int counter = 0;
    private final String id;

    public IdGenerator() {
        counter++;
        this.id = PREFIX + counter;
    }

    public String getId() {
        return id;
    }

    public static int getCreatedCount() {
        return counter;
    }

    public static String previewNextId() {
        return PREFIX + (counter + 1);
    }

    public static String formatId(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Number must be positive");
        }
        return PREFIX + number;
    }

    public static void resetCounter() {
        counter = 0;
    }
}
