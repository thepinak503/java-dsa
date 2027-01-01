# Subarrays

## 1. Introduction
A subarray is a contiguous slice of an array identified by a start index and an end index. An array of length `n` has `n * (n + 1) / 2` non-empty subarrays. This topic counts subarrays, generates every subarray for small inputs, and computes the sum of a range by brute force. These building blocks lead directly to prefix sums and Kadane's algorithm.

## 2. Prerequisites
- Array indexing and loops from [Array Basics](../01-array-basics/README.md).
- Nested loops and understanding of inclusive index ranges.
- Multiplication and integer arithmetic with `long` for counts.

## 3. Learning objectives
- Compute the number of non-empty contiguous subarrays from the array length.
- Generate all subarrays in a deterministic order using nested loops.
- Compute a subarray sum by direct iteration.
- Validate subarray bounds and reject invalid ranges.
- Explain the difference between a subarray and a subsequence.

## 4. Simple explanation
A subarray is any uninterrupted block of an array. In `{1, 2, 3}`, the subarrays are `{1}`, `{1, 2}`, `{1, 2, 3}`, `{2}`, `{2, 3}`, and `{3}`. Choose a start index, then choose an end index at or after the start, and the elements between them form a subarray.

Why are there `n * (n + 1) / 2` of them? There are `n` choices for start `0`, `n - 1` for start `1`, down to `1` for the last element, and that sum is `n * (n + 1) / 2`. Generating them with two nested loops matches this count exactly: the outer loop fixes the start, the inner loop extends the end one step at a time. A subsequence, by contrast, may skip elements; subarrays may not.

## 5. Real-world applications
- Analysing every contiguous window of stock prices for a trading rule.
- Computing total rainfall over every consecutive range of days.
- Checking all contiguous segments of a signal for a pattern.
- Evaluating contiguous memory regions in an image buffer.

## 6. Important terminology
- **Subarray:** contiguous slice defined by inclusive `left` and `right` indices.
- **Subsequence:** ordered selection that may skip elements, not necessarily contiguous.
- **Inclusive range:** both endpoints belong to the subarray.
- **Non-empty subarray:** a subarray with `left <= right` and length at least one.
- **Brute-force sum:** adding elements one by one across the range.

## 7. Internal working
`countSubarrays(n)` applies the closed form `(long) n * (n + 1) / 2`. Casting to `long` before multiplying prevents overflow for large `n`. Negative lengths are rejected.

`generateAllSubarrays` uses two nested loops. The outer loop sets `start` from `0` to `n - 1`. The inner loop sets `end` from `start` to `n - 1`. For each pair, a new array of length `end - start + 1` is allocated and filled from `arr[start]` through `arr[end]`. The order is: all subarrays starting at `0` from shortest to longest, then all starting at `1`, and so on. Empty input yields an empty list because the outer loop never runs.

`sumBrute(arr, left, right)` validates that the array is non-null and that `0 <= left <= right < n`, then accumulates `arr[left]` through `arr[right]` into a `long`. This costs O(r - l + 1) per call, which becomes expensive when called for every possible range; prefix sums remove that repeated work.

## 8. Visual representation
```
arr = {1, 2, 3}

start 0:  [1]  [1, 2]  [1, 2, 3]
start 1:       [2]     [2, 3]
start 2:               [3]

total subarrays = 3 + 2 + 1 = 6 = 3 * 4 / 2
```

```mermaid
flowchart TD
    A[Set start = 0] --> B{start < n?}
    B -- yes --> C[Set end = start]
    C --> D{end < n?}
    D -- yes --> E[Copy arr start..end into new array]
    E --> F[end = end + 1]
    F --> D
    D -- no --> G[start = start + 1]
    G --> B
    B -- no --> H[Return list of subarrays]
```

## 9. Step-by-step dry run
Worked example: `generateAllSubarrays(new int[]{1, 2, 3})`.

| Step | Start | End | Subarray produced | Action |
|------|-------|-----|-------------------|--------|
| 1 | 0 | 0 | `[1]` | Copy indices 0..0 |
| 2 | 0 | 1 | `[1, 2]` | Copy indices 0..1 |
| 3 | 0 | 2 | `[1, 2, 3]` | Copy indices 0..2 |
| 4 | 1 | 1 | `[2]` | Copy indices 1..1 |
| 5 | 1 | 2 | `[2, 3]` | Copy indices 1..2 |
| 6 | 2 | 2 | `[3]` | Copy indices 2..2 |

