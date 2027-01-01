# Problem-Solving Fundamentals

## 1. Introduction

Programming is mostly problem solving with some typing attached. Before writing code, strong programmers break a problem into inputs, outputs, constraints, and steps, then test their plan against examples and edge cases. This closing topic of the Getting Started stage presents a repeatable process for approaching any algorithm problem.

## 2. Prerequisites

- [What Is Programming?](../02-what-is-programming/README.md)
- [Pseudocode](../13-pseudocode/README.md) and [Flowcharts](../12-flowcharts/README.md) are helpful tools for this topic.
- Recommended: [Your First Java Program](../11-first-java-program/README.md) to see one complete solution.

## 3. Learning objectives

By the end of this topic you will be able to:

1. Restate a problem in terms of input, output, and constraints.
2. Break a large problem into smaller subproblems.
3. Design a correct algorithm and check it against concrete examples.
4. Identify edge cases before coding.
5. Recognize when a brute-force solution is good enough and when to look for a better one.

## 4. Simple explanation

Use a consistent five-step process for every problem:

1. **Understand the problem.** What is given? What must be produced? What are the constraints on size, values, and types? Ask what happens with zero, one, or repeated items.
2. **Work small examples by hand.** Pick a simple input, write the expected output, and notice the pattern you used.
3. **Plan before coding.** Write pseudocode or a flowchart. Decide on variables, loops, and conditions.
4. **Choose a strategy.** Start with the simplest correct approach, often brute force. If the input could be large, consider whether a better approach is needed.
5. **Test and refine.** Run your plan on normal cases, edge cases, and tricky values. Fix the plan before or alongside the code.

For example, consider "find the largest number in a list":

- **Input**: a non-empty list of numbers.
- **Output**: the largest number in the list.
- **Plan**: remember the first number as the current maximum; look at each remaining number; whenever a number exceeds the current maximum, update it; return the remembered maximum.
- **Edge cases**: a single-element list; all numbers negative; duplicates of the maximum.

The concepts of **decomposition** (splitting a problem into subproblems), **pattern recognition** (noticing repeated structures), and **abstraction** (ignoring irrelevant detail) underpin this process. A brute-force solution tries all possibilities directly and is usually easy to verify. An optimal solution is faster or uses less memory but is often harder to derive; you should still begin with brute force to understand the problem and obtain a reference answer.

## 5. Real-world applications

- **Route planning** decomposes a trip into segments and chooses a strategy for each.
- **Debugging incident reports** follows the same steps: understand the symptoms, gather examples, hypothesize, test, and refine.
- **Data cleaning** starts with examples of messy input and explicit rules for edge cases.
- **Interview problems** reward candidates who clarify constraints and test edge cases before coding.

## 6. Important terminology

| Term | Meaning |
| --- | --- |
| Input | The data a solution receives, including its size and value ranges. |
| Output | The required result and its format. |
| Constraint | A limit such as list length, number range, or time budget. |
| Edge case | An unusual but valid input, such as empty, zero, negative, duplicate, or maximum size. |
| Brute force | A straightforward approach that tries all possibilities. |
| Optimal | The best possible asymptotic time or space, or an improvement over brute force. |
| Decomposition | Breaking a problem into smaller, manageable subproblems. |
| Invariant | A condition that remains true throughout an algorithm, such as "max holds the largest value seen so far". |
| Dry run | Tracing an algorithm manually on a concrete input. |

## 7. Internal working

The heart of problem solving is connecting a problem statement to a loop invariant. For "find the maximum", the invariant is: after examining the first `k` elements, `max` equals the largest among them. It is true initially for the first element, and it is preserved on each iteration because if the next element is larger, `max` is updated, otherwise it already is the largest so far. When all elements have been examined, the invariant proves the answer is correct.

This pattern generalizes. Sum problems keep a running total. Counting problems keep a counter. Search problems scan until a condition holds and track where it was found. Before reaching for clever tricks, ask whether a simple scan with a clear invariant solves the problem. Only when the number of operations grows too fast with input size should you think about sorting, hashing, or other techniques you will meet in later stages.

Testing your plan means choosing inputs that exercise every branch: the smallest valid input, typical inputs, and inputs that trigger boundary conditions. Comparing your solution against brute force on random small inputs, as this repository's tests often do, is a reliable way to catch mistakes.

## 8. Visual representation

