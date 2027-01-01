# Maximum, Minimum and Second Largest

## 1. Introduction
Finding the largest and smallest value in an array is a classic single-pass scan. Finding the second largest or second smallest value with a strict definition takes a little more care: duplicates of the maximum must not count as the second largest, and arrays without two distinct values must be rejected. This topic implements all four statistics in one pass each using comparison logic that handles the full `int` range.

## 2. Prerequisites
- Linear traversal and index bounds from [Array Basics](../01-array-basics/README.md).
- Comparison operators and boolean conditions in Java.
- Awareness of `Integer.MIN_VALUE` and `Integer.MAX_VALUE`.

## 3. Learning objectives
- Compute the maximum and minimum of an array in a single pass.
- Compute the strict second largest and strict second smallest values.
- Correctly ignore duplicates when determining second values.
- Handle all-negative arrays and extreme `int` values without sentinel bugs.
- Reject empty, null, and insufficiently diverse arrays with clear exceptions.

## 4. Simple explanation
To find the maximum, start by assuming the first element is the largest, then look at each remaining element and replace the champion whenever a bigger value appears. The minimum works the same way with the comparison reversed.

For the second largest, track two champions: the largest so far and the second largest so far. When a new value beats the largest, the old largest becomes the new second largest. When a value is smaller than the largest but bigger than the second largest, it becomes the new second largest. If a value equals the largest, ignore it, because equal values are not strictly second. If no distinct second value ever appears, such as in `{4, 4, 4}` or a single-element array, the answer does not exist and the method throws `IllegalArgumentException`. The second smallest follows the same pattern with the comparisons flipped.

## 5. Real-world applications
- Finding the highest and lowest score in a competition.
- Reporting the top two distinct bids in a simple auction log.
- Finding the slowest and fastest response times while ignoring ties.
- Computing sensor calibration bounds from a batch of readings.

## 6. Important terminology
- **Single pass:** visiting each element once and maintaining running statistics.
- **Strict second largest:** the greatest value strictly smaller than the maximum.
- **Strict second smallest:** the smallest value strictly larger than the minimum.
- **Sentinel:** an initial value used before real data is seen; here `long` sentinels avoid colliding with real `int` values.
- **Distinct values:** different numeric values; duplicates do not create a second place.

## 7. Internal working
`max` and `min` seed the running answer with `arr[0]` and loop from index `1`. This avoids choosing a sentinel at all and handles arrays containing `Integer.MIN_VALUE` or `Integer.MAX_VALUE` naturally.

`secondLargest` uses `long largest = Long.MIN_VALUE` and `long second = Long.MIN_VALUE`. Because every `int` is strictly greater than `Long.MIN_VALUE`, the first element always updates `largest`. For each value:
- If `value > largest`, the previous `largest` is demoted to `second` and `largest` becomes `value`.
- Otherwise, if `value < largest` and `value > second`, `second` becomes `value`.
- Equal values fail both conditions and are skipped.

After the loop, if `second` is still `Long.MIN_VALUE`, no distinct second value exists. `secondSmallest` mirrors this with `Long.MAX_VALUE`. Using `long` means a real array value of `Integer.MIN_VALUE` or `Integer.MAX_VALUE` can never be confused with the sentinel.

## 8. Visual representation
```
arr = {1, 5, 3, 5, 2}

step value  largest  secondLargest
 0   start   -inf     -inf
 1    1       1        -inf
 2    5       5         1
 3    3       5         3
 4    5       5         3   (duplicate ignored)
 5    2       5         3
```

```mermaid
flowchart TD
    A[Read value v] --> B{v > largest?}
    B -- yes --> C[second = largest; largest = v]
    B -- no --> D{v < largest and v > second?}
    D -- yes --> E[second = v]
    D -- no --> F[Ignore value]
    C --> G[Next element]
    E --> G
    F --> G
```

## 9. Step-by-step dry run
Worked example: `secondLargest(new int[]{-2, -5, -1})`.

| Step | Value | Largest before | Second before | Decision | Largest after | Second after |
|------|-------|----------------|---------------|----------|---------------|--------------|
| 1 | -2 | sentinel | sentinel | New largest | -2 | sentinel |
| 2 | -5 | -2 | sentinel | Between second and largest | -2 | -5 |
| 3 | -1 | -2 | -5 | New largest, demote -2 | -1 | -2 |

