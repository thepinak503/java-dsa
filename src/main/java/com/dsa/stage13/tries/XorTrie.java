package com.dsa.stage13.tries;

public class XorTrie {
    private static class XorTrieNode {
        XorTrieNode[] children = new XorTrieNode[2];
    }
    private final XorTrieNode root = new XorTrieNode();

    public void insert(int num) {
        XorTrieNode node = root;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (node.children[bit] == null) {
                node.children[bit] = new XorTrieNode();
            }
            node = node.children[bit];
        }
    }

    public int maxXorWith(int num) {
        XorTrieNode node = root;
        int maxXor = 0;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            int desired = 1 - bit;
            if (node.children[desired] != null) {
                maxXor |= (1 << i);
                node = node.children[desired];
            } else {
                node = node.children[bit];
            }
            if (node == null) break;
        }
        return maxXor;
    }

    public int maxPairXor(int[] nums) {
        if (nums == null || nums.length < 2) return 0;
        int max = 0;
        insert(nums[0]);
        for (int i = 1; i < nums.length; i++) {
            max = Math.max(max, maxXorWith(nums[i]));
            insert(nums[i]);
        }
        return max;
    }
}