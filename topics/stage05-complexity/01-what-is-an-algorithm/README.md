# What Is an Algorithm?

## 1. Introduction

An algorithm is a finite, ordered list of unambiguous instructions that transforms a set of inputs into a desired output. It is the *idea* behind a computation: a recipe that says what to do, step by step, without depending on a particular programming language or computer.

For example, "find the largest number in a list" can be solved by an algorithm that starts with the first number as the current maximum and then compares every remaining number against it. The same algorithm can be written in Java, Python, or on paper, and all three versions describe the same procedure.

## 2. Prerequisites

- Basic Java syntax: variables, `if` statements, `for` and `while` loops, and arrays.
- Comfort reading simple pseudocode.
- Basic arithmetic and comparisons.

## 3. Learning objectives

By the end of this topic you should be able to:

- Define an algorithm and distinguish it from a program.
- List the five classic properties of a good algorithm.
- Describe a simple algorithm using input/output specifications and pseudocode.
- Trace an algorithm by hand and explain why it is correct for a small example.
- Recognize where algorithms appear in everyday software.

## 4. Simple explanation

Think of an algorithm as a cooking recipe. A recipe has ingredients (inputs), a sequence of actions (steps), and a finished dish (output). If two cooks follow the same recipe carefully, they get the same dish even though their kitchens differ.

Consider finding the maximum value in an array:

1. Take the first element and call it `max`.
2. Move through the remaining elements one at a time.
3. If the current element is larger than `max`, replace `max` with it.
4. When no elements remain, return `max`.

Each rule is precise, the process stops after finitely many steps, and it works for any array with at least one element. Those are exactly the qualities we expect from an algorithm.

## 5. Real-world applications

- **Navigation**: shortest-path algorithms compute routes through road networks.
- **Search engines**: ranking and indexing algorithms decide which pages match a query.
- **Banking**: fraud detection scans transactions for unusual patterns.
- **Compression**: ZIP and video codecs use algorithms that remove redundant data.
- **Everyday programming**: sorting a list of names, validating an email address, or merging two files all rely on algorithms.

## 6. Important terminology

| Term | Meaning |
|------|---------|
| Input | Data given to the algorithm before it starts. |
| Output | The result produced after the algorithm finishes. |
| Pseudocode | A language-neutral description of algorithm steps. |
| Correctness | The guarantee that the algorithm produces the right output for every valid input. |
| Finiteness | The algorithm must terminate after a finite number of steps. |
| Definiteness | Every step must be clear and unambiguous. |
| Effectiveness | Every step must be simple enough to carry out in principle. |

## 7. Internal working

Turning a problem into an algorithm usually follows this pipeline:

1. **Understand the problem**: state what is given and what must be returned.
2. **Define the contract**: describe valid inputs, invalid inputs, and expected output.
3. **Design the steps**: break the task into smaller, ordered operations.
4. **Check correctness**: reason about why the steps work and test edge cases.
5. **Analyze efficiency**: estimate time and memory as input size grows.
6. **Implement**: express the steps in a programming language such as Java.

An algorithm is independent of the machine. A *program* is one concrete implementation of an algorithm, written for a specific language and runtime. The same algorithm may have many programs, and one program may accidentally contain extra behavior that the algorithm never specified.

## 8. Visual representation

```mermaid
flowchart TD
    A["Start: read array"] --> B["Set max = first element"]
    B --> C{"More elements?"}
    C -- Yes --> D["Read next element x"]
    D --> E{"x > max?"}
    E -- Yes --> F["Set max = x"]
    E -- No --> C
    F --> C
    C -- No --> G["Return max"]
    G --> H["End"]
```

ASCII sketch of the same idea:

```text
[3, 7, 2, 9, 4]
 ^
max = 3  -> 7 -> 7 -> 9 -> 9  -> output 9
```

## 9. Step-by-step dry run

Input: `[3, 7, 2, 9, 4]`

| Step | Index | Value | currentMax | Action |
|------|-------|-------|------------|--------|
| 1 | 0 | 3 | 3 | Initialize max with the first element |
| 2 | 1 | 7 | 7 | 7 > 3, update max |
| 3 | 2 | 2 | 7 | 2 > 7 is false, keep max |
| 4 | 3 | 9 | 9 | 9 > 7, update max |
| 5 | 4 | 4 | 9 | 4 > 9 is false, keep max |
| 6 | end | - | 9 | No elements left, return 9 |

## 10. Java implementation

There is no Java implementation for this topic. This topic establishes the definition and vocabulary of algorithms, which is conceptual and does not need a library class. The first concrete code in this stage appears in [Time Complexity](../02-time-complexity/README.md), where `OperationCounter` counts the steps performed by search algorithms.

For reference, the maximum-finding algorithm above in pseudocode:

```text
function findMax(a):
    if a is empty: report error
    max = a[0]
    for i from 1 to length(a) - 1:
        if a[i] > max:
            max = a[i]
    return max
```

## 11. Common mistakes

- **Confusing an algorithm with a program**: an algorithm is the method; a program is a specific implementation.
- **Skipping the input contract**: not deciding what happens for empty arrays or invalid data.
- **Assuming one test case proves correctness**: a few examples do not replace reasoning about all inputs.
- **Mixing algorithm design with optimization too early**: correctness comes first, efficiency second.
- **Writing steps that are ambiguous**: "handle the rest" is not an algorithm step.

## 12. Time complexity

An algorithm can be analyzed before it is coded. For the maximum-finding algorithm, every element is examined once, so the number of comparisons grows linearly with the input size `n`: time complexity is `O(n)`. Different algorithms for the same problem can have different complexities; the rest of this stage teaches how to describe and compare them.

## 13. Space complexity

The maximum-finding algorithm stores only a single `max` variable in addition to the input array, so its auxiliary space is `O(1)`. In general, space complexity counts the extra memory an algorithm needs beyond its input, and it depends on how the algorithm is designed.

## 14. Practice problems

| Problem | Difficulty | Hint |
|---------|------------|------|
| Write an algorithm that returns the smallest element in a non-empty array. | Easy | Reuse the maximum scan and flip the comparison. |
| Describe an algorithm that checks whether a string is a palindrome. | Easy | Compare characters from both ends moving inward. |
| Write an algorithm that counts how many times a value appears in an array. | Easy | Keep a counter and scan every element once. |
| Design an algorithm that merges two sorted arrays into one sorted array. | Medium | Use two indices and always take the smaller next value. |
| Describe an algorithm that finds whether a sorted array contains a pair summing to a target. | Medium | Think about two pointers moving toward each other. |

## 15. Further learning

- [Time Complexity](../02-time-complexity/README.md)
- [Space Complexity](../03-space-complexity/README.md)
- [Big O Notation](../04-big-o-notation/README.md)
- [Dry Runs and Debugging](../12-dry-runs-and-debugging/README.md)
- [Problem-Solving Patterns](../15-problem-solving-patterns/README.md)
