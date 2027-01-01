# Frequency Counting

## 1. Introduction
Frequency counting records how many times each value appears in an array. A map from value to count answers many questions at once: the most common value, whether a value repeats, or the distribution of values. This topic builds a first-seen-ordered frequency map and a helper that returns the highest count, using one linear pass over the input.

## 2. Prerequisites
- Array traversal from [Array Basics](../01-array-basics/README.md).
- Basic use of `Map`, `LinkedHashMap`, and key-value lookup.
- Understanding of boxing between `int` and `Integer` in collections.

## 3. Learning objectives
- Build a frequency map that preserves first-seen key order.
- Increment counts without losing existing keys.
- Compute the maximum frequency, including for empty arrays.
- Distinguish frequency counting from duplicate detection.
- Explain expected time and space costs of hash-based counting.

## 4. Simple explanation
Think of a tally sheet. For each number in the array, find its row on the sheet and add one mark. If the number has no row yet, create one with a single mark. When all numbers are processed, each row tells you a value and how many times it appeared.

The map returned by `frequencyMap` keeps keys in the order they were first seen, which makes output predictable and easy to read. `maxFrequency` reuses that map and returns the largest count. For an empty array the map is empty and `maxFrequency` returns `0`; for an array of all distinct values every count is `1`, so the maximum is `1`.

## 5. Real-world applications
- Counting votes tallied as a list of candidate identifiers.
- Measuring the most common error code in an application log.
- Finding the mode of a set of survey ratings.
- Summarising which products appear most often in a stream of orders.

## 6. Important terminology
- **Frequency:** the number of occurrences of a value.
- **Frequency map:** a map whose keys are array values and whose values are counts.
- **Mode:** the value with the highest frequency.
- **First-seen order:** key order matching the first appearance of each value in the input.
- **Tally:** the running counts stored in the map.

## 7. Internal working
`frequencyMap` creates a `LinkedHashMap<Integer, Integer>`. For each array value, it looks up the current count. If the key is absent (`get` returns `null`), it inserts a count of `1`. Otherwise it inserts `current + 1`. Because a `LinkedHashMap` preserves insertion order, iterating over the result lists values in the order they first appeared. Each array element triggers one lookup and one insertion, which are expected O(1) with a well-distributed hash function.

`maxFrequency` validates the input, builds the map by calling `frequencyMap`, and iterates over its values to find the largest count. Starting from `0` makes an empty map return `0` without a special case. Because counts are positive whenever the map has entries, no negative sentinel is needed.

## 8. Visual representation
```
arr = {4, 1, 4, 2, 1, 4}

value | count     LinkedHashMap order
------+------
  4   |   3       key 4 first seen at index 0
  1   |   2       key 1 first seen at index 1
  2   |   1       key 2 first seen at index 3

maxFrequency(arr) -> 3
```

```mermaid
flowchart LR
    A[Take next value] --> B{Key already in map?}
    B -- no --> C[Put value with count 1]
    B -- yes --> D[Put value with count + 1]
    C --> E[Next element]
    D --> E
    E --> F[Return map]
```

## 9. Step-by-step dry run
Worked example: `frequencyMap(new int[]{4, 1, 4, 2, 1, 4})`.

| Step | Value | Map before | Action | Map after |
|------|-------|------------|--------|-----------|
| 1 | 4 | `{}` | Insert count 1 | `{4=1}` |
| 2 | 1 | `{4=1}` | Insert count 1 | `{4=1, 1=1}` |
| 3 | 4 | `{4=1, 1=1}` | Increment 4 | `{4=2, 1=1}` |
| 4 | 2 | `{4=2, 1=1}` | Insert count 1 | `{4=2, 1=1, 2=1}` |
| 5 | 1 | `{4=2, 1=1, 2=1}` | Increment 1 | `{4=2, 1=2, 2=1}` |
| 6 | 4 | `{4=2, 1=2, 2=1}` | Increment 4 | `{4=3, 1=2, 2=1}` |

Key order stays `4, 1, 2` and the maximum count is `3`.

## 10. Java implementation
- Production class: `src/main/java/com/dsa/stage04/arrays/FrequencyCounter.java`
- Unit tests: `src/test/java/com/dsa/stage04/arrays/FrequencyCounterTest.java`

### Algorithm specification: frequencyMap
- **Problem statement:** Return a map from each distinct value in `arr` to its occurrence count, keeping first-seen key order.
- **Input example:** `{4, 1, 4, 2, 1, 4}`
- **Output example:** `{4=3, 1=2, 2=1}` in first-seen order
- **Approach:** Single pass over the array, inserting `1` for new values and incrementing existing counts in a `LinkedHashMap`.
- **Edge cases:** `null` throws `IllegalArgumentException`; an empty array returns an empty map; single-element arrays produce one key with count `1`; negative values and duplicates of extreme values work normally.

### Algorithm specification: maxFrequency
- **Problem statement:** Return the largest occurrence count among all values in `arr`, or `0` when the array is empty.
- **Input example:** `{1, 2, 1, 3, 1, 2}`
- **Output example:** `3`
- **Approach:** Build the frequency map, scan its values, and track the largest count starting from `0`.
- **Edge cases:** `null` throws `IllegalArgumentException`; empty arrays return `0`; all-distinct arrays return `1`; negative values behave the same as positive ones.

## 11. Common mistakes
- Using `map.get(value) + 1` without checking for `null`, which throws a `NullPointerException` on first sight of a value.
- Replacing an existing count with `1` instead of incrementing it.
- Using a `HashMap` and assuming key order is stable; use `LinkedHashMap` when order matters.
- Confusing the number of distinct values (map size) with the maximum frequency.
- Returning `1` for an empty array from `maxFrequency` instead of `0`.

## 12. Time complexity
- `frequencyMap`: O(n) expected time, one map lookup and update per element.
- `maxFrequency`: O(n) expected time for building the map plus O(d) to scan values, where `d` is the number of distinct values; overall O(n).
- Worst case with pathological hash collisions is O(n^2), though standard `Integer` hashing makes this unrealistic here.

## 13. Space complexity
- `frequencyMap`: O(d) for the returned map, up to O(n) when all values are distinct.
- `maxFrequency`: O(d) for the temporary map built internally, up to O(n).

## 14. Practice problems
| Problem | Difficulty | Hint |
|---------|------------|------|
| Find the mode of an array, returning the smallest value on ties. | Medium | Use the frequency map and compare counts, keeping the smaller key when counts tie. |
| Find the first value whose frequency is exactly one. | Easy | Build the map, then scan the original array and return the first value with count `1`. |
| Determine whether two arrays are anagrams of each other using frequency maps. | Medium | Compare lengths and then compare the two frequency maps for equality. |
| Count how many distinct values appear in an array. | Easy | Return the size of the frequency map. |
| Find the value with the second highest frequency. | Medium | Build a list of entries, sort by count descending, then pick the next distinct count. |

## 15. Further learning
- [Duplicate Detection](../06-duplicate-detection/README.md)
- [Searching in Arrays](../03-searching-in-arrays/README.md)
- [Subarrays](../08-subarrays/README.md)
- [Prefix Sums](../09-prefix-sums/README.md)
