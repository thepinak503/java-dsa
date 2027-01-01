package com.dsa.stage06.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BucketSortTest {

    @Test
    void sortsEmptyArray() {
        double[] values = {};
        BucketSort.sort(values);
        assertArrayEquals(new double[] {}, values);
    }

    @Test
    void sortsSingleElement() {
        double[] values = {0.42};
        BucketSort.sort(values);
        assertArrayEquals(new double[] {0.42}, values);
    }

    @Test
    void sortsAlreadySortedArray() {
        double[] values = {0.05, 0.2, 0.55, 0.91};
        BucketSort.sort(values);
        assertArrayEquals(new double[] {0.05, 0.2, 0.55, 0.91}, values);
    }

    @Test
    void sortsReverseOrderedArray() {
        double[] values = {0.99, 0.75, 0.5, 0.25, 0.0};
        BucketSort.sort(values);
        assertArrayEquals(new double[] {0.0, 0.25, 0.5, 0.75, 0.99}, values);
    }

    @Test
    void sortsDuplicates() {
        double[] values = {0.5, 0.25, 0.5, 0.0, 0.25, 0.5};
        BucketSort.sort(values);
        assertArrayEquals(new double[] {0.0, 0.25, 0.25, 0.5, 0.5, 0.5}, values);
    }

    @Test
    void sortsValuesAtBothBoundaries() {
        double[] values = {0.999999999999, 0.0, 0.5, 0.000000000001, 0.999999};
        BucketSort.sort(values);
        assertArrayEquals(new double[] {0.0, 0.000000000001, 0.5, 0.999999, 0.999999999999}, values);
    }

    @Test
    void sortsValuesClusteredInOneBucket() {
        double[] values = {0.91, 0.85, 0.89, 0.82, 0.95};
        BucketSort.sort(values);
        assertArrayEquals(new double[] {0.82, 0.85, 0.89, 0.91, 0.95}, values);
    }

    @Test
    void matchesArraysSortOnSeededRandomArrays() {
        Random random = new Random(909L);
        for (int trial = 0; trial < 80; trial++) {
            double[] input = new double[random.nextInt(60)];
            for (int index = 0; index < input.length; index++) {
                input[index] = random.nextDouble();
            }
            double[] expected = input.clone();
            Arrays.sort(expected);
            double[] actual = input.clone();
            BucketSort.sort(actual);
            assertArrayEquals(expected, actual);
        }
    }

    @Test
    void rejectsValuesOutsideUnitInterval() {
        assertThrows(IllegalArgumentException.class, () -> BucketSort.sort(new double[] {0.5, -0.01}));
        assertThrows(IllegalArgumentException.class, () -> BucketSort.sort(new double[] {0.5, 1.0}));
        assertThrows(IllegalArgumentException.class, () -> BucketSort.sort(new double[] {2.5}));
        assertThrows(IllegalArgumentException.class, () -> BucketSort.sort(new double[] {Double.NaN}));
        assertThrows(IllegalArgumentException.class, () -> BucketSort.sort(new double[] {Double.POSITIVE_INFINITY}));
        assertThrows(IllegalArgumentException.class, () -> BucketSort.sort(new double[] {Double.NEGATIVE_INFINITY}));
    }

    @Test
    void rejectsNullArray() {
        assertThrows(IllegalArgumentException.class, () -> BucketSort.sort(null));
    }
}
