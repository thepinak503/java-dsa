# Searching in Arrays

## 1. Introduction
Searching means finding whether a value exists in an array and, when it does, where it appears. Linear search checks elements one by one from one end and works on any array, sorted or not. This topic builds first-index lookup, last-index lookup, membership checks, and collection of every matching index, all with clear handling of duplicates and missing values.

## 2. Prerequisites
- Traversing arrays with loops from [Array Basics](../01-array-basics/README.md).
- Understanding of boolean methods and returning sentinel values such as `-1`.
- Familiarity with `List<Integer>` for storing multiple positions.

## 3. Learning objectives
- Implement linear search returning the first matching index.
- Scan from the right to find the last matching index.
- Check membership without duplicating search logic.
- Collect all indices where a target occurs, in ascending order.
- Distinguish "not found" from a valid index using `-1` or an empty list.

## 4. Simple explanation
Imagine looking for a name in an unsorted list on paper. You start at the top and read each line until you find it. That is linear search. If you want the first occurrence, stop at the first match. If you want the last occurrence, start from the bottom and stop at the first match you see from that direction. If you want every occurrence, keep going through the whole list and note each position.

Linear search does not require the array to be sorted, which makes it the most general search on arrays. Its weakness is cost: when the target is absent or near the end, every element must be checked, so the work grows in proportion to the array length.

## 5. Real-world applications
- Checking whether a user identifier exists in a small in-memory list.
- Finding all positions of a keyword marker in a token buffer.
- Locating the first and last occurrence of a repeated measurement in a log.
- Validating that a required code appears in an unsorted configuration list.

## 6. Important terminology
- **Target:** the value being searched for.
- **Sentinel value:** a return value such as `-1` that signals "not found" because valid indices are non-negative.
- **Linear search:** sequential scan over elements.
- **First occurrence:** smallest index holding the target.
- **Last occurrence:** largest index holding the target.
- **Membership test:** deciding only whether the target appears.

## 7. Internal working
`linearSearch` starts at index `0` and compares each element with the target using `==` for primitive `int` values. On the first equality it returns the current index. If the loop finishes without a match, it returns `-1`. `lastIndex` performs the same comparison while walking from `length - 1` down to `0`. `contains` delegates to `linearSearch` and checks whether the result differs from `-1`, keeping one source of truth. `findAll` cannot stop early; it scans the whole array and appends every matching index to a list, which is naturally sorted because the scan runs left to right.

All four methods check for `null` first and throw `IllegalArgumentException`, so callers get a clear message rather than a `NullPointerException`.

## 8. Visual representation
```
arr = {4, 7, 4, 9, 4}
index:  0  1  2  3  4
value:  4  7  4  9  4

linearSearch(arr, 4) -> 0   (stops at first match)
lastIndex(arr, 4)    -> 4   (scans from right, stops at index 4)
findAll(arr, 4)      -> [0, 2, 4]

linearSearch(arr, 3) -> -1  (scans all five positions)
```

```mermaid
flowchart LR
    A[Start at i = 0] --> B{i < n?}
    B -- yes --> C{arr i equals target?}
    C -- yes --> D[Return i]
    C -- no --> E[i = i + 1]
    E --> B
    B -- no --> F[Return -1]
```

## 9. Step-by-step dry run
Worked example: `linearSearch(new int[]{4, 7, 4, 9, 4}, 9)`.

| Step | Index checked | Value | Comparison | Action |
|------|---------------|-------|------------|--------|
| 1 | 0 | 4 | 4 == 9 false | Move to index 1 |
| 2 | 1 | 7 | 7 == 9 false | Move to index 2 |
| 3 | 2 | 4 | 4 == 9 false | Move to index 3 |
| 4 | 3 | 9 | 9 == 9 true | Return 3 |

Worked example: `lastIndex(new int[]{4, 7, 4, 9, 4}, 9)` checks index 4 (`4`), index 3 (`9`) and returns `3`. `findAll` on target `4` records indices `0`, `2`, and `4`.

