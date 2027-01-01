package com.dsa.stage18.patterns;

import java.util.Arrays;

public class SuffixArray {
    public static int[] build(String s) {
        int n = s.length();
        Integer[] sa = new Integer[n];
        for (int i = 0; i < n; i++) sa[i] = i;
        Integer[] rank = new Integer[n];
        for (int i = 0; i < n; i++) rank[i] = Integer.valueOf(s.charAt(i));
        Integer[] tmp = new Integer[n];
        for (int k = 1; k < n; k <<= 1) {
            final int kk = k;
            final int nn = n;
            Arrays.sort(sa, (a, b) -> {
                if (!rank[a].equals(rank[b])) return rank[a] - rank[b];
                int ra = a + kk < nn ? rank[a + kk] : -1;
                int rb = b + kk < nn ? rank[b + kk] : -1;
                return Integer.compare(ra, rb);
            });
            tmp[sa[0]] = 0;
            for (int i = 1; i < n; i++) {
                int prev = sa[i - 1], cur = sa[i];
                tmp[cur] = tmp[prev] + ((rank[prev] != rank[cur] || 
                    (prev + k < n ? rank[prev + k] : -1) != (cur + k < n ? rank[cur + k] : -1)) ? 1 : 0);
            }
            System.arraycopy(tmp, 0, rank, 0, n);
            if (rank[sa[n - 1]] == n - 1) break;
        }
        int[] saArr = new int[n];
        for (int i = 0; i < n; i++) saArr[i] = sa[i];
        return saArr;
    }
    public static int[] lcpArray(String s, int[] sa) {
        int n = s.length();
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) rank[sa[i]] = i;
        int[] lcp = new int[n - 1];
        int h = 0;
        for (int i = 0; i < n; i++) {
            if (rank[i] > 0) {
                int j = sa[rank[i] - 1];
                while (i + h < n && j + h < n && s.charAt(i + h) == s.charAt(j + h)) h++;
                lcp[rank[i] - 1] = h;
                if (h > 0) h--;
            }
        }
        return lcp;
    }
    public static boolean contains(String s, int[] sa, String pattern) {
        int left = 0, right = sa.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            String suffix = s.substring(sa[mid]);
            int cmp = pattern.compareTo(suffix);
            if (cmp == 0) return true;
            else if (cmp < 0) right = mid - 1;
            else left = mid + 1;
        }
        return false;
    }
}