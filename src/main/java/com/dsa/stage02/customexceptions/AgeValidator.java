package com.dsa.stage02.customexceptions;

public class AgeValidator {
    public static final int MIN_AGE = 0;
    public static final int MAX_AGE = 150;

    public static void validate(int age) throws InvalidAgeException {
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new InvalidAgeException(age);
        }
    }

    public static String category(int age) throws InvalidAgeException {
        validate(age);
        if (age < 13) {
            return "Child";
        }
        if (age < 18) {
            return "Teen";
        }
        if (age < 65) {
            return "Adult";
        }
        return "Senior";
    }
}
