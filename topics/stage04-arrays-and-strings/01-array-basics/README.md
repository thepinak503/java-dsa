# Array Basics: Declaration, Initialisation and Traversal

## 1. Introduction
An array is a fixed-size, ordered collection of elements of the same type stored in one contiguous block of memory. Every element sits at a numbered position called an index, starting from `0`. Arrays are the foundation of most data-processing code because reading or writing an element by index is a constant-time operation. This topic shows how to declare arrays, initialise them with values, and visit every element safely.

## 2. Prerequisites
- Basic Java syntax: variables, data types, and `for` loops.
- Familiarity with `int` and integer arithmetic.
- No prior data-structure knowledge is required.

## 3. Learning objectives
- Declare and initialise arrays in Java using literals, `new`, and default values.
- Traverse an array with index-based and enhanced `for` loops.
- Compute aggregate values such as a sum without modifying the source array.
- Produce a modified copy of an array so callers keep their original data intact.
- Recognise empty arrays and boundary indices as valid or invalid inputs.

## 4. Simple explanation
Think of an array as a row of numbered lockers. Each locker holds one value of the same kind, and the locker number is its index. You can walk down the row from locker `0` to locker `n - 1` and read each value. Because every locker has a fixed position, opening locker `i` always costs the same effort regardless of how many lockers exist.

Traversal means visiting each element once, in order. Summing values, printing values, and copying an array are all traversals. Updating an element means replacing the value in one locker; to keep the original array unchanged, copy the row first and update the copy.

## 5. Real-world applications
- Daily temperature readings stored as an array and averaged for a monthly summary.
- Pixel rows in an image buffer where each position holds a colour value.
- Score lists for a class where totals and updated copies are computed.
- Sensor readings buffered in memory before analysis.

## 6. Important terminology
- **Element:** one stored value in the array.
- **Index:** zero-based position of an element.
- **Length:** number of elements, available through the `length` field.
- **Traversal:** visiting every element, usually once, in index order.
- **Default value:** zero for `int` elements created with `new int[n]`.
- **Defensive copy:** a new array holding the same values so the original is not mutated.

## 7. Internal working
Java allocates an array object on the heap. The array object stores its length and a contiguous block of slots sized for the element type. For `int[]`, each slot is 4 bytes. The variable you declare holds a reference to that object, not the values themselves. Accessing `arr[i]` reads the reference, checks the index against the length, and fetches the slot at offset `i`. Out-of-range indices throw `ArrayIndexOutOfBoundsException`, which is why library methods validate indices and throw `IllegalArgumentException` for clearly invalid caller input.

Traversal uses an index counter that starts at `0` and stops when it reaches `length - 1` or `length`. An empty array has length `0`, so a traversal loop executes zero times and naturally produces an empty result or zero total.

## 8. Visual representation
```
int[] arr = {4, -2, 9, 4};

 index:   0    1    2    3
        +----+----+----+----+
 value: |  4 | -2 |  9 |  4 |
        +----+----+----+----+
 length = 4
```

```mermaid
flowchart LR
    A[Start at index 0] --> B{index < length?}
    B -- yes --> C[Read arr index]
    C --> D[Process value]
    D --> E[index = index + 1]
    E --> B
    B -- no --> F[Return result]
```

## 9. Step-by-step dry run
Worked example: `sum(new int[]{4, -2, 9, 4})` with `total = 0`.

| Step | Index | Element | Total after step | Action |
|------|-------|---------|------------------|--------|
| 1 | 0 | 4 | 4 | Add `arr[0]` to total |
| 2 | 1 | -2 | 2 | Add `arr[1]` to total |
| 3 | 2 | 9 | 11 | Add `arr[2]` to total |
| 4 | 3 | 4 | 15 | Add `arr[3]` to total |
| 5 | 4 | - | 15 | Index equals length, loop stops |

## 10. Java implementation
- Production class: `src/main/java/com/dsa/stage04/arrays/ArrayBasics.java`
- Unit tests: `src/test/java/com/dsa/stage04/arrays/ArrayBasicsTest.java`

### Algorithm specification: traverse
- **Problem statement:** Return the elements of an `int[]` in index order as a `List<Integer>`.
- **Input example:** `{4, -2, 9, 4}`
- **Output example:** `[4, -2, 9, 4]`
- **Approach:** Validate the array, allocate a list with the same capacity, append each element during a single forward pass.
- **Edge cases:** `null` throws `IllegalArgumentException`; an empty array returns an empty list; duplicates and negative values are preserved.

### Algorithm specification: sum
- **Problem statement:** Compute the arithmetic sum of all elements of an `int[]` as a `long`.
- **Input example:** `{10, -7}` or `{Integer.MAX_VALUE, Integer.MAX_VALUE}`
- **Output example:** `3` or `4294967294`
- **Approach:** Validate the array, accumulate each element into a `long` accumulator, return it.
- **Edge cases:** `null` throws `IllegalArgumentException`; an empty array returns `0`; `long` accumulation avoids overflow when values exceed the `int` range.

### Algorithm specification: updateCopy
- **Problem statement:** Return a new array equal to the input except that `index` holds `newValue`.
- **Input example:** `arr = {3, 1, 4, 1, 5}`, `index = 2`, `newValue = 99`
- **Output example:** `{3, 1, 99, 1, 5}` while the input array is unchanged
- **Approach:** Validate the array and index, copy every element into a new array, overwrite the chosen index, return the copy.
- **Edge cases:** `null` throws `IllegalArgumentException`; negative indices and indices at or beyond `length` throw `IllegalArgumentException`; an empty array rejects every index.

## 11. Common mistakes
- Using `arr.length()` instead of the field `arr.length`.
- Looping with `i <= arr.length`, which reads one element past the end.
- Assuming a modified copy changes the original, or assuming assignment copies arrays when it only copies the reference.
- Confusing zero-initialised arrays with arrays that were never allocated.
- Forgetting that summing many large `int` values can overflow before the result is stored.

## 12. Time complexity
- `traverse`: O(n), one visit per element.
- `sum`: O(n), one addition per element.
- `updateCopy`: O(n), one copy pass plus constant-time index assignment.
- Array allocation alone is O(n).

## 13. Space complexity
- `traverse`: O(n) for the returned list.
- `sum`: O(1), only a scalar accumulator.
- `updateCopy`: O(n) for the returned copy.

## 14. Practice problems
| Problem | Difficulty | Hint |
|---------|------------|------|
| Count how many elements in an array are strictly greater than a given threshold. | Easy | Keep one counter during a single traversal. |
| Return a new array where every element is multiplied by a constant. | Easy | Allocate a result array and fill it by index. |
| Compute the average of an array as a `double`, returning `0.0` for an empty array. | Easy | Reuse the `long` sum before dividing. |
| Determine whether two arrays contain the same values in the same order. | Medium | Compare lengths first, then compare element by element. |
| Swap all elements at even indices with the following odd index when both exist. | Medium | Work on a copy and step by two. |

## 15. Further learning
- [Insertion and Deletion in Arrays](../02-insertion-and-deletion/README.md)
- [Searching in Arrays](../03-searching-in-arrays/README.md)
- [Reversing and Rotating Arrays](../04-reverse-and-rotate/README.md)
- [Prefix Sums](../09-prefix-sums/README.md)
