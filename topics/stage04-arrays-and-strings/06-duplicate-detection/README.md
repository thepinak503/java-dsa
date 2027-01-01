# Duplicate Detection

## 1. Introduction
Duplicate detection answers three related questions about an array: does any value repeat, which value repeats first when scanning left to right, and which values appear more than once. A hash-based set gives expected linear time and works with any integer values, including negative numbers and large ranges. This topic implements all three operations and defines their order semantics precisely.

## 2. Prerequisites
- Array traversal from [Array Basics](../01-array-basics/README.md).
- Basic familiarity with `HashSet`, `Set`, and `List` from `java.util`.
- Understanding of expected vs worst-case hash table behaviour.

## 3. Learning objectives
- Detect whether an array contains any duplicate value.
- Return the first value that repeats during a left-to-right scan.
- Collect all distinct duplicated values in ascending order.
- Explain why set membership is expected O(1) and how that gives expected O(n) scans.
- Handle empty, single-element, duplicate, and negative-value arrays.

## 4. Simple explanation
Walk through the array with an empty notebook of values you have seen. For each value, ask: "Is this already in my notebook?" If it is not, write it down. If it is, you have found a duplicate.

The three methods differ only in when they stop and what they report. `containsDuplicate` can stop at the first repeat and answer `true`. `firstDuplicate` stops at the first repeat and returns that value. `findAllDuplicates` keeps going through the whole array, records every value that repeats at least once, and returns those values sorted ascending. If no duplicate exists, the first two methods return `false` and `-1`, and the last returns an empty list.

## 5. Real-world applications
- Rejecting a batch of uploaded IDs that contains repeated entries.
- Finding the first repeated transaction reference in an event stream.
- Listing all product codes that appear on more than one invoice line.
- Validating that a generated lottery sequence has unique numbers.

## 6. Important terminology
- **Duplicate:** a value that occurs at least twice in the array.
- **First duplicate:** the value whose second occurrence is encountered earliest in a left-to-right scan.
- **Distinct duplicates:** each repeated value reported only once.
- **Seen set:** a `HashSet` holding values already visited.
- **Expected time:** average performance under standard hash distribution assumptions.

## 7. Internal working
`containsDuplicate` and `firstDuplicate` share the same loop. A single `HashSet<Integer> seen` is created. For each value, `seen.add(value)` returns `false` when the value was already present. In `containsDuplicate`, that triggers an immediate `return true`; if the loop ends, the method returns `false`. In `firstDuplicate`, the repeated value is returned immediately; if the loop ends, `-1` is returned. Reporting the repeated value (rather than its index) is the documented contract; an empty or duplicate-free array returns `-1`.

`findAllDuplicates` keeps two sets: `seen` for values already encountered and `duplicates` for values that repeated. On each value, if adding to `seen` fails, the value is added to `duplicates`. The set automatically collapses triple or higher occurrences into one entry. The duplicate set is copied into a list and sorted with `Collections.sort`, giving ascending numeric order independent of hash iteration order.

All methods validate `null` first and throw `IllegalArgumentException`.

## 8. Visual representation
```
arr = {5, 2, 8, 2, 5, 5}

index:      0   1   2   3   4   5
value:      5   2   8   2   5   5
seen:      {5} {5,2} {5,2,8}
repeat:                    ^
                          2 is the first repeated value

containsDuplicate -> true
firstDuplicate    -> 2
findAllDuplicates -> [2, 5]
```

```mermaid
flowchart LR
    A[Take next value] --> B{Already in seen?}
    B -- no --> C[Add value to seen]
    C --> A
    B -- yes --> D[Duplicate found]
    D --> E{Method goal}
    E -- boolean --> F[Return true]
    E -- first --> G[Return value]
    E -- all --> H[Record value and continue]
```

## 9. Step-by-step dry run
Worked example: `findAllDuplicates(new int[]{5, 2, 8, 2, 5, 5})`.

