# Insertion and Deletion in Arrays

## 1. Introduction
Java arrays have a fixed length, so inserting or deleting an element means creating a new array with the required size and copying the unaffected elements into it. Insertion shifts elements to the right to open a gap; deletion shifts elements to the left to close a gap. Understanding these shifts explains why middle insertions and deletions cost linear time and why dynamic collections such as `ArrayList` exist.

## 2. Prerequisites
- Array declaration, initialisation, and traversal from [Array Basics](../01-array-basics/README.md).
- Comfort with `for` loops and index arithmetic.
- Understanding of Java method return values and references.

## 3. Learning objectives
- Insert a value at any valid position, including the start, middle, and end.
- Delete the element at any valid index, including the first and last.
- Return new arrays instead of mutating the caller's array.
- Validate indices and throw `IllegalArgumentException` for invalid input.
- Explain why each operation is O(n) in the worst case.

## 4. Simple explanation
Imagine a queue of numbered seats in a row. To add a new person at seat `index`, everyone from that seat onward moves one seat to the right, and the newcomer sits in the freed seat. Because the row was sized for the old group, you need a slightly longer row, so you rebuild it in a new array. To remove the person at seat `index`, everyone after that seat moves one seat to the left and the row becomes shorter.

Inserting at the end is cheap: nothing shifts, you simply copy everything and place the new value last. Inserting at the start is the most expensive because every existing element moves. Deletion works the same way in reverse, and deleting the only element produces an empty array.

## 5. Real-world applications
- Editing a list of tasks in a simple array-backed editor.
- Adding or removing a seat assignment in a fixed schedule rebuilt for each change.
- Inserting a new sensor identifier into an ordered configuration list.
- Removing an obsolete entry from a small cached array of records.

## 6. Important terminology
- **Capacity:** the length of the backing array, which is fixed once allocated.
- **Insert index:** position where the new value will appear, allowed from `0` to `length` inclusive.
- **Delete index:** position of the element to remove, allowed from `0` to `length - 1`.
- **Right shift:** copying each element to an index one greater.
- **Left shift:** copying each element to an index one less.

## 7. Internal working
For `insertAt(arr, index, value)`, a new array of length `n + 1` is allocated. Elements at positions smaller than `index` keep their indices. The value is placed at `index`. Elements from `index` through `n - 1` are copied to positions one higher. This uses two separate loops so no element is overwritten before it is read, which matters even though the destination is a fresh array.

For `deleteAt(arr, index)`, a new array of length `n - 1` is allocated. Elements before `index` keep their positions. Elements after `index` are copied one position to the left. A single element array becomes an empty array. Because the source array is never written to, the caller can safely reuse it.

## 8. Visual representation
```
insertAt({10, 20, 30}, 1, 99)

source:  [10][20][30]          length 3
dest:    [10][99][20][30]      length 4
              ^
          insert here, 20 and 30 shift right

deleteAt({10, 20, 30, 40}, 1)

source:  [10][20][30][40]      length 4
dest:    [10][30][40]          length 3
              ^
          delete 20, 30 and 40 shift left
```

## 9. Step-by-step dry run
Worked example: `insertAt(new int[]{10, 20, 30}, 1, 99)`.

| Step | Result array | Action |
|------|--------------|--------|
| 1 | `[0, 0, 0, 0]` | Allocate result of length 4 |
| 2 | `[10, 0, 0, 0]` | Copy index 0 from source (`10`) |
| 3 | `[10, 99, 0, 0]` | Write new value at insert index 1 |
| 4 | `[10, 99, 20, 0]` | Copy source index 1 (`20`) to result index 2 |
| 5 | `[10, 99, 20, 30]` | Copy source index 2 (`30`) to result index 3 |

Worked example: `deleteAt(new int[]{10, 20, 30, 40}, 1)` copies `10` to index 0, skips source index 1, copies `30` to result index 1 and `40` to result index 2, yielding `{10, 30, 40}`.

## 10. Java implementation
- Production class: `src/main/java/com/dsa/stage04/arrays/ArrayInsertDelete.java`
- Unit tests: `src/test/java/com/dsa/stage04/arrays/ArrayInsertDeleteTest.java`

### Algorithm specification: insertAt
- **Problem statement:** Return a new array containing all elements of `arr` plus `value` placed at `index`.
- **Input example:** `arr = {10, 20, 30}`, `index = 1`, `value = 99`
- **Output example:** `{10, 99, 20, 30}`
- **Approach:** Allocate `n + 1` slots, copy the prefix, write `value`, then copy the suffix one position to the right.
- **Edge cases:** `null` throws `IllegalArgumentException`; indices below `0` or above `length` throw `IllegalArgumentException`; inserting into an empty array requires `index = 0`; inserting at `length` appends without shifting.

### Algorithm specification: deleteAt
- **Problem statement:** Return a new array equal to `arr` with the element at `index` removed.
- **Input example:** `arr = {10, 20, 30, 40}`, `index = 1`
- **Output example:** `{10, 30, 40}`
- **Approach:** Allocate `n - 1` slots, copy elements before `index`, then copy elements after `index` one position to the left.
- **Edge cases:** `null` throws `IllegalArgumentException`; an empty array has no valid delete index; deleting the only element returns an empty array; negative indices and indices at or beyond `length` throw `IllegalArgumentException`.

## 11. Common mistakes
- Allowing `index == arr.length` for deletion or `index == -1` for insertion.
- Shifting in the wrong direction when working in place, overwriting elements before reading them.
- Returning the same array reference after pretending to resize it; arrays cannot grow in place.
- Forgetting that deleting from an empty array is invalid.
- Using `>=` where `>` is required in the prefix copy loop.

## 12. Time complexity
- `insertAt`: O(n) in all cases because the full array is copied; inserting at the end still costs O(n) with this copy-based API.
- `deleteAt`: O(n) in all cases for the same reason.
- Finding the affected region and validating the index are O(1).

## 13. Space complexity
- `insertAt`: O(n) for the new array of length `n + 1`.
- `deleteAt`: O(n) for the new array of length `n - 1`.
- No auxiliary collections are used beyond the result array.

## 14. Practice problems
| Problem | Difficulty | Hint |
|---------|------------|------|
| Insert a value into a sorted array while keeping it sorted. | Easy | Find the first index where `arr[i] > value`, then reuse `insertAt`. |
| Delete every occurrence of a target value from an array. | Easy | Build a result array containing only elements that differ from the target. |
| Insert a value at every even index of an array. | Medium | Compute the final length first, then place elements with a running destination index. |
| Remove all duplicate values while preserving first occurrence order. | Medium | Combine a seen set with a result buffer, then trim. |
| Merge two sorted arrays into one sorted array. | Medium | Use two pointers and copy the remaining tail. |

## 15. Further learning
- [Array Basics: Declaration, Initialisation and Traversal](../01-array-basics/README.md)
- [Searching in Arrays](../03-searching-in-arrays/README.md)
- [Reversing and Rotating Arrays](../04-reverse-and-rotate/README.md)
- [Duplicate Detection](../06-duplicate-detection/README.md)
