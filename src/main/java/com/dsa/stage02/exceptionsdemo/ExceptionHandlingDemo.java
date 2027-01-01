package com.dsa.stage02.exceptionsdemo;

import java.util.List;

public class ExceptionHandlingDemo {
    public static int safeDivide(int dividend, int divisor, List<String> log) {
        if (log == null) {
            throw new IllegalArgumentException("Log must not be null");
        }
        try {
            log.add("try");
            return dividend / divisor;
        } catch (ArithmeticException exception) {
            log.add("catch");
            return -1;
        } finally {
            log.add("finally");
        }
    }

    public static int divideOrThrow(int dividend, int divisor) {
        if (divisor == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return dividend / divisor;
    }

    public static int parseOrFallback(String text, int fallback) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException exception) {
            return fallback;
        }
    }

    public static String validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        return name.trim();
    }

    public static void useResource(TrackedResource resource, boolean failDuringUse) {
        if (resource == null) {
            throw new IllegalArgumentException("Resource must not be null");
        }
        try (TrackedResource managed = resource) {
            managed.use();
            if (failDuringUse) {
                throw new IllegalStateException("Failure while using resource");
            }
        }
    }
}
