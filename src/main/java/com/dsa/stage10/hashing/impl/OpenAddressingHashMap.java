package com.dsa.stage10.hashing.impl;

import java.util.Objects;

public class OpenAddressingHashMap<K, V> {

    private static final int DEFAULT_CAPACITY = 16;
    private static final int EMPTY = 0;
    private static final int OCCUPIED = 1;
    private static final int TOMBSTONE = 2;

    private K[] keys;
    private V[] values;
    private byte[] states;
    private int size;
    private int usedSlots;

    public OpenAddressingHashMap() {
        this(DEFAULT_CAPACITY);
    }

    public OpenAddressingHashMap(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Initial capacity must be positive");
        }
        int capacity = nextPowerOfTwo(initialCapacity);
        this.keys = createKeyArray(capacity);
        this.values = createValueArray(capacity);
        this.states = new byte[capacity];
    }

    public V put(K key, V value) {
        requireKey(key);
        int capacity = keys.length;
        int index = indexFor(hash(key), capacity);
        int firstTombstone = -1;
        while (states[index] != EMPTY) {
            if (states[index] == OCCUPIED && Objects.equals(keys[index], key)) {
                V previous = values[index];
                values[index] = value;
                return previous;
            }
            if (states[index] == TOMBSTONE && firstTombstone == -1) {
                firstTombstone = index;
            }
            index = (index + 1) & (capacity - 1);
        }
        int target = firstTombstone == -1 ? index : firstTombstone;
        if (firstTombstone == -1) {
            usedSlots++;
        }
        keys[target] = key;
        values[target] = value;
        states[target] = OCCUPIED;
        size++;
        if (usedSlots * 4 > capacity * 3) {
            resize(capacity * 2);
        }
        return null;
    }

    public V get(Object key) {
        requireKey(key);
        int capacity = keys.length;
        int index = indexFor(hash(key), capacity);
        while (states[index] != EMPTY) {
            if (states[index] == OCCUPIED && Objects.equals(keys[index], key)) {
                return values[index];
            }
            index = (index + 1) & (capacity - 1);
        }
        return null;
    }

    public V remove(Object key) {
        requireKey(key);
        int capacity = keys.length;
        int index = indexFor(hash(key), capacity);
        while (states[index] != EMPTY) {
            if (states[index] == OCCUPIED && Objects.equals(keys[index], key)) {
                V removed = values[index];
                keys[index] = null;
                values[index] = null;
                states[index] = TOMBSTONE;
                size--;
                return removed;
            }
            index = (index + 1) & (capacity - 1);
        }
        return null;
    }

    public boolean containsKey(Object key) {
        requireKey(key);
        int capacity = keys.length;
        int index = indexFor(hash(key), capacity);
        while (states[index] != EMPTY) {
            if (states[index] == OCCUPIED && Objects.equals(keys[index], key)) {
                return true;
            }
            index = (index + 1) & (capacity - 1);
        }
        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int capacity() {
        return keys.length;
    }

    private void resize(int newCapacity) {
        K[] oldKeys = keys;
        V[] oldValues = values;
        byte[] oldStates = states;
        keys = createKeyArray(newCapacity);
        values = createValueArray(newCapacity);
        states = new byte[newCapacity];
        size = 0;
        usedSlots = 0;
        for (int i = 0; i < oldStates.length; i++) {
            if (oldStates[i] == OCCUPIED) {
                insertWithoutResize(oldKeys[i], oldValues[i]);
            }
        }
    }

    private void insertWithoutResize(K key, V value) {
        int capacity = keys.length;
        int index = indexFor(hash(key), capacity);
        while (states[index] == OCCUPIED) {
            index = (index + 1) & (capacity - 1);
        }
        keys[index] = key;
        values[index] = value;
        states[index] = OCCUPIED;
        size++;
        usedSlots++;
    }

    private static void requireKey(Object key) {
        if (key == null) {
            throw new IllegalArgumentException("Null keys are not supported");
        }
    }

    private static int hash(Object key) {
        int h = key.hashCode();
        return h ^ (h >>> 16);
    }

    private static int indexFor(int hash, int capacity) {
        return hash & (capacity - 1);
    }

    private static int nextPowerOfTwo(int value) {
        int capacity = 1;
        while (capacity < value) {
            capacity <<= 1;
            if (capacity <= 0) {
                throw new IllegalArgumentException("Initial capacity is too large");
            }
        }
        return capacity;
    }

    @SuppressWarnings("unchecked")
    private static <K> K[] createKeyArray(int capacity) {
        return (K[]) new Object[capacity];
    }

    @SuppressWarnings("unchecked")
    private static <V> V[] createValueArray(int capacity) {
        return (V[]) new Object[capacity];
    }
}
