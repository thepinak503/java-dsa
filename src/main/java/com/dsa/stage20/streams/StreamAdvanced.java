package com.dsa.stage20.streams;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public final class StreamAdvanced {

    private StreamAdvanced() {
    }

    public static <T> List<T> flatten(List<? extends List<T>> nestedLists) {
        if (nestedLists == null) {
            throw new IllegalArgumentException("nestedLists must not be null");
        }
        return nestedLists.stream()
                .flatMap(list -> {
                    if (list == null) {
                        throw new IllegalArgumentException("nested list must not be null");
                    }
                    return list.stream();
                })
                .collect(Collectors.toList());
    }

    public static int product(List<Integer> numbers) {
        List<Integer> safe = StreamBasics.requireNumbers(numbers);
        return safe.stream()
                .reduce(1, (left, right) -> left * right);
    }

    public static Optional<Integer> firstEvenSquare(List<Integer> numbers) {
        List<Integer> safe = StreamBasics.requireNumbers(numbers);
        return safe.stream()
                .filter(number -> number % 2 == 0)
                .map(number -> number * number)
                .findFirst();
    }

    public static int sumOfEvenSquaresInHalfOpenRange(int startInclusive, int endExclusive) {
        if (startInclusive > endExclusive) {
            throw new IllegalArgumentException("startInclusive must not exceed endExclusive");
        }
        return IntStream.range(startInclusive, endExclusive)
                .filter(number -> number % 2 == 0)
                .map(number -> number * number)
                .sum();
    }

    public static List<Integer> squaresInClosedRange(int startInclusive, int endInclusive) {
        if (startInclusive > endInclusive) {
            throw new IllegalArgumentException("startInclusive must not exceed endInclusive");
        }
        return IntStream.rangeClosed(startInclusive, endInclusive)
                .map(number -> number * number)
                .boxed()
                .collect(Collectors.toList());
    }

    public static long sumOfSquaresParallel(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("count must not be negative");
        }
        return LongStream.rangeClosed(1, count)
                .parallel()
                .map(number -> number * number)
                .reduce(0L, Long::sum);
    }
}
