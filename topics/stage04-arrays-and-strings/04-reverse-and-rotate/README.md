# Reversing and Rotating Arrays

## 1. Introduction
Reversing an array swaps symmetric elements from the outside in. Rotating an array shifts every element by a fixed number of positions, wrapping the elements that fall off one end to the other. A naive rotation moves one element at a time and repeats the work `k` times; the reversal algorithm reaches the same result in linear time with no extra array beyond the returned copy. This topic compares both approaches.

## 2. Prerequisites
- Index-based array traversal from [Array Basics](../01-array-basics/README.md).
- Ability to copy an array and swap two variables.
- Understanding of the modulo operator `%` for normalising large shifts.

## 3. Learning objectives
- Reverse any inclusive subrange of an array in place using two pointers.
- Implement left rotation with the step-by-step brute-force method.
- Implement left and right rotation in O(n) using three reversals.
- Normalise rotation counts larger than the array length.
- Compare brute and optimal outputs on fixed cases and seeded random inputs.

## 4. Simple explanation
To reverse `{1, 2, 3, 4, 5}`, swap the first and last, then the second and second-last, and stop in the middle: `{5, 4, 3, 2, 1}`. The same idea works on any slice `left..right`.

A left rotation by `k` moves the first `k` elements to the end. Rotating `{1, 2, 3, 4, 5}` left by `2` gives `{3, 4, 5, 1, 2}`. One way is brute force: shift every element left by one position, repeat `k` times. A smarter way uses three reversals: reverse the first `k` elements, reverse the remaining `n - k` elements, then reverse the whole array. Right rotation is the mirror image, or equivalently a left rotation by `n - k`. Rotations wrap around, so rotating by `n` or by `0` leaves the array unchanged.

## 5. Real-world applications
- Rotating a circular buffer or a ring of players taking turns.
- Shifting a schedule so a different starting day becomes first.
- Reversing a sequence of operations for undo playback.
- Reordering pixel rows or signal samples with wrap-around offsets.

## 6. Important terminology
- **In-place reversal:** swapping elements inside the same array without allocating another array.
- **Range reversal:** reversing only indices `left` through `right` inclusive.
- **Left rotation:** moving elements toward smaller indices with wrap-around.
- **Right rotation:** moving elements toward larger indices with wrap-around.
- **Effective shift:** `positions % n`, the only shift that matters after full cycles.
- **Reversal algorithm:** achieving a rotation through three range reversals.

## 7. Internal working
`reverseInPlace(arr, left, right)` keeps two pointers, `low = left` and `high = right`. While `low < high`, it swaps `arr[low]` and `arr[high]`, then moves `low` up and `high` down. When the pointers meet or cross, the range is reversed. Bounds are validated before swapping.

`rotateLeftBrute` copies the input, computes `shift = positions % n`, and repeats `shift` times: save the first element, shift every other element one slot left, place the saved element at the end. Each repetition costs O(n), so the total is O(n * shift), which is O(n^2) when `shift` is close to `n`.

`rotateLeft` copies the input, then applies three reversals: `[0, shift - 1]`, `[shift, n - 1]`, and `[0, n - 1]`. `rotateRight` reverses `[0, n - 1]`, then `[0, shift - 1]`, then `[shift, n - 1]`. Both normalise `shift` and return a new array, leaving the caller's array untouched.

## 8. Visual representation
```
Left rotate {1, 2, 3, 4, 5} by 2 using three reversals

start:            [1, 2, 3, 4, 5]
reverse 0..1:     [2, 1, 3, 4, 5]
reverse 2..4:     [2, 1, 5, 4, 3]
reverse 0..4:     [3, 4, 5, 1, 2]
```

```mermaid
flowchart LR
    A[Copy array and compute shift = k mod n] --> B[Reverse indices 0 to shift-1]
    B --> C[Reverse indices shift to n-1]
    C --> D[Reverse indices 0 to n-1]
    D --> E[Return rotated copy]
```

## 9. Step-by-step dry run
Worked example: `rotateLeft(new int[]{1, 2, 3, 4, 5}, 2)` with `shift = 2`.

| Step | Array state | Action |
|------|-------------|--------|
| 1 | `[1, 2, 3, 4, 5]` | Copy input |
| 2 | `[2, 1, 3, 4, 5]` | Reverse range `0..1` |
| 3 | `[2, 1, 5, 4, 3]` | Reverse range `2..4` |
| 4 | `[3, 4, 5, 1, 2]` | Reverse range `0..4` |

