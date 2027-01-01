# Time Complexity

## 1. Introduction

Time complexity describes how the running time of an algorithm grows as the size of its input grows. Instead of measuring seconds on one computer, we count elementary operations and express them as a function of input size `n`. This makes the analysis independent of hardware, compiler, and background load.

For example, checking every element of an array takes up to `n` comparisons, while binary search on a sorted array takes at most about `log2(n) + 1` comparisons. For `n = 1,000,000`, that is roughly one million steps versus about twenty.

## 2. Prerequisites

- [What Is an Algorithm?](../01-what-is-an-algorithm/README.md)
- Java loops, arrays, and methods.
- Basic logarithms: `log2(8) = 3` because `2^3 = 8`.

## 3. Learning objectives

By the end of this topic you should be able to:

- Explain why we count operations instead of wall-clock time.
- Count the steps performed by linear search, binary search, and simple loops.
- Distinguish best, worst, and average behavior when counting steps.
- Recognize constant, logarithmic, linear, and quadratic growth in code.
- Use the `OperationCounter` utility to verify operation counts on concrete inputs.

## 4. Simple explanation

Imagine looking for a friend's name in a contact list.

- **Linear search**: start at the first name and check one entry at a time. If the list has `n` names, you may check all `n`.
- **Binary search**: if the list is sorted, open the middle, decide which half must contain the name, and repeat on that half. Each check throws away half of the remaining names, so the work grows like `log2(n)`.

Time complexity captures this difference in growth. Doubling the input doubles the work of linear search, but adds only one comparison to binary search.

## 5. Real-world applications

- **Database engines** use cost estimates based on complexity to pick indexes and join orders.
- **Web services** set latency budgets by predicting how request handlers scale with payload size.
- **Embedded systems** must finish control loops within fixed time limits.
- **Competitive programming** uses input constraints to decide which algorithm can pass.
- **Library design** documents expected costs, such as constant-time list access versus linear-time search.

## 6. Important terminology

| Term | Meaning |
|------|---------|
| Input size `n` | A numeric measure of input, such as array length or number of bits. |
| Basic operation | A small step treated as costing one unit, such as a comparison or assignment. |
| Step count | Number of basic operations executed for a particular input. |
| Worst case | Maximum step count over inputs of size `n`. |
| Best case | Minimum step count over inputs of size `n`. |
| Logarithmic growth | Growth proportional to the number of times `n` can be halved. |
| Early exit | Returning as soon as the answer is known, reducing steps for lucky inputs. |

## 7. Internal working

To analyze time complexity we adopt a simplified machine model in which each arithmetic operation, comparison, assignment, and array access costs one unit. We then count how many such operations run as a function of `n`.

For a search algorithm, the natural operation to count is a comparison between an array element and the target:

- **Linear search** examines positions `0, 1, 2, ...` until a match is found or the array ends. If the target sits at position `k`, it performs `k + 1` comparisons; if absent, it performs `n` comparisons.
- **Binary search** maintains a range `[low, high]`. Each iteration halves the range by moving `low` above the middle or `high` below it. The range size goes `n -> n/2 -> n/4 -> ... -> 1`, giving at most `floor(log2 n) + 1` iterations.

Once a step count is known, we usually ignore constant factors and smaller terms, arriving at the big-O summary covered in later topics.

## 8. Visual representation

```mermaid
flowchart TD
    A["Search sorted array of size n"] --> B["Check middle element"]
    B --> C{"Compare target with middle"}
    C -- Equal --> D["Found: stop"]
    C -- Smaller --> E["Keep left half"]
    C -- Larger --> F["Keep right half"]
    E --> G{"Range empty?"}
    F --> G
    G -- No --> B
    G -- Yes --> H["Not found: stop"]
```

Growth comparison for linear versus binary search:

```text
n             10      100      1,000      1,000,000
linear        10      100      1,000      1,000,000
binary         4        7         10             20
```

## 9. Step-by-step dry run

Binary search on `[1, 3, 5, 7, 9, 11, 13]` looking for `13`:

| Step | low | high | mid | a[mid] | Comparison | Steps so far |
|------|-----|------|-----|--------|------------|--------------|
| 1 | 0 | 6 | 3 | 7 | 7 < 13, move low to 4 | 1 |
| 2 | 4 | 6 | 5 | 11 | 11 < 13, move low to 6 | 2 |
| 3 | 6 | 6 | 6 | 13 | Equal, return found | 3 |

