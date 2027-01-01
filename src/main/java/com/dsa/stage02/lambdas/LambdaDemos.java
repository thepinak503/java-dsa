package com.dsa.stage02.lambdas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public class LambdaDemos {
    public static List<String> sortByLengthThenAlphabetical(List<String> words) {
        if (words == null) {
            throw new IllegalArgumentException("Words must not be null");
        }
        List<String> copy = new ArrayList<>();
        for (String word : words) {
            if (word == null) {
                throw new IllegalArgumentException("Words must not contain null");
            }
            copy.add(word);
        }
        Comparator<String> comparator = (first, second) -> {
            int byLength = Integer.compare(first.length(), second.length());
            return byLength != 0 ? byLength : first.compareTo(second);
        };
        copy.sort(comparator);
        return copy;
    }

    public static int runTimes(int times, Runnable task) {
        if (times < 0) {
            throw new IllegalArgumentException("Times must not be negative");
        }
        if (task == null) {
            throw new IllegalArgumentException("Task must not be null");
        }
        for (int index = 0; index < times; index++) {
            task.run();
        }
        return times;
    }

    public static int applyPipeline(int value) {
        Function<Integer, Integer> doubleValue = number -> number * 2;
        Function<Integer, Integer> addThree = number -> number + 3;
        Function<Integer, Integer> pipeline = doubleValue.andThen(addThree);
        return pipeline.apply(value);
    }

    public static Function<String, Integer> parseThenDouble() {
        Function<String, Integer> parse = Integer::parseInt;
        Function<Integer, Integer> doubleValue = number -> number * 2;
        return parse.andThen(doubleValue);
    }

    public static List<Integer> wordLengths(List<String> words) {
        if (words == null) {
            throw new IllegalArgumentException("Words must not be null");
        }
        List<Integer> lengths = new ArrayList<>();
        Function<String, Integer> lengthOf = String::length;
        for (String word : words) {
            if (word == null) {
                throw new IllegalArgumentException("Words must not contain null");
            }
            lengths.add(lengthOf.apply(word));
        }
        return lengths;
    }

    public static List<Integer> parseAll(List<String> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Numbers must not be null");
        }
        List<Integer> parsed = new ArrayList<>();
        Function<String, Integer> parser = Integer::parseInt;
        for (String number : numbers) {
            if (number == null) {
                throw new IllegalArgumentException("Numbers must not contain null");
            }
            parsed.add(parser.apply(number));
        }
        return parsed;
    }

    public static String composeText(String text, String prefix, String suffix) {
        if (text == null || prefix == null || suffix == null) {
            throw new IllegalArgumentException("Arguments must not be null");
        }
        Function<String, String> addPrefix = value -> prefix + value;
        Function<String, String> addSuffix = value -> value + suffix;
        return addPrefix.andThen(addSuffix).apply(text);
    }
}