Worked example: `rotateRight(new int[]{1, 2, 3, 4, 5}, 2)` reverses `0..4` to `[5, 4, 3, 2, 1]`, reverses `0..1` to `[4, 5, 3, 2, 1]`, reverses `2..4` to `[4, 5, 1, 2, 3]`.

## 10. Java implementation
- Production class: `src/main/java/com/dsa/stage04/arrays/ArrayRotation.java`
- Unit tests: `src/test/java/com/dsa/stage04/arrays/ArrayRotationTest.java`

### Algorithm specification: reverseInPlace
- **Problem statement:** Reverse the inclusive subrange `left..right` inside `arr`, mutating the array.
- **Input example:** `arr = {1, 2, 3, 4, 5}`, `left = 1`, `right = 3`
- **Output example:** `{1, 4, 3, 2, 5}`
- **Approach:** Swap elements at two pointers moving inward until they meet.
- **Edge cases:** `null` throws `IllegalArgumentException`; out-of-bounds indices throw `IllegalArgumentException`; a single-element range performs no swaps.

### Algorithm specification: rotateLeftBrute
- **Problem statement:** Return a new array obtained by rotating `arr` left by `positions` using repeated one-step shifts.
- **Input example:** `arr = {1, 2, 3, 4, 5}`, `positions = 2`
- **Output example:** `{3, 4, 5, 1, 2}`
- **Approach:** Normalise `positions` modulo length, copy the array, and repeat a full one-step left shift `shift` times.
- **Edge cases:** `null` or negative `positions` throws `IllegalArgumentException`; an empty array returns an empty array; positions equal to or greater than the length wrap via modulo.

### Algorithm specification: rotateLeft
- **Problem statement:** Return a new array obtained by rotating `arr` left by `positions` in linear time.
- **Input example:** `arr = {1, 2, 3, 4, 5}`, `positions = 2`
- **Output example:** `{3, 4, 5, 1, 2}`
- **Approach:** Normalise the shift, copy, reverse the first `shift` elements, reverse the rest, then reverse the whole array.
- **Edge cases:** `null` or negative `positions` throws `IllegalArgumentException`; empty arrays return empty; `shift == 0` returns an unchanged copy.

### Algorithm specification: rotateRight
- **Problem statement:** Return a new array obtained by rotating `arr` right by `positions` using the reversal technique.
- **Input example:** `arr = {1, 2, 3, 4, 5}`, `positions = 2`
- **Output example:** `{4, 5, 1, 2, 3}`
- **Approach:** Normalise the shift, copy, reverse the whole array, reverse the first `shift` elements, then reverse the remaining suffix.
- **Edge cases:** `null` or negative `positions` throws `IllegalArgumentException`; empty arrays return empty; `shift == 0` returns an unchanged copy.

## 11. Common mistakes
- Shifting by `positions` without taking `positions % n`, causing wasted work or an index error.
- Reversing ranges with inclusive/exclusive bounds mixed up, which duplicates or drops one element.
- Mutating the caller's array when the API promises a new array.
- Treating negative rotation counts as right rotation instead of rejecting them.
- Calling reversal helpers on an empty array with indices that are out of bounds.

## 12. Time complexity
- `reverseInPlace`: O(r) where `r` is the range length, at most O(n).
- `rotateLeftBrute`: O(n * shift) = O(n^2) worst case, O(1) when `shift == 0`.
- `rotateLeft`: O(n), three reversals total O(n).
- `rotateRight`: O(n), three reversals total O(n).

## 13. Space complexity
- `reverseInPlace`: O(1) auxiliary space.
- `rotateLeftBrute`, `rotateLeft`, `rotateRight`: O(n) for the returned copy, O(1) extra working space beyond that.

## 14. Practice problems
| Problem | Difficulty | Hint |
|---------|------------|------|
| Check whether one array is a rotation of another of the same length. | Medium | Search the first array inside the second array concatenated with itself. |
| Rotate an array left by `k` using only one reversal-free pass with a temporary array. | Easy | Place each element at `(i - k + n) % n`. |
| Reverse only the elements at even indices. | Medium | Collect even-indexed values, reverse them, then write them back. |
| Find the minimum number of left rotations that restores an array's original order. | Medium | It depends on the period of the sequence; test candidate shifts. |
| Perform a right rotation and a left rotation by the same `k` and verify the array is unchanged. | Easy | Both are inverses when the array and count are valid. |

## 15. Further learning
- [Array Basics: Declaration, Initialisation and Traversal](../01-array-basics/README.md)
- [Insertion and Deletion in Arrays](../02-insertion-and-deletion/README.md)
- [Searching in Arrays](../03-searching-in-arrays/README.md)
- [Difference Arrays](../11-difference-arrays/README.md)
