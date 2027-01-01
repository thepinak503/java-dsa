package com.dsa.stage06.sorting;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StabilityDemoTest {

    @Test
    void stableSortPreservesOrderOfEqualKeys() {
        List<StabilityDemo.Record> input = List.of(
                new StabilityDemo.Record(2, "A"),
                new StabilityDemo.Record(2, "B"),
                new StabilityDemo.Record(1, "C"));
        List<StabilityDemo.Record> result = StabilityDemo.stableSortByKey(input);
        assertEquals(List.of("C", "A", "B"), labels(result));
        assertEquals(List.of(1, 2, 2), keys(result));
    }

    @Test
    void unstableSortReordersEqualKeysOnDeterministicInput() {
        List<StabilityDemo.Record> input = List.of(
                new StabilityDemo.Record(2, "A"),
                new StabilityDemo.Record(2, "B"),
                new StabilityDemo.Record(1, "C"));
        List<StabilityDemo.Record> result = StabilityDemo.unstableSortByKey(input);
        assertEquals(List.of("C", "B", "A"), labels(result));
        assertNotEquals(labels(StabilityDemo.stableSortByKey(input)), labels(result));
    }

    @Test
    void handlesEmptyAndSingleRecordLists() {
        assertTrue(StabilityDemo.stableSortByKey(List.of()).isEmpty());
        assertTrue(StabilityDemo.unstableSortByKey(List.of()).isEmpty());
        List<StabilityDemo.Record> single = List.of(new StabilityDemo.Record(5, "only"));
        assertEquals(single, StabilityDemo.stableSortByKey(single));
        assertEquals(single, StabilityDemo.unstableSortByKey(single));
    }

    @Test
    void preservesOrderForAllEqualKeysWhenStable() {
        List<StabilityDemo.Record> input = List.of(
                new StabilityDemo.Record(7, "first"),
                new StabilityDemo.Record(7, "second"),
                new StabilityDemo.Record(7, "third"));
        assertEquals(List.of("first", "second", "third"), labels(StabilityDemo.stableSortByKey(input)));
        assertEquals(List.of("first", "second", "third"), labels(StabilityDemo.unstableSortByKey(input)));
    }

    @Test
    void doesNotModifyInputList() {
        List<StabilityDemo.Record> input = new ArrayList<>(List.of(
                new StabilityDemo.Record(3, "A"),
                new StabilityDemo.Record(1, "B"),
                new StabilityDemo.Record(3, "C")));
        List<StabilityDemo.Record> snapshot = new ArrayList<>(input);
        StabilityDemo.stableSortByKey(input);
        StabilityDemo.unstableSortByKey(input);
        assertEquals(snapshot, input);
    }

    @Test
    void stableSortMatchesReferenceStableSortOnSeededRandomInput() {
        Random random = new Random(1010L);
        for (int trial = 0; trial < 60; trial++) {
            int size = random.nextInt(30);
            List<StabilityDemo.Record> input = new ArrayList<>();
            for (int index = 0; index < size; index++) {
                input.add(new StabilityDemo.Record(random.nextInt(5), "r" + index));
            }
            List<StabilityDemo.Record> expected = new ArrayList<>(input);
            expected.sort(Comparator.comparingInt(StabilityDemo.Record::getKey));
            assertEquals(expected, StabilityDemo.stableSortByKey(input));
        }
    }

    @Test
    void stableSortKeepsOriginalIndexOrderWithinEqualKeyGroups() {
        Random random = new Random(2020L);
        for (int trial = 0; trial < 60; trial++) {
            int size = 1 + random.nextInt(25);
            List<StabilityDemo.Record> input = new ArrayList<>();
            for (int index = 0; index < size; index++) {
                input.add(new StabilityDemo.Record(random.nextInt(4), "r" + index));
            }
            List<StabilityDemo.Record> stable = StabilityDemo.stableSortByKey(input);
            List<StabilityDemo.Record> unstable = StabilityDemo.unstableSortByKey(input);
            assertSortedKeys(stable);
            assertSortedKeys(unstable);
            assertEquals(size, stable.size());
            assertEquals(size, unstable.size());
            for (int index = 1; index < stable.size(); index++) {
                StabilityDemo.Record previous = stable.get(index - 1);
                StabilityDemo.Record current = stable.get(index);
                if (previous.getKey() == current.getKey()) {
                    assertTrue(originalIndex(previous) < originalIndex(current));
                }
            }
            assertEquals(sortedLabels(input), sortedLabels(stable));
            assertEquals(sortedLabels(input), sortedLabels(unstable));
        }
    }

    @Test
    void recordValidationAndEquality() {
        StabilityDemo.Record first = new StabilityDemo.Record(1, "A");
        StabilityDemo.Record second = new StabilityDemo.Record(1, "A");
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertEquals(1, first.getKey());
        assertEquals("A", first.getLabel());
        assertTrue(first.toString().contains("A"));
        assertThrows(IllegalArgumentException.class, () -> new StabilityDemo.Record(1, null));
    }

    @Test
    void rejectsNullListsAndNullElements() {
        assertThrows(IllegalArgumentException.class, () -> StabilityDemo.stableSortByKey(null));
        assertThrows(IllegalArgumentException.class, () -> StabilityDemo.unstableSortByKey(null));
        List<StabilityDemo.Record> withNull = new ArrayList<>();
        withNull.add(new StabilityDemo.Record(1, "A"));
        withNull.add(null);
        assertThrows(IllegalArgumentException.class, () -> StabilityDemo.stableSortByKey(withNull));
        assertThrows(IllegalArgumentException.class, () -> StabilityDemo.unstableSortByKey(withNull));
    }

    private static List<String> labels(List<StabilityDemo.Record> records) {
        List<String> result = new ArrayList<>();
        for (StabilityDemo.Record record : records) {
            result.add(record.getLabel());
        }
        return result;
    }

    private static List<Integer> keys(List<StabilityDemo.Record> records) {
        List<Integer> result = new ArrayList<>();
        for (StabilityDemo.Record record : records) {
            result.add(record.getKey());
        }
        return result;
    }

    private static void assertSortedKeys(List<StabilityDemo.Record> records) {
        for (int index = 1; index < records.size(); index++) {
            assertTrue(records.get(index - 1).getKey() <= records.get(index).getKey());
        }
    }

    private static int originalIndex(StabilityDemo.Record record) {
        return Integer.parseInt(record.getLabel().substring(1));
    }

    private static List<String> sortedLabels(List<StabilityDemo.Record> records) {
        List<String> result = labels(records);
        result.sort(Comparator.naturalOrder());
        return result;
    }
}
