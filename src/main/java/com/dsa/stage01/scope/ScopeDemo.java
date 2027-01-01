package com.dsa.stage01.scope;

public class ScopeDemo {
    private static int createdInstances;
    private int value;
    private int counter;

    public ScopeDemo(int value) {
        this.value = value;
        this.counter = 0;
        createdInstances++;
    }

    public static int createdInstances() {
        return createdInstances;
    }

    public int value() {
        return value;
    }

    public int counter() {
        return counter;
    }

    public int incrementCounter() {
        counter++;
        return counter;
    }

    public int shadowedByParameter(int value) {
        int previous = this.value;
        this.value = value;
        return previous;
    }

    public int computeWithLocal(int increment) {
        int doubledIncrement = increment * 2;
        return value + doubledIncrement;
    }

    public int blockScopeSum(int limit) {
        if (limit < 0) {
            throw new IllegalArgumentException("limit must not be negative");
        }
        int total = 0;
        for (int number = 1; number <= limit; number++) {
            total += number;
        }
        return total;
    }
}
