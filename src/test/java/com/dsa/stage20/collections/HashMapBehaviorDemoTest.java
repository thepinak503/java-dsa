package com.dsa.stage20.collections;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HashMapBehaviorDemoTest {

    @Test
    void immutableKeyDeduplicatesEqualKeys() {
        assertEquals(1, HashMapBehaviorDemo.sizeWithImmutableKeys(1));
        assertEquals(1, HashMapBehaviorDemo.sizeWithImmutableKeys(0));
        assertEquals(1, HashMapBehaviorDemo.sizeWithImmutableKeys(-500));
    }

    @Test
    void immutableKeyRetrievesValueForEqualKeyInstance() {
        assertEquals(Integer.valueOf(10), HashMapBehaviorDemo.valueWithImmutableKey(7));
        assertEquals(Integer.valueOf(10), HashMapBehaviorDemo.valueWithImmutableKey(-7));
        assertEquals(Integer.valueOf(10), HashMapBehaviorDemo.valueWithImmutableKey(Integer.MAX_VALUE));
        assertEquals(Integer.valueOf(10), HashMapBehaviorDemo.valueWithImmutableKey(Integer.MIN_VALUE));
    }

    @Test
    void brokenKeyStoresEqualKeysSeparately() {
        assertEquals(2, HashMapBehaviorDemo.sizeWithBrokenKeys(5));
        assertEquals(2, HashMapBehaviorDemo.sizeWithBrokenKeys(-5));
        assertEquals(2, HashMapBehaviorDemo.sizeWithBrokenKeys(0));
    }

    @Test
    void brokenKeyFailsLookupForEqualKey() {
        assertNull(HashMapBehaviorDemo.valueWithBrokenKey(5));
        assertNull(HashMapBehaviorDemo.valueWithBrokenKey(-5));
        assertNull(HashMapBehaviorDemo.valueWithBrokenKey(0));
    }

    @Test
    void mutableKeyLookupFailsAfterMutation() {
        assertNull(HashMapBehaviorDemo.valueAfterMutableKeyChange(1, 2));
        assertEquals(Integer.valueOf(10), HashMapBehaviorDemo.valueAfterMutableKeyChange(1, 1));
    }

    @Test
    void mutableKeyCreatesDuplicateEntryAfterMutation() {
        assertEquals(2, HashMapBehaviorDemo.sizeAfterMutableKeyChange(1, 2));
        assertEquals(1, HashMapBehaviorDemo.sizeAfterMutableKeyChange(1, 1));
    }

    @Test
    void immutableKeyEqualsAndHashCodeFollowContract() {
        HashMapBehaviorDemo.ImmutableKey first = new HashMapBehaviorDemo.ImmutableKey(42);
        HashMapBehaviorDemo.ImmutableKey second = new HashMapBehaviorDemo.ImmutableKey(42);
        HashMapBehaviorDemo.ImmutableKey different = new HashMapBehaviorDemo.ImmutableKey(43);
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertEquals(42, first.getValue());
        assertNotEquals(first, different);
        assertFalse(first.equals(null));
        assertFalse(first.equals("42"));
        assertTrue(first.equals(first));
    }

    @Test
    void brokenKeyEqualObjectsHaveDifferentHashCodes() {
        HashMapBehaviorDemo.BrokenKey first = new HashMapBehaviorDemo.BrokenKey(9, 1);
        HashMapBehaviorDemo.BrokenKey second = new HashMapBehaviorDemo.BrokenKey(9, 2);
        assertEquals(first, second);
        assertNotEquals(first.hashCode(), second.hashCode());
        assertEquals(9, first.getValue());
        assertEquals(1, first.getGroup());
        assertFalse(first.equals(null));
        assertFalse(first.equals("9"));
    }

    @Test
    void mutableKeySetterChangesEqualityAndHashCode() {
        HashMapBehaviorDemo.MutableKey key = new HashMapBehaviorDemo.MutableKey(3);
        assertEquals(new HashMapBehaviorDemo.MutableKey(3), key);
        int before = key.hashCode();
        key.setValue(4);
        assertEquals(4, key.getValue());
        assertNotEquals(new HashMapBehaviorDemo.MutableKey(3), key);
        assertEquals(new HashMapBehaviorDemo.MutableKey(4), key);
        assertNotEquals(before, key.hashCode());
        assertFalse(key.equals(null));
        assertFalse(key.equals("key"));
    }
}
