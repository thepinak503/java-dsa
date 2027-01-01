package com.dsa.stage02.customexceptions;

public class InvalidAgeException extends Exception {
    private final int age;

    public InvalidAgeException(int age) {
        super("Invalid age: " + age + ". Age must be between 0 and 150.");
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}