```mermaid
flowchart TD
    A[Read problem statement] --> B[Identify input, output, constraints]
    B --> C[Work a small example by hand]
    C --> D[Write pseudocode or flowchart]
    D --> E{Simple approach fast enough?}
    E -- Yes --> F[Implement and test]
    E -- No --> G[Look for structure or better algorithm]
    G --> F
    F --> H[Test normal and edge cases]
    H --> I{All tests pass?}
    I -- No --> J[Find counterexample and fix plan]
    J --> D
    I -- Yes --> K[Solution complete]
```

## 9. Step-by-step dry run

Problem: find the largest number in `[3, 7, 2, 9, 7]`.

| Step | Index | Value | max | Action |
| --- | --- | --- | --- | --- |
| 1 | 0 | 3 | 3 | Start with the first element as the maximum. |
| 2 | 1 | 7 | 7 | 7 > 3, update `max` to 7. |
| 3 | 2 | 2 | 7 | 2 is not greater than 7, keep `max`. |
| 4 | 3 | 9 | 9 | 9 > 7, update `max` to 9. |
| 5 | 4 | 7 | 9 | 7 is not greater than 9, keep `max`. |
| 6 | - | - | 9 | No more elements; return 9. |

Edge cases to test: `[5]` returns 5; `[-8, -3, -11]` returns -3; `[4, 4, 4]` returns 4. Notice that initializing `max` to 0 instead of the first element would fail for the all-negative list, which is why edge-case thinking matters.

## 10. Java implementation

There is no code for this topic. It is a method and mindset that applies to every program rather than a single program itself. The first concrete implementation in this stage is the greeting logic in [Your First Java Program](../11-first-java-program/README.md), found in `src/main/java/com/dsa/stage00/hello/HelloWorld.java` with tests in `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java`; the method `greet` is itself a small example of planning input, output, and edge cases before coding.

## 11. Common mistakes

- **Coding immediately**: typing before understanding the problem often leads to rewriting.
- **Ignoring constraints**: an approach that is fast enough for 10 elements may be far too slow for 1,000,000.
- **Testing only the happy path**: always check empty, single-element, negative, duplicate, and boundary inputs.
- **Confusing a brute-force reference with the final solution**: brute force is a correctness baseline; improve it when needed.
- **Changing several things at once while debugging**: change one detail, retest, and use known failing examples.
- **Failing to verify invariants**: if you cannot state what stays true after each iteration, the loop is likely wrong.

## 12. Time complexity

No code is attached to this topic, so there is no implementation to measure. Still, problem solving involves estimating cost early: a single scan of `n` elements, such as finding a maximum, takes O(n) time and is usually the best possible because every element must be inspected at least once. A full dry-run table with `n` rows reflects that cost directly. Later stages teach how to compare approaches such as O(n^2) brute force versus O(n log n) or O(n) solutions.

## 13. Space complexity

This topic has no code, so there is no memory measurement to perform. As a rule of thumb, a scan that keeps a fixed number of variables, like the maximum-finding example, uses O(1) extra space. Approaches that copy the input or store seen elements in a set or map use O(n) extra space. Asking "what extra memory does this plan need as the input grows?" is part of the third step of the problem-solving process.

## 14. Practice problems

| Problem | Difficulty | Hint |
| --- | --- | --- |
| For "count vowels in a word", state the input, output, and three edge cases. | Easy | Consider empty word, all consonants, and uppercase letters. |
| Write pseudocode to find the smallest number in a list. | Easy | Mirror the maximum scan with a `<` comparison. |
| Given `[2, 5, 1, 8]`, trace a scan that computes the sum of even numbers. | Easy | Expected sum is 10. |
| List edge cases for a method that averages a list of numbers. | Medium | Think about empty lists, one element, negatives, and decimal results. |
| Design a brute-force way to check whether a list contains any duplicate and count its comparisons for `n = 4`. | Medium | Compare every pair; count pairs checked. |
| A solution must handle up to 100,000 elements. Decide whether a nested loop over all pairs is acceptable and justify your answer. | Medium | Estimate the order of magnitude of operations. |

## 15. Further learning

- Previous topic: [Pseudocode](../13-pseudocode/README.md)
- Earlier tools: [Flowcharts](../12-flowcharts/README.md)
- See edge cases in real code: [Your First Java Program](../11-first-java-program/README.md)
- Background concepts: [What Is Programming?](../02-what-is-programming/README.md)
- Start of the stage: [Welcome and Project Overview](../01-welcome-overview/README.md)