Result: `-2`, which is the largest value strictly below `-1`.

## 10. Java implementation
- Production class: `src/main/java/com/dsa/stage04/arrays/ArrayStatistics.java`
- Unit tests: `src/test/java/com/dsa/stage04/arrays/ArrayStatisticsTest.java`

### Algorithm specification: max
- **Problem statement:** Return the largest element of a non-empty `int[]`.
- **Input example:** `{3, -1, 7, 7, 2}`
- **Output example:** `7`
- **Approach:** Initialise the answer to `arr[0]`, scan once updating when a larger value is found.
- **Edge cases:** `null` or an empty array throws `IllegalArgumentException`; single-element and all-equal arrays return that value; negative and extreme values work.

### Algorithm specification: min
- **Problem statement:** Return the smallest element of a non-empty `int[]`.
- **Input example:** `{3, -1, 7, 7, 2}`
- **Output example:** `-1`
- **Approach:** Initialise the answer to `arr[0]`, scan once updating when a smaller value is found.
- **Edge cases:** `null` or an empty array throws `IllegalArgumentException`; works for negative values and both `int` extremes.

### Algorithm specification: secondLargest
- **Problem statement:** Return the largest value strictly smaller than the maximum, or throw when no such distinct value exists.
- **Input example:** `{1, 5, 3, 5, 2}`
- **Output example:** `5`
- **Approach:** Single pass tracking `largest` and `second` with `long` sentinels; demote `largest` when a new maximum appears, otherwise update `second` when strictly between.
- **Edge cases:** `null` or empty throws `IllegalArgumentException`; single-element and all-equal arrays throw `IllegalArgumentException`; duplicates of the maximum are ignored; all-negative arrays work; `Integer.MIN_VALUE` can be a valid second largest.

### Algorithm specification: secondSmallest
- **Problem statement:** Return the smallest value strictly larger than the minimum, or throw when no such distinct value exists.
- **Input example:** `{1, 5, 3, 1, 2}`
- **Output example:** `2`
- **Approach:** Single pass tracking `smallest` and `second` with `long` sentinels; demote `smallest` when a new minimum appears, otherwise update `second` when strictly between.
- **Edge cases:** `null` or empty throws `IllegalArgumentException`; single-element and all-equal arrays throw `IllegalArgumentException`; duplicates of the minimum are ignored; `Integer.MAX_VALUE` can be a valid second smallest.

## 11. Common mistakes
- Counting a duplicate of the maximum as the second largest, for example returning `5` from `{5, 5, 1}` instead of `1`.
- Initialising `second` to `Integer.MIN_VALUE`, which breaks when `Integer.MIN_VALUE` is a legitimate answer or when all values are negative.
- Starting loops at index `0` with a sentinel `largest` and forgetting that negative values never beat zero.
- Returning a sentinel or `-1` instead of rejecting arrays without two distinct values.
- Forgetting the `null` and empty checks.

## 12. Time complexity
- `max`: O(n).
- `min`: O(n).
- `secondLargest`: O(n), exactly one pass.
- `secondSmallest`: O(n), exactly one pass.

## 13. Space complexity
- All four methods use O(1) auxiliary space.

## 14. Practice problems
| Problem | Difficulty | Hint |
|---------|------------|------|
| Find the maximum and minimum in a single pass with one method. | Easy | Track two variables in the same loop. |
| Find the third largest distinct value in an array. | Medium | Generalise the two-champion logic to three values, ignoring equals. |
| Find the maximum absolute value in an array. | Easy | Compare `Math.abs((long) value)` to avoid overflow at `Integer.MIN_VALUE`. |
| Count how many elements are strictly greater than the array's average. | Medium | Compute the `long` sum first, then compare with the average. |
| Find the second largest value using sorting, and explain the complexity difference. | Easy | Sorting is O(n log n); scanning is O(n). |

## 15. Further learning
- [Array Basics: Declaration, Initialisation and Traversal](../01-array-basics/README.md)
- [Searching in Arrays](../03-searching-in-arrays/README.md)
- [Duplicate Detection](../06-duplicate-detection/README.md)
- [Kadane's Algorithm](../12-kadanes-algorithm/README.md)
