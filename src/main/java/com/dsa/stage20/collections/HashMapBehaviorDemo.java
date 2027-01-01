package com.dsa.stage20.collections;

import java.util.HashMap;
import java.util.Objects;

public final class HashMapBehaviorDemo {

    private HashMapBehaviorDemo() {
    }

    public static int sizeWithImmutableKeys(int value) {
        HashMap<ImmutableKey, Integer> map = new HashMap<>();
        map.put(new ImmutableKey(value), 1);
        map.put(new ImmutableKey(value), 2);
        return map.size();
    }

    public static Integer valueWithImmutableKey(int value) {
        HashMap<ImmutableKey, Integer> map = new HashMap<>();
        map.put(new ImmutableKey(value), 10);
        return map.get(new ImmutableKey(value));
    }

    public static int sizeWithBrokenKeys(int value) {
        HashMap<BrokenKey, Integer> map = new HashMap<>();
        map.put(new BrokenKey(value, 1), 1);
        map.put(new BrokenKey(value, 2), 2);
        return map.size();
    }

    public static Integer valueWithBrokenKey(int value) {
        HashMap<BrokenKey, Integer> map = new HashMap<>();
        map.put(new BrokenKey(value, 1), 10);
        return map.get(new BrokenKey(value, 2));
    }

    public static Integer valueAfterMutableKeyChange(int originalValue, int newValue) {
        HashMap<MutableKey, Integer> map = new HashMap<>();
        MutableKey key = new MutableKey(originalValue);
        map.put(key, 10);
        key.setValue(newValue);
        return map.get(key);
    }

    public static int sizeAfterMutableKeyChange(int originalValue, int newValue) {
        HashMap<MutableKey, Integer> map = new HashMap<>();
        MutableKey key = new MutableKey(originalValue);
        map.put(key, 10);
        key.setValue(newValue);
        map.put(new MutableKey(newValue), 20);
        return map.size();
    }

    public static final class ImmutableKey {
        private final int value;

        public ImmutableKey(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImmutableKey)) {
                return false;
            }
            ImmutableKey that = (ImmutableKey) other;
            return value == that.value;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(value);
        }
    }

    public static final class BrokenKey {
        private final int value;
        private final int group;

        public BrokenKey(int value, int group) {
            this.value = value;
            this.group = group;
        }

        public int getValue() {
            return value;
        }

        public int getGroup() {
            return group;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BrokenKey)) {
                return false;
            }
            BrokenKey that = (BrokenKey) other;
            return value == that.value;
        }

        @Override
        public int hashCode() {
            return 31 * group + value;
        }
    }

    public static final class MutableKey {
        private int value;

        public MutableKey(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }

        public void setValue(int value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MutableKey)) {
                return false;
            }
            MutableKey that = (MutableKey) other;
            return value == that.value;
        }

        @Override
        public int hashCode() {
            return Objects.hash(value);
        }
    }
}
