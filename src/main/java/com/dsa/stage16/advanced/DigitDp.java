package com.dsa.stage16.advanced;
import java.util.Arrays;

public class DigitDp {
    public static int countUpToWithoutDigit(int n, int forbidden) {
        if (n <= 0) return 0;
        String s = String.valueOf(n);
        int len = s.length();
        int[][][] memo = new int[len][2][2];
        for (int[][] m : memo) for (int[] r : m) Arrays.fill(r, -1);
        return dfs(s, 0, true, true, forbidden, memo);
    }
    private static int dfs(String s, int pos, boolean tight, boolean leading, int forbidden, int[][][] memo) {
        if (pos == s.length()) return leading ? 0 : 1;
        if (!tight && !leading && memo[pos][leading ? 1 : 0][tight ? 1 : 0] != -1) {
            return memo[pos][leading ? 1 : 0][tight ? 1 : 0];
        }
        int limit = tight ? s.charAt(pos) - '0' : 9;
        int total = 0;
        for (int d = 0; d <= limit; d++) {
            if (d == forbidden) continue;
            boolean nextTight = tight && (d == limit);
            boolean nextLeading = leading && (d == 0);
            total += dfs(s, pos + 1, nextTight, nextLeading, forbidden, memo);
        }
        if (!tight && !leading) memo[pos][1][0] = total;
        return total;
    }
}