| Step | Value | Seen after step | Duplicates after step | Action |
|------|-------|-----------------|-----------------------|--------|
| 1 | 5 | `{5}` | `{}` | New value, add to seen |
| 2 | 2 | `{5, 2}` | `{}` | New value, add to seen |
| 3 | 8 | `{5, 2, 8}` | `{}` | New value, add to seen |
| 4 | 2 | `{5, 2, 8}` | `{2}` | Already seen, record 2 |
| 5 | 5 | `{5, 2, 8}` | `{2, 5}` | Already seen, record 5 |
| 6 | 5 | `{5, 2, 8}` | `{2, 5}` | Already seen, 5 already recorded |

Sorted output: `[2, 5]`. For `firstDuplicate`, the same scan would stop at step 4 and return `2`.

## 10. Java implementation
- Production class: `src/main/java/com/dsa/stage04/arrays/DuplicateDetection.java`
- Unit tests: `src/test/java/com/dsa/stage04/arrays/DuplicateDetectionTest.java`

### Algorithm specification: containsDuplicate
- **Problem statement:** Return whether any value occurs at least twice in `arr`.
- **Input example:** `{1, 2, 3, 2}`
- **Output example:** `true`
- **Approach:** Scan once, inserting values into a `HashSet`; a failed insertion means a duplicate exists.
- **Edge cases:** `null` throws `IllegalArgumentException`; empty and single-element arrays return `false`; negative and boundary values are compared by value.

### Algorithm specification: firstDuplicate
- **Problem statement:** Return the first value whose repeat is encountered while scanning left to right, or `-1` when no value repeats.
- **Input example:** `{5, 2, 8, 2, 5}`
- **Output example:** `2`
- **Approach:** Scan once with a seen set; the first failed insertion returns that value.
- **Edge cases:** `null` throws `IllegalArgumentException`; empty and unique arrays return `-1`; `{4, 4, 4}` returns `4`; note that `-1` is also a valid array value, so callers needing an unambiguous signal can compare with `containsDuplicate`.

### Algorithm specification: findAllDuplicates
- **Problem statement:** Return every distinct value that appears at least twice, sorted ascending.
- **Input example:** `{5, 2, 8, 2, 5, 5}`
- **Output example:** `[2, 5]`
- **Approach:** Track seen and repeated values in two hash sets, then copy the repeated set to a list and sort it.
- **Edge cases:** `null` throws `IllegalArgumentException`; empty and unique arrays return an empty list; values repeated three or more times appear once; negative duplicates sort before positive ones.

## 11. Common mistakes
- Returning the index of the first duplicate when the contract asks for the value.
- Forgetting to deduplicate repeated values in `findAllDuplicates` so a value occurring three times is listed twice.
- Using nested loops and claiming linear complexity; that approach is O(n^2).
- Modifying the array to mark seen values when negative numbers are present, which corrupts the data.
- Assuming hash sets preserve insertion order for the sorted result; they do not, so sort explicitly.

## 12. Time complexity
- `containsDuplicate`: O(n) expected time, O(1) best case when the first two elements match.
- `firstDuplicate`: O(n) expected time.
- `findAllDuplicates`: O(n) expected scan plus O(d log d) sorting where `d` is the number of distinct duplicates, bounded by O(n log n) worst case if sorting dominates.

## 13. Space complexity
- `containsDuplicate`: O(n) for the seen set in the worst case.
- `firstDuplicate`: O(n) for the seen set.
- `findAllDuplicates`: O(n) for the seen set and duplicates set plus O(d) for the returned list.

## 14. Practice problems
| Problem | Difficulty | Hint |
|---------|------------|------|
| Return the index of the first duplicate value rather than the value itself. | Easy | Store values in a map from value to first index, or check with a set before adding and return `i`. |
| Find the first duplicate when all values lie between `0` and `n - 1`. | Medium | Try marking visited positions by negating values or using cycle detection. |
| Count how many pairs of indices hold equal values. | Medium | Maintain a frequency map; each new occurrence adds its previous count to the answer. |
| Determine whether two arrays share any common value. | Easy | Put one array in a set and scan the other. |
| Remove duplicates from an array while preserving first occurrence order. | Medium | Use a seen set and build a new array of unique values. |

## 15. Further learning
- [Frequency Counting](../07-frequency-counting/README.md)
- [Searching in Arrays](../03-searching-in-arrays/README.md)
- [Array Basics: Declaration, Initialisation and Traversal](../01-array-basics/README.md)
- [Subarrays](../08-subarrays/README.md)
