package com.dsa.stage14.greedy;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanCoding {

    public static final class Node {
        private final Character character;
        private final int frequency;
        private final long order;
        private final Node left;
        private final Node right;

        private Node(Character character, int frequency, long order, Node left, Node right) {
            this.character = character;
            this.frequency = frequency;
            this.order = order;
            this.left = left;
            this.right = right;
        }

        public boolean isLeaf() {
            return left == null && right == null;
        }

        public Character getCharacter() {
            return character;
        }

        public int getFrequency() {
            return frequency;
        }

        public Node getLeft() {
            return left;
        }

        public Node getRight() {
            return right;
        }
    }

    private final Node root;
    private final Map<Character, String> codes;

    public HuffmanCoding(Map<Character, Integer> frequencies) {
        if (frequencies == null) {
            throw new IllegalArgumentException("Frequencies must not be null");
        }
        if (frequencies.isEmpty()) {
            throw new IllegalArgumentException("Frequencies must not be empty");
        }
        PriorityQueue<Node> queue = new PriorityQueue<>((a, b) -> {
            int cmp = Integer.compare(a.frequency, b.frequency);
            if (cmp != 0) {
                return cmp;
            }
            return Long.compare(a.order, b.order);
        });
        long nextOrder = 0L;
        for (Map.Entry<Character, Integer> entry : frequencies.entrySet()) {
            Character character = entry.getKey();
            Integer frequency = entry.getValue();
            if (character == null) {
                throw new IllegalArgumentException("Character must not be null");
            }
            if (frequency == null || frequency <= 0) {
                throw new IllegalArgumentException("Frequency must be positive");
            }
            queue.add(new Node(character, frequency, nextOrder++, null, null));
        }
        while (queue.size() > 1) {
            Node left = queue.poll();
            Node right = queue.poll();
            Node parent = new Node(null, left.frequency + right.frequency, nextOrder++, left, right);
            queue.add(parent);
        }
        this.root = queue.poll();
        this.codes = new HashMap<>();
        buildCodes(root, "");
    }

    public Node getRoot() {
        return root;
    }

    public Map<Character, String> generateCodes() {
        return Map.copyOf(codes);
    }

    public String encode(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text must not be null");
        }
        StringBuilder encoded = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            String code = codes.get(character);
            if (code == null) {
                throw new IllegalArgumentException("Character is not present in the code table: " + character);
            }
            encoded.append(code);
        }
        return encoded.toString();
    }

    public String decode(String bits) {
        if (bits == null) {
            throw new IllegalArgumentException("Bit string must not be null");
        }
        if (bits.isEmpty()) {
            return "";
        }
        StringBuilder decoded = new StringBuilder();
        if (root.isLeaf()) {
            for (int i = 0; i < bits.length(); i++) {
                if (bits.charAt(i) != '0') {
                    throw new IllegalArgumentException("Invalid bit for single symbol code");
                }
                decoded.append(root.character);
            }
            return decoded.toString();
        }
        Node current = root;
        for (int i = 0; i < bits.length(); i++) {
            char bit = bits.charAt(i);
            if (bit != '0' && bit != '1') {
                throw new IllegalArgumentException("Bit string must contain only 0 and 1");
            }
            current = bit == '0' ? current.left : current.right;
            if (current == null) {
                throw new IllegalArgumentException("Invalid encoded bit sequence");
            }
            if (current.isLeaf()) {
                decoded.append(current.character);
                current = root;
            }
        }
        if (current != root) {
            throw new IllegalArgumentException("Encoded bit sequence ends in the middle of a code");
        }
        return decoded.toString();
    }

    private void buildCodes(Node node, String prefix) {
        if (node.isLeaf()) {
            codes.put(node.character, prefix.isEmpty() ? "0" : prefix);
            return;
        }
        buildCodes(node.left, prefix + "0");
        buildCodes(node.right, prefix + "1");
    }
}
