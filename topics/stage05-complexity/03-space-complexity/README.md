# Space Complexity

## 1. Introduction

Space complexity describes how much memory an algorithm needs as the input size grows. It counts the extra working memory used beyond the input itself, called *auxiliary space*, together with any storage required to represent the input when stated as total space.

A sorting algorithm that rearranges an array in place uses `O(1)` extra space, while one that builds a second copy of the array uses `O(n)`. A recursive algorithm that makes `n` nested calls uses `O(n)` stack space even if it never creates an array, because every call keeps a stack frame alive.

## 2. Prerequisites

- [What Is an Algorithm?](../01-what-is-an-algorithm/README.md)
- [Time Complexity](../02-time-complexity/README.md)
- Basic Java knowledge of arrays, references, and method calls.

## 3. Learning objectives

By the end of this topic you should be able to:

- Distinguish total space from auxiliary space.
- Explain the difference between stack memory and heap memory for simple algorithms.
- Estimate stack depth for recursive methods.
- Analyze the space usage of loops, arrays, strings, and recursive routines.
- Identify when trading space for time is worthwhile.

## 4. Simple explanation

Picture doing homework at a desk. The textbook is the input; scratch paper is the auxiliary space. If you only jot down one running total, your desk needs very little room. If you write down a sorted copy of every page before answering, you need room proportional to the book's size.

In Java:

- An array of `n` integers occupies space proportional to `n`.
- A single `int` counter occupies constant space.
- Each active method call has a stack frame holding its parameters and local variables. Recursion `n` levels deep therefore needs space proportional to `n`.

## 5. Real-world applications

- **Mobile devices** have limited memory and must avoid large temporary buffers.
- **Embedded systems** often operate with kilobytes of RAM, so in-place algorithms matter.
- **Large data processing** may not fit data in memory at once, favoring streaming `O(1)` methods.
- **Deep recursion** can overflow the call stack when depth is large.
- **Caching** deliberately spends `O(n)` space to save repeated computation time.

## 6. Important terminology

| Term | Meaning |
|------|---------|
| Total space | Memory for input plus auxiliary working memory. |
| Auxiliary space | Extra memory used beyond the input. |
| In-place algorithm | Uses `O(1)` auxiliary space, allowing a few variables. |
| Stack frame | Memory for one active method call: parameters, locals, return address. |
| Call stack | Collection of stack frames for currently active calls. |
| Heap | Memory where objects and arrays are stored. |
| Recursion depth | Maximum number of nested active calls at any moment. |
| Space-time tradeoff | Spending more memory to reduce running time, or the reverse. |

## 7. Internal working

Space analysis asks: which allocations depend on input size `n`?

1. **Input storage**: an array parameter of length `n` already exists before the method runs. When reporting auxiliary space, we do not count it.
2. **Local variables**: a fixed number of primitives costs `O(1)`.
3. **New arrays or objects**: allocating an array of length `n` costs `O(n)`; a 2D grid of `n` rows and `m` columns costs `O(n * m)`.
4. **Recursion**: a recursive call creates a new frame that stays alive until it returns. Maximum stack usage equals the maximum depth of active calls. Tail-call elimination is not automatic in Java, so even simple recursion uses stack space.

For example, summing an array iteratively uses one accumulator and one index: `O(1)` auxiliary space. Summing it recursively with `sum(a, index) = a[index] + sum(a, index + 1)` reaches depth `n` before returning, using `O(n)` stack space for the same answer.

## 8. Visual representation

Call stack for recursive summation of `[2, 4, 6]`:

```text
sum(a, 0)  -> waits for sum(a, 1)
  sum(a, 1)  -> waits for sum(a, 2)
    sum(a, 2)  -> waits for sum(a, 3)
      sum(a, 3)  -> returns 0
    returns 6
  returns 10
returns 12
```

```mermaid
flowchart TD
    A["Input array of size n"] --> B{"Any extra allocation?"}
    B -- No --> C["Auxiliary space O(1)"]
    B -- Yes --> D{"Array or object proportional to n?"}
    D -- Yes --> E["Auxiliary space O(n) or more"]
    D -- No --> F{"Recursive calls?"}
    F -- Yes --> G["Auxiliary space O(max depth)"]
    F -- No --> C
```

## 9. Step-by-step dry run

Recursive factorial `factorial(4)`:

