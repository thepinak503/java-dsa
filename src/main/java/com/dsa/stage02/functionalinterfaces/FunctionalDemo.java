package com.dsa.stage02.functionalinterfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class FunctionalDemo {
    public static int calculate(int first, int second, Calculator calculator) {
        if (calculator == null) {
            throw new IllegalArgumentException("Calculator must not be null");
        }
        return calculator.calculate(first, second);
    }

    public static List<Integer> filterEven(List<Integer> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Numbers must not be null");
        }
        Predicate<Integer> isEven = number -> number % 2 == 0;
        List<Integer> result = new ArrayList<>();
        for (Integer number : numbers) {
            if (number == null) {
                throw new IllegalArgumentException("Numbers must not contain null");
            }
            if (isEven.test(number)) {
                result.add(number);
            }
        }
        return result;
    }

    public static List<Integer> transform(List<Integer> numbers, Function<Integer, Integer> function) {
        if (numbers == null) {
            throw new IllegalArgumentException("Numbers must not be null");
        }
        if (function == null) {
            throw new IllegalArgumentException("Function must not be null");
        }
        List<Integer> result = new ArrayList<>();
        for (Integer number : numbers) {
            if (number == null) {
                throw new IllegalArgumentException("Numbers must not contain null");
            }
            result.add(function.apply(number));
        }
        return result;
    }

    public static int square(int value) {
        Function<Integer, Integer> square = number -> number * number;
        return square.apply(value);
    }

    public static String defaultLabel() {
        Supplier<String> supplier = () -> "Guest";
        return supplier.get();
    }

    public static List<String> generateLabels(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Count must not be negative");
        }
        Supplier<String> supplier = () -> "Guest";
        List<String> labels = new ArrayList<>();
        for (int index = 1; index <= count; index++) {
            labels.add(supplier.get() + "-" + index);
        }
        return labels;
    }

    public static String joinWithConsumer(List<String> items) {
        if (items == null) {
            throw new IllegalArgumentException("Items must not be null");
        }
        StringBuilder builder = new StringBuilder();
        Consumer<String> appender = item -> {
            if (builder.length() > 0) {
                builder.append(',');
            }
            builder.append(item);
        };
        for (String item : items) {
            if (item == null) {
                throw new IllegalArgumentException("Items must not contain null");
            }
            appender.accept(item);
        }
        return builder.toString();
    }

    public static int increment(int value) {
        UnaryOperator<Integer> increment = number -> number + 1;
        return increment.apply(value);
    }

    public static int combineWithBiFunction(int first, int second) {
        BiFunction<Integer, Integer, Integer> adder = Integer::sum;
        return adder.apply(first, second);
    }

    public static int combine(int first, int second, BiFunction<Integer, Integer, Integer> combiner) {
        if (combiner == null) {
            throw new IllegalArgumentException("Combiner must not be null");
        }
        return combiner.apply(first, second);
    }
}
