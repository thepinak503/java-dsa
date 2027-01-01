package com.dsa.stage01.conditionals;

public class GradeClassifier {
    public static char classify(int score) {
        requireValidScore(score);
        if (score >= 90) {
            return 'A';
        }
        if (score >= 80) {
            return 'B';
        }
        if (score >= 70) {
            return 'C';
        }
        if (score >= 60) {
            return 'D';
        }
        return 'F';
    }

    public static boolean isPassing(int score) {
        requireValidScore(score);
        return score >= 60;
    }

    public static String feedback(int score) {
        char grade = classify(score);
        if (grade == 'A') {
            return "Excellent";
        }
        if (grade == 'B' || grade == 'C') {
            return "Good";
        }
        if (grade == 'D') {
            return "Needs improvement";
        }
        return "Fail";
    }

    private static void requireValidScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("score must be between 0 and 100");
        }
    }
}