| Step | Active call | Local value | Stack depth | Action |
|------|-------------|-------------|-------------|--------|
| 1 | `factorial(4)` | waits for `factorial(3)` | 1 | Push frame |
| 2 | `factorial(3)` | waits for `factorial(2)` | 2 | Push frame |
| 3 | `factorial(2)` | waits for `factorial(1)` | 3 | Push frame |
| 4 | `factorial(1)` | returns 1 | 4 | Base case reached |
| 5 | `factorial(2)` | returns `2 * 1 = 2` | 3 | Pop frame |
| 6 | `factorial(3)` | returns `3 * 2 = 6` | 2 | Pop frame |
| 7 | `factorial(4)` | returns `4 * 6 = 24` | 1 | Pop frame |
| 8 | caller | result 24 | 0 | Stack empty |

Peak stack depth is 4 for `n = 4`, which is `O(n)` auxiliary space. An iterative loop with one running product would stay at depth 1 and use `O(1)`.

## 10. Java implementation

There is no Java class dedicated to this topic. Space complexity is an analysis technique evaluated by inspecting source code and tracing stack frames, not a runtime feature that needs a helper class. The utilities in this stage deliberately use `O(1)` auxiliary space, and their tests verify behavior rather than memory. Hands-on operation counting starts in [Time Complexity](../02-time-complexity/README.md).

A compact comparison to keep in mind:

```text
iterative sum:  O(1) auxiliary space, one accumulator
recursive sum:  O(n) auxiliary space, n active stack frames
copy array:     O(n) auxiliary space, n new elements
grid DP table:  O(rows * columns) auxiliary space
```

## 11. Common mistakes

- **Counting the input array as auxiliary space** when the question asks for extra working memory.
- **Ignoring the recursion stack** because "no arrays were created".
- **Forgetting object overhead** such as wrapper objects inside collections.
- **Assuming `O(1)` space means no variables**; a fixed number of variables is still constant.
- **Confusing in-place with no mutations at all**; in-place allows rearranging the input using constant extra memory.

## 12. Time complexity

Space analysis is not a replacement for time analysis. Allocating an array of length `n` takes `O(n)` time to initialize, and pushing or popping a stack frame takes `O(1)` time per call. For a recursive method of depth `d`, stack allocation contributes `O(d)` time. The two resources are usually analyzed together because a space optimization can increase running time, and caching can decrease time at the cost of space.

## 13. Space complexity

Common auxiliary-space bounds you will meet:

| Pattern | Auxiliary space |
|---------|-----------------|
| Fixed number of scalar variables | `O(1)` |
| One new array of length `n` | `O(n)` |
| Two new arrays of length `n` | `O(n)` |
| 2D table with `n` rows and `m` columns | `O(n * m)` |
| Recursion depth `n` | `O(n)` stack space |
| Recursion depth `log n` | `O(log n)` stack space |

For example, binary search is iterative and uses `O(1)` space, while its recursive version uses `O(log n)` stack space.

## 14. Practice problems

| Problem | Difficulty | Hint |
|---------|------------|------|
| State the auxiliary space of a loop that sums an array using one `long` variable. | Easy | Only one scalar is allocated. |
| State the auxiliary space of a method that reverses an array by creating a new array of the same length. | Easy | Count elements of the new array. |
| Find the peak recursion depth of a method that calls itself with `n - 1` until `n == 0`. | Easy | Depth equals the number of decrements plus the base call. |
| Compare the auxiliary space of iterative and recursive binary search. | Medium | Iterative keeps a few indices; recursive keeps one frame per level. |
| A method builds a `boolean[n][n]` table. State its auxiliary space and explain when it is worth it. | Medium | Consider repeated subproblems versus memory limits. |
| Redesign a recursive algorithm using `O(n)` stack space to use `O(1)` extra space without recursion. | Hard | Replace pending work with an explicit loop or constant number of variables. |

## 15. Further learning

- [Time Complexity](../02-time-complexity/README.md)
- [Big O Notation](../04-big-o-notation/README.md)
- [Common Complexity Classes](../07-common-complexity-classes/README.md)
- [Recursive Complexity and Recurrence Relations](../08-recursive-complexity-and-recurrence-relations/README.md)
- [Choosing the Right Data Structure](../14-choosing-the-right-data-structure/README.md)