Worked example: `sumBrute(new int[]{2, -1, 5, 3}, 1, 2)` adds `arr[1] = -1` and `arr[2] = 5` to get `4`.

## 10. Java implementation
- Production class: `src/main/java/com/dsa/stage04/arrays/SubarrayUtils.java`
- Unit tests: `src/test/java/com/dsa/stage04/arrays/SubarrayUtilsTest.java`

### Algorithm specification: countSubarrays
- **Problem statement:** Return the number of non-empty contiguous subarrays for an array of length `n`.
- **Input example:** `n = 3`
- **Output example:** `6`
- **Approach:** Compute `n * (n + 1) / 2` using `long` arithmetic.
- **Edge cases:** `n = 0` returns `0`; negative `n` throws `IllegalArgumentException`; large `n` avoids `int` overflow because of the `long` cast.

### Algorithm specification: generateAllSubarrays
- **Problem statement:** Return every non-empty contiguous subarray of `arr` as newly allocated arrays, ordered by start index and then end index.
- **Input example:** `{1, 2, 3}`
- **Output example:** `[[1], [1, 2], [1, 2, 3], [2], [2, 3], [3]]`
- **Approach:** Nested loops over start and end, copying the inclusive slice into a new array for each pair.
- **Edge cases:** `null` throws `IllegalArgumentException`; an empty array returns an empty list; single-element arrays return one subarray; negative values are copied as-is.

### Algorithm specification: sumBrute
- **Problem statement:** Return the sum of `arr[left..right]` computed by direct iteration.
- **Input example:** `arr = {2, -1, 5, 3}`, `left = 1`, `right = 2`
- **Output example:** `4`
- **Approach:** Validate the range, loop from `left` to `right` inclusive accumulating into a `long`.
- **Edge cases:** `null` throws `IllegalArgumentException`; negative `left`, `left > right`, or `right >= length` throws `IllegalArgumentException`; an empty array has no valid range; single-element ranges return that element.

## 11. Common mistakes
- Confusing `n * (n + 1) / 2` with `n^2`; forgetting that the order of endpoints does not matter.
- Computing `n * (n + 1)` in `int` before dividing, which can overflow.
- Using `end < start` in the inner loop so empty subarrays or wrong ranges appear.
- Treating a subsequence as a subarray; `{1, 3}` is not a subarray of `{1, 2, 3}`.
- Returning shared backing arrays from `generateAllSubarrays` so modifying one result corrupts another.

## 12. Time complexity
- `countSubarrays`: O(1).
- `generateAllSubarrays`: O(n^2) subarrays, with O(n^2) total element copies across varying subarray lengths? Element copies sum to O(n^3); loop iterations are O(n^2). Stated precisely: O(n^3) copying work without structural sharing, O(n^2) subarrays.
- `sumBrute`: O(r - l + 1), at most O(n).

## 13. Space complexity
- `countSubarrays`: O(1).
- `generateAllSubarrays`: O(n^3) total stored integers across all subarrays generated, in addition to O(n^2) list entries; for small `n` only.
- `sumBrute`: O(1) auxiliary space.

## 14. Practice problems
| Problem | Difficulty | Hint |
|---------|------------|------|
| Count subarrays of length exactly `k`. | Easy | If `k > n` the answer is `0`, otherwise `n - k + 1`. |
| Count subarrays whose sum is zero using nested loops for small `n`. | Medium | Extend the end index while maintaining a running sum. |
| Find the maximum sum among all subarrays using a brute-force double loop. | Medium | Keep a running sum for each start index; this prepares you for Kadane's algorithm. |
| Count subarrays that start and end with the same value. | Medium | For each pair `i <= j` with equal values, count one. |
| Print all subarrays of even length. | Easy | Reuse the nested loops and check `(end - start + 1) % 2 == 0`. |

## 15. Further learning
- [Prefix Sums](../09-prefix-sums/README.md)
- [Suffix Sums](../10-suffix-sums/README.md)
- [Difference Arrays](../11-difference-arrays/README.md)
- [Kadane's Algorithm](../12-kadanes-algorithm/README.md)
