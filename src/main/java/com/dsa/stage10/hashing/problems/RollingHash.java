package com.dsa.stage10.hashing.problems;

import java.util.ArrayList;
import java.util.List;

public final class RollingHash {

    public static final long MAX_MODULUS = 1_000_000_007L;

    private RollingHash() {
    }

    public static PreparedHash prepare(String text, long base, long modulus) {
        validateText(text);
        validateBaseAndModulus(base, modulus);
        return new PreparedHash(text, base, modulus);
    }

    public static long hash(String text, long base, long modulus) {
        validateText(text);
        validateBaseAndModulus(base, modulus);
        long normalizedBase = base % modulus;
        long hash = 0L;
        for (int i = 0; i < text.length(); i++) {
            hash = (hash * normalizedBase + text.charAt(i)) % modulus;
        }
        return hash;
    }

    public static List<Integer> findPatternOccurrencesRolling(String text, String pattern, long base, long modulus) {
        validateText(text);
        validatePattern(pattern);
        validateBaseAndModulus(base, modulus);
        List<Integer> matches = new ArrayList<>();
        int patternLength = pattern.length();
        if (patternLength > text.length()) {
            return matches;
        }
        PreparedHash prepared = new PreparedHash(text, base, modulus);
        long patternHash = hash(pattern, base, modulus);
        long normalizedBase = base % modulus;
        long highPower = prepared.powers[patternLength - 1];
        long windowHash = 0L;
        for (int i = 0; i < patternLength; i++) {
            windowHash = (windowHash * normalizedBase + text.charAt(i)) % modulus;
        }
        for (int start = 0; start + patternLength <= text.length(); start++) {
            if (windowHash == patternHash && text.startsWith(pattern, start)) {
                matches.add(start);
            }
            if (start + patternLength < text.length()) {
                long outgoing = text.charAt(start);
                long incoming = text.charAt(start + patternLength);
                windowHash = normalize(windowHash - outgoing * highPower, modulus);
                windowHash = (windowHash * normalizedBase + incoming) % modulus;
            }
        }
        return matches;
    }

    public static List<Integer> findPatternOccurrencesNaive(String text, String pattern) {
        validateText(text);
        validatePattern(pattern);
        List<Integer> matches = new ArrayList<>();
        int lastStart = text.length() - pattern.length();
        for (int start = 0; start <= lastStart; start++) {
            if (text.startsWith(pattern, start)) {
                matches.add(start);
            }
        }
        return matches;
    }

    private static long normalize(long value, long modulus) {
        long result = value % modulus;
        return result < 0 ? result + modulus : result;
    }

    private static void validateText(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
    }

    private static void validatePattern(String pattern) {
        if (pattern == null || pattern.isEmpty()) {
            throw new IllegalArgumentException("Pattern must not be null or empty");
        }
    }

    private static void validateBaseAndModulus(long base, long modulus) {
        if (base <= 1) {
            throw new IllegalArgumentException("Base must be greater than 1");
        }
        if (modulus <= 1 || modulus > MAX_MODULUS) {
            throw new IllegalArgumentException("Modulus must be between 2 and " + MAX_MODULUS);
        }
    }

    public static final class PreparedHash {

        private final String text;
        private final long modulus;
        private final long[] prefixHashes;
        private final long[] powers;

        private PreparedHash(String text, long base, long modulus) {
            this.text = text;
            this.modulus = modulus;
            long normalizedBase = base % modulus;
            int length = text.length();
            this.prefixHashes = new long[length + 1];
            this.powers = new long[length + 1];
            this.powers[0] = 1L;
            for (int i = 0; i < length; i++) {
                prefixHashes[i + 1] = (prefixHashes[i] * normalizedBase + text.charAt(i)) % modulus;
                powers[i + 1] = (powers[i] * normalizedBase) % modulus;
            }
        }

        public long hashOf(int left, int right) {
            if (left < 0 || right < left || right > text.length()) {
                throw new IllegalArgumentException("Invalid substring bounds");
            }
            long result = prefixHashes[right] - (prefixHashes[left] * powers[right - left]) % modulus;
            return normalize(result, modulus);
        }

        public int length() {
            return text.length();
        }
    }
}
