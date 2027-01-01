package com.dsa.stage10.hashing.impl;

import java.util.Objects;

public class ChainedHashMap<K, V> {

    private static final int DEFAULT_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;

    private Node<K, V>[] buckets;
    private int size;

    public ChainedHashMap() {
        this(DEFAULT_CAPACITY);
    }

    public ChainedHashMap(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Initial capacity must be positive");
        }
        this.buckets = createBuckets(nextPowerOfTwo(initialCapacity));
    }

    public V put(K key, V value) {
        int index = indexFor(hash(key), buckets.length);
        Node<K, V> current = buckets[index];
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                V previous = current.value;
                current.value = value;
                return previous;
            }
            current = current.next;
        }
        Node<K, V> node = new Node<>(key, value, buckets[index]);
        buckets[index] = node;
        size++;
        if (size > buckets.length * LOAD_FACTOR) {
            resize();
        }
        return null;
    }

    public V get(Object key) {
        int index = indexFor(hash(key), buckets.length);
        Node<K, V> current = buckets[index];
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public V remove(Object key) {
        int index = indexFor(hash(key), buckets.length);
        Node<K, V> previous = null;
        Node<K, V> current = buckets[index];
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return current.value;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }

    public boolean containsKey(Object key) {
        int index = indexFor(hash(key), buckets.length);
        Node<K, V> current = buckets[index];
        while (current != null) {
            if (Objects.equals(current.key, key)) {
                return true;
            }
            current = current.next;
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
        return buckets.length;
    }

    public int bucketLength(int bucketIndex) {
        if (bucketIndex < 0 || bucketIndex >= buckets.length) {
            throw new IllegalArgumentException("Bucket index out of range");
        }
        int count = 0;
        Node<K, V> current = buckets[bucketIndex];
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    private void resize() {
        Node<K, V>[] oldBuckets = buckets;
        buckets = createBuckets(oldBuckets.length * 2);
        for (Node<K, V> head : oldBuckets) {
            Node<K, V> current = head;
            while (current != null) {
                Node<K, V> next = current.next;
                int index = indexFor(hash(current.key), buckets.length);
                current.next = buckets[index];
                buckets[index] = current;
                current = next;
            }
        }
    }

    private static int hash(Object key) {
        int h = key == null ? 0 : key.hashCode();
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
    private static <K, V> Node<K, V>[] createBuckets(int capacity) {
        return (Node<K, V>[]) new Node[capacity];
    }

    private static final class Node<K, V> {

        private final K key;
        private V value;
        private Node<K, V> next;

        private Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
}
