package com.dsa.stage20.jvm;

import java.util.ArrayList;
import java.util.List;

public final class ClassInitializationDemo {
    private static final List<String> EVENTS = new ArrayList<>();

    static {
        record("ClassInitializationDemo:static-init");
    }

    private ClassInitializationDemo() {
    }

    public static class Parent {
        static {
            record("Parent:static-init");
        }

        public static String describe() {
            return "parent";
        }
    }

    public static final class Child extends Parent {
        static final String LABEL = "child";

        static {
            record("Child:static-init");
        }

        public static String label() {
            return LABEL;
        }
    }

    public static final class LazyHolder {
        static final int VALUE = 42;

        static {
            record("LazyHolder:static-init");
        }

        public static int value() {
            return VALUE;
        }
    }

    public static final class ConstantsOnly {
        public static final int CONSTANT = 7;

        static {
            record("ConstantsOnly:static-init");
        }

        public static int runtimeValue() {
            return 99;
        }
    }

    public static final class Deferred {
        static {
            record("Deferred:static-init");
        }
    }

    public static final class DeferredInitialized {
        static {
            record("DeferredInitialized:static-init");
        }
    }

    static void record(String event) {
        EVENTS.add(event);
    }

    public static List<String> events() {
        return List.copyOf(EVENTS);
    }

    public static void clearEvents() {
        EVENTS.clear();
    }

    public static Class<?> loadWithoutInitializing(String className) throws ClassNotFoundException {
        return Class.forName(className, false, ClassInitializationDemo.class.getClassLoader());
    }

    public static Class<?> loadAndInitialize(String className) throws ClassNotFoundException {
        return Class.forName(className, true, ClassInitializationDemo.class.getClassLoader());
    }
}
