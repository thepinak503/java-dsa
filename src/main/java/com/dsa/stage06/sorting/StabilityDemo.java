package com.dsa.stage06.sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class StabilityDemo {

    private StabilityDemo() {
    }

    public static final class Record {

        private final int key;
        private final String label;

        public Record(int key, String label) {
            if (label == null) {
                throw new IllegalArgumentException("label must not be null");
            }
            this.key = key;
            this.label = label;
        }

        public int getKey() {
            return key;
        }

        public String getLabel() {
            return label;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Record)) {
                return false;
            }
            Record record = (Record) other;
            return key == record.key && label.equals(record.label);
        }

        @Override
        public int hashCode() {
            return Objects.hash(key, label);
        }

        @Override
        public String toString() {
            return "Record{key=" + key + ", label='" + label + "'}";
        }
    }

    public static List<Record> stableSortByKey(List<Record> records) {
        Record[] copy = validatedCopy(records);
        if (copy.length < 2) {
            return toList(copy);
        }
        Record[] buffer = new Record[copy.length];
        mergeSort(copy, buffer, 0, copy.length - 1);
        return toList(copy);
    }

    public static List<Record> unstableSortByKey(List<Record> records) {
        Record[] copy = validatedCopy(records);
        for (int start = 0; start < copy.length - 1; start++) {
            int minimumIndex = start;
            for (int candidate = start + 1; candidate < copy.length; candidate++) {
                if (copy[candidate].getKey() < copy[minimumIndex].getKey()) {
                    minimumIndex = candidate;
                }
            }
            if (minimumIndex != start) {
                Record temporary = copy[start];
                copy[start] = copy[minimumIndex];
                copy[minimumIndex] = temporary;
            }
        }
        return toList(copy);
    }

    private static Record[] validatedCopy(List<Record> records) {
        if (records == null) {
            throw new IllegalArgumentException("records must not be null");
        }
        Record[] copy = new Record[records.size()];
        int index = 0;
        for (Record record : records) {
            if (record == null) {
                throw new IllegalArgumentException("records must not contain null");
            }
            copy[index] = record;
            index++;
        }
        return copy;
    }

    private static List<Record> toList(Record[] records) {
        List<Record> result = new ArrayList<>(records.length);
        for (Record record : records) {
            result.add(record);
        }
        return result;
    }

    private static void mergeSort(Record[] records, Record[] buffer, int left, int right) {
        if (left >= right) {
            return;
        }
        int middle = left + (right - left) / 2;
        mergeSort(records, buffer, left, middle);
        mergeSort(records, buffer, middle + 1, right);
        merge(records, buffer, left, middle, right);
    }

    private static void merge(Record[] records, Record[] buffer, int left, int middle, int right) {
        int leftIndex = left;
        int rightIndex = middle + 1;
        int writeIndex = left;
        while (leftIndex <= middle && rightIndex <= right) {
            if (records[leftIndex].getKey() <= records[rightIndex].getKey()) {
                buffer[writeIndex] = records[leftIndex];
                leftIndex++;
            } else {
                buffer[writeIndex] = records[rightIndex];
                rightIndex++;
            }
            writeIndex++;
        }
        while (leftIndex <= middle) {
            buffer[writeIndex] = records[leftIndex];
            leftIndex++;
            writeIndex++;
        }
        while (rightIndex <= right) {
            buffer[writeIndex] = records[rightIndex];
            rightIndex++;
            writeIndex++;
        }
        for (int index = left; index <= right; index++) {
            records[index] = buffer[index];
        }
    }
}
