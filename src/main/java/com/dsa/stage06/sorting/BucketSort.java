package com.dsa.stage06.sorting;

import java.util.ArrayList;
import java.util.List;

public final class BucketSort {

    private BucketSort() {
    }

    public static void sort(double[] array) {
        if (array == null) {
            throw new IllegalArgumentException("array must not be null");
        }
        for (double value : array) {
            if (Double.isNaN(value) || value < 0.0 || value >= 1.0) {
                throw new IllegalArgumentException("bucket sort requires values in [0, 1)");
            }
        }
        int length = array.length;
        if (length < 2) {
            return;
        }
        List<List<Double>> buckets = new ArrayList<>(length);
        for (int index = 0; index < length; index++) {
            buckets.add(new ArrayList<>());
        }
        for (double value : array) {
            int bucketIndex = (int) (value * length);
            if (bucketIndex >= length) {
                bucketIndex = length - 1;
            }
            buckets.get(bucketIndex).add(value);
        }
        int writeIndex = 0;
        for (List<Double> bucket : buckets) {
            insertionSort(bucket);
            for (double value : bucket) {
                array[writeIndex] = value;
                writeIndex++;
            }
        }
    }

    private static void insertionSort(List<Double> bucket) {
        for (int index = 1; index < bucket.size(); index++) {
            double current = bucket.get(index);
            int position = index - 1;
            while (position >= 0 && bucket.get(position) > current) {
                bucket.set(position + 1, bucket.get(position));
                position--;
            }
            bucket.set(position + 1, current);
        }
    }
}
