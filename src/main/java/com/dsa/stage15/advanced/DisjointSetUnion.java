package com.dsa.stage15.advanced;

public class DisjointSetUnion {

    private final int[] parent;
    private final int[] size;
    private int componentCount;

    public DisjointSetUnion(int elementCount) {
        if (elementCount < 0) {
            throw new IllegalArgumentException("Element count must not be negative");
        }
        this.parent = new int[elementCount];
        this.size = new int[elementCount];
        this.componentCount = elementCount;
        for (int i = 0; i < elementCount; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    public int find(int element) {
        return findIterative(element);
    }

    public int findIterative(int element) {
        validate(element);
        int root = element;
        while (parent[root] != root) {
            root = parent[root];
        }
        int current = element;
        while (parent[current] != current) {
            int next = parent[current];
            parent[current] = root;
            current = next;
        }
        return root;
    }

    public int findRecursive(int element) {
        validate(element);
        if (parent[element] == element) {
            return element;
        }
        parent[element] = findRecursive(parent[element]);
        return parent[element];
    }

    public boolean union(int first, int second) {
        int rootFirst = find(first);
        int rootSecond = find(second);
        if (rootFirst == rootSecond) {
            return false;
        }
        if (size[rootFirst] < size[rootSecond]) {
            int temporary = rootFirst;
            rootFirst = rootSecond;
            rootSecond = temporary;
        }
        parent[rootSecond] = rootFirst;
        size[rootFirst] += size[rootSecond];
        componentCount--;
        return true;
    }

    public boolean connected(int first, int second) {
        return find(first) == find(second);
    }

    public int componentCount() {
        return componentCount;
    }

    public int componentSize(int element) {
        validate(element);
        return size[find(element)];
    }

    private void validate(int element) {
        if (element < 0 || element >= parent.length) {
            throw new IllegalArgumentException("Invalid element: " + element);
        }
    }
}