## 10. Java implementation
- Production class: `src/main/java/com/dsa/stage04/arrays/ArraySearch.java`
- Unit tests: `src/test/java/com/dsa/stage04/arrays/ArraySearchTest.java`

### Algorithm specification: linearSearch
- **Problem statement:** Return the smallest index `i` where `arr[i] == target`, or `-1` if absent.
- **Input example:** `arr = {4, 7, 4, 9, 4}`, `target = 4`
- **Output example:** `0`
- **Approach:** Scan left to right, compare each element with the target, return immediately on equality.
- **Edge cases:** `null` throws `IllegalArgumentException`; an empty array returns `-1`; searching for values absent from the array returns `-1`; duplicates return the earliest position.

### Algorithm specification: lastIndex
- **Problem statement:** Return the largest index `i` where `arr[i] == target`, or `-1` if absent.
- **Input example:** `arr = {4, 7, 4, 9, 4}`, `target = 4`
- **Output example:** `4`
- **Approach:** Scan right to left and return immediately on equality.
- **Edge cases:** `null` throws `IllegalArgumentException`; an empty array returns `-1`; a single element array returns `0` only when it matches.

### Algorithm specification: contains
- **Problem statement:** Return `true` when `target` occurs at least once in `arr`.
- **Input example:** `arr = {3, 6, 9}`, `target = 6`
- **Output example:** `true`
- **Approach:** Delegate to `linearSearch` and compare the returned index with `-1`.
- **Edge cases:** `null` throws `IllegalArgumentException`; an empty array returns `false`.

### Algorithm specification: findAll
- **Problem statement:** Return every index where `arr[i] == target` in ascending order.
- **Input example:** `arr = {1, 2, 1, 3, 1}`, `target = 1`
- **Output example:** `[0, 2, 4]`
- **Approach:** Scan the full array, append each matching index to an `ArrayList`, return the list.
- **Edge cases:** `null` throws `IllegalArgumentException`; an empty array or a missing target returns an empty list.

## 11. Common mistakes
- Returning `0` to mean "not found", which hides a real match at index `0`.
- Using `==` to compare objects such as `Integer`; this implementation compares primitive `int` values safely, but boxed comparisons need `equals`.
- Forgetting to scan the entire array in `findAll` and stopping at the first duplicate.
- Scanning from the left in a method intended to return the last occurrence.
- Not validating `null` and letting a `NullPointerException` escape.

## 12. Time complexity
- `linearSearch`: O(n) worst case, O(1) best case when the first element matches.
- `lastIndex`: O(n) worst case, O(1) best case when the last element matches.
- `contains`: O(n), identical to `linearSearch`.
- `findAll`: O(n) because the entire array must be inspected; appending to the list is amortised O(1).

## 13. Space complexity
- `linearSearch`, `lastIndex`, `contains`: O(1) auxiliary space.
- `findAll`: O(k) for the returned list where `k` is the number of matches, up to O(n).

## 14. Practice problems
| Problem | Difficulty | Hint |
|---------|------------|------|
| Return the first index of the maximum value in an array. | Easy | Track the best value and update only on a strict greater-than. |
| Count how many elements equal a target without using `findAll`. | Easy | Increment a counter during one scan. |
| Check whether every element of a smaller array appears in a larger array. | Medium | Use `contains` for each element of the smaller array. |
| Find the second occurrence of a target value. | Medium | Count matches and stop when the count reaches two. |
| Given an array, find an index where the value equals the index. | Medium | Scan once and compare `arr[i]` with `i`. |

## 15. Further learning
- [Array Basics: Declaration, Initialisation and Traversal](../01-array-basics/README.md)
- [Insertion and Deletion in Arrays](../02-insertion-and-deletion/README.md)
- [Duplicate Detection](../06-duplicate-detection/README.md)
- [Frequency Counting](../07-frequency-counting/README.md)