Linear search on the same array looking for `13` would compare `1, 3, 5, 7, 9, 11, 13`, taking 7 steps. The counter methods in the next section return exactly these numbers.

## 10. Java implementation

- `src/main/java/com/dsa/stage05/analysis/OperationCounter.java`
- `src/test/java/com/dsa/stage05/analysis/OperationCounterTest.java`

### Algorithm specification

**Problem statement**

Implement deterministic counters that measure the number of basic operations performed by three simple routines without printing or timing anything.

**Input example**

- `countLinearSearchSteps(new int[] {4, 9, 1, 7, 3}, 7)`
- `countBinarySearchSteps(new int[] {1, 3, 5, 7, 9, 11, 13}, 13)`
- `countLoopSteps(5)`

**Output example**

- `3` comparisons for linear search (checks `4`, `9`, `1`, then finds `7`).
- `3` comparisons for binary search (as shown in the dry run).
- `5` loop iterations for `countLoopSteps(5)`.

**Approach**

- `countLinearSearchSteps` scans from index `0`, increments a counter before each comparison, and stops at the first match. If no match exists it returns the array length.
- `countBinarySearchSteps` validates that the input is sorted in non-decreasing order, then runs iterative binary search using `low + (high - low) / 2` to avoid overflow. It returns the number of comparisons performed.
- `countLoopSteps` runs a simple `for` loop from `0` to `n - 1` and returns the number of iterations, demonstrating linear growth.

**Edge cases**

- `null` arrays throw `IllegalArgumentException`.
- An empty array returns `0` steps for both search methods.
- An unsorted array passed to `countBinarySearchSteps` throws `IllegalArgumentException`.
- Negative loop size throws `IllegalArgumentException`.
- Duplicate values are allowed; linear search stops at the first occurrence and binary search stops at whichever matching middle it reaches first.

## 11. Common mistakes

- **Counting lines of source code** instead of executed operations; one line can hide a loop over `n` items.
- **Using wall-clock time for comparison**, which varies with hardware and JIT warm-up.
- **Assuming binary search is always faster**; it requires sorted input, and sorting costs time.
- **Forgetting early exit** when counting best-case linear search steps.
- **Mixing `log2` and natural log**; in asymptotic analysis the base is a constant factor, but for exact step counts base 2 matters.

## 12. Time complexity

- `countLinearSearchSteps`: `O(n)` time in the worst case, `O(1)` when the first element matches.
- `countBinarySearchSteps`: `O(log n)` comparisons, plus an `O(n)` sortedness validation pass in the provided implementation.
- `countLoopSteps`: `O(n)` time and `Θ(n)` returned count.

The point of the utility is measurement of step counts; the complexity column describes the cost of measuring them.

## 13. Space complexity

All three counters use `O(1)` auxiliary space: a few local variables for indices and counters. No arrays are copied and no recursion is used, so memory does not grow with input size.

## 14. Practice problems

| Problem | Difficulty | Hint |
|---------|------------|------|
| How many comparisons does linear search need on an array of 50 elements when the target is absent? | Easy | Every element is checked. |
| How many halvings does it take to reduce 64 to 1? | Easy | Divide by 2 repeatedly and count. |
| Write a loop that performs `n * n` additions and state its time complexity. | Easy | Use two nested loops over `n`. |
| Given `n = 32`, compare the worst-case steps of linear search and binary search. | Medium | Linear uses `n`, binary uses `floor(log2 n) + 1`. |
| Count the steps of binary search when the target is smaller than every element of a sorted array of length 8. | Medium | Trace `low`, `high`, and `mid` until the range is empty. |
| Explain why binary search on a sorted linked list cannot skip directly to the middle efficiently. | Hard | Consider the cost of reaching the middle node. |

## 15. Further learning

- [Space Complexity](../03-space-complexity/README.md)
- [Big O Notation](../04-big-o-notation/README.md)
- [Big Omega and Big Theta](../05-big-omega-and-big-theta/README.md)
- [Common Complexity Classes](../07-common-complexity-classes/README.md)
- [Brute Force vs Optimisation](../11-brute-force-vs-optimisation/README.md)
