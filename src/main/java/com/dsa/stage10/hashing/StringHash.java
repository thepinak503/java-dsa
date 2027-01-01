package com.dsa.stage10.hashing;

public final class StringHash {

    private static final int DEFAULT_BASE = 31;

    private StringHash() {
    }

    public static int polynomialHash(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        int hash = 0;
        for (int i = 0; i < text.length(); i++) {
            hash = DEFAULT_BASE * hash + text.charAt(i);
        }
        return hash;
    }

    public static int polynomialHash(String text, int base, long modulus) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        if (base <= 1) {
            throw new IllegalArgumentException("Base must be greater than 1");
        }
        if (modulus <= 1) {
            throw new IllegalArgumentException("Modulus must be greater than 1");
        }
        long hash = 0;
        long normalizedBase = base % modulus;
        for (int i = 0; i < text.length(); i++) {
            hash = (hash * normalizedBase + text.charAt(i)) % modulus;
        }
        return (int) hash;
    }

    public static final class TextKey {

        private final String text;

        public TextKey(String text) {
            if (text == null) {
                throw new IllegalArgumentException("Text must not be null");
            }
            this.text = text;
        }

        public String getText() {
            return text;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextKey)) {
                return false;
            }
            TextKey that = (TextKey) other;
            return text.equals(that.text);
        }

        @Override
        public int hashCode() {
            return polynomialHash(text);
        }

        @Override
        public String toString() {
            return text;
        }
    }
}
