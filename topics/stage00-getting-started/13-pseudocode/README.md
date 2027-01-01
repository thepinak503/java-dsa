# Pseudocode

## 1. Introduction

Pseudocode is a structured, human-readable description of an algorithm that sits between plain language and real programming code. It uses familiar keywords such as `IF`, `WHILE`, and `RETURN`, but ignores language-specific details like semicolons or type declarations. Writing pseudocode forces you to clarify logic before dealing with syntax, and it translates almost line by line into Java.

## 2. Prerequisites

- [What Is Programming?](../02-what-is-programming/README.md)
- [Flowcharts](../12-flowcharts/README.md) recommended for the decision and loop concepts.

## 3. Learning objectives

By the end of this topic you will be able to:

1. Explain what pseudocode is and why programmers use it.
2. Recognize and write common pseudocode constructs for input, output, assignment, decisions, loops, and methods.
3. Trace pseudocode with concrete values to verify its behavior.
4. Translate pseudocode into Java statements.
5. Avoid ambiguous statements in pseudocode.

## 4. Simple explanation

Pseudocode has no official standard, but most examples share conventions:

| Construct | Typical form | Meaning |
| --- | --- | --- |
| Input | `INPUT n` | Read a value into `n`. |
| Output | `OUTPUT result` | Display `result`. |
| Assignment | `sum <- 0` or `sum = 0` | Store a value in a variable. |
| Decision | `IF condition THEN ... ELSE ... END IF` | Choose between branches. |
| Pre-test loop | `WHILE condition DO ... END WHILE` | Repeat while condition is true. |
| Counted loop | `FOR i <- 1 TO n DO ... END FOR` | Repeat for each value in a range. |
| Collection loop | `FOR EACH x IN list DO ... END FOR` | Visit every element of a collection. |
| Method | `FUNCTION name(params) ... RETURN value END FUNCTION` | Named reusable block. |

Example: find the largest value in a non-empty list.

```text
FUNCTION findMax(list)
    max <- list[0]
    FOR EACH value IN list DO
        IF value > max THEN
            max <- value
        END IF
    END FOR
    RETURN max
END FUNCTION
```

Notice there are no Java types, no braces, and no semicolons, yet the logic is completely unambiguous. That is the goal of good pseudocode: any programmer could translate it into their language of choice and get the same behavior.

Good pseudocode uses descriptive names, indentation to show nesting, and one action per line. It avoids vague phrases like "process the list" or "handle the error" unless a later expansion defines them.

## 5. Real-world applications

- **Technical interviews**: candidates often write pseudocode on a whiteboard before coding.
- **Algorithm textbooks and research papers**: algorithms are published in pseudocode so readers can implement them in any language.
- **Team communication**: discussing logic in pseudocode removes arguments about syntax.
- **Planning before coding**: a short pseudocode sketch catches logic errors faster than debugging compiled code.

## 6. Important terminology

| Term | Meaning |
| --- | --- |
| Pseudocode | Structured informal description of an algorithm without language syntax. |
| Assignment | Storing a value into a variable, written `<-` or `=`. |
| Control structure | Constructs that alter flow: decisions, loops, and method calls. |
| Precondition | What must be true before a method is called, such as a list being non-empty. |
| Postcondition | What is guaranteed after the method finishes, such as returning the largest element. |
| Trace table | A table recording variable values after each line during a dry run. |
| Dry run | Manually executing an algorithm step by step with sample data. |
| Infinite loop | A loop whose condition never becomes false. |

## 7. Internal working

Each pseudocode construct corresponds to a Java construct:

- `INPUT x` becomes reading a value from `System.in` or a method parameter.
- `OUTPUT x` becomes `System.out.println(x)`.
- `x <- expr` becomes `x = expr;`.
- `IF ... THEN ... ELSE ... END IF` becomes `if (...) { ... } else { ... }`.
- `WHILE ... DO ... END WHILE` becomes `while (...) { ... }`.
- `FOR i <- 1 TO n DO` becomes `for (int i = 1; i <= n; i++) { ... }`.
- `FOR EACH x IN list DO` becomes `for (Type x : list) { ... }`.
- `FUNCTION f(...) RETURN v` becomes a method with a return type.

The critical discipline is that every line in pseudocode must have a deterministic meaning. "Find the maximum" hides an algorithm; `IF value > max THEN max <- value` shows it. When you write pseudocode before coding, you are really deciding the exact sequence of comparisons, assignments, and loop updates. Translating afterward becomes mechanical, and any bug is usually a logic bug you can already see in the pseudocode rather than a syntax mistake.

## 8. Visual representation

```text
Pseudocode for linear search

FUNCTION linearSearch(list, target)
    FOR i <- 0 TO LENGTH(list) - 1 DO
        IF list[i] = target THEN
            RETURN i
        END IF
    END FOR
    RETURN -1
END FUNCTION

Java counterpart

static int linearSearch(int[] list, int target) {
    for (int i = 0; i < list.length; i++) {
        if (list[i] == target) {
            return i;
        }
    }
    return -1;
}
```

```mermaid
flowchart LR
    A[Plain language idea] --> B[Pseudocode] --> C[Java code] --> D[Tests]
    B --> E[Dry run and fix logic early]
```

## 9. Step-by-step dry run

Trace `linearSearch(list = [4, 9, 2, 7], target = 2)`:

| Step | i | list[i] | Comparison | Action |
| --- | --- | --- | --- | --- |
| 1 | 0 | 4 | 4 = 2? No | Continue loop. |
| 2 | 1 | 9 | 9 = 2? No | Continue loop. |
| 3 | 2 | 2 | 2 = 2? Yes | Return index 2. |

Trace the same pseudocode with `target = 5`:

| Step | i | list[i] | Comparison | Action |
| --- | --- | --- | --- | --- |
| 1 | 0 | 4 | 4 = 5? No | Continue loop. |
| 2 | 1 | 9 | 9 = 5? No | Continue loop. |
| 3 | 2 | 2 | 2 = 5? No | Continue loop. |
| 4 | 3 | 7 | 7 = 5? No | Loop ends after index 3. |
| 5 | - | - | - | Return -1 to signal not found. |

## 10. Java implementation

There is no code for this topic. Pseudocode is a planning notation that exists precisely so you do not need a compiler; the linear search shown above is translated to Java in later stages when arrays and loops are taught. The first executable code in this stage is in [Your First Java Program](../11-first-java-program/README.md), covering `src/main/java/com/dsa/stage00/hello/HelloWorld.java` and `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java`.

## 11. Common mistakes

- **Hiding work in vague verbs**: "sort the list" assumes an algorithm; write the steps you intend to use.
- **Mixing languages inconsistently**: pick one style and stick to it within a document.
- **Forgetting loop termination**: ensure the loop variable changes toward the exit condition.
- **Off-by-one ranges**: decide early whether indexes start at 0 or 1 and state it.
- **Skipping edge cases**: what should happen for an empty list or a missing target?
- **Never tracing**: pseudocode that looks right can still contain logic errors; always dry run it.

## 12. Time complexity

No code is attached to this topic, so there is no program to measure. Pseudocode still lets you estimate complexity before coding: linear search checks up to `n` elements for a list of size `n`, so it runs in O(n) time in the worst case, while a successful search at the first position takes O(1). Counting how many times the lines inside a loop execute is the basic skill behind complexity analysis, which later topics formalize.

## 13. Space complexity

There is no executable code in this topic to measure for memory. The linear search pseudocode stores only the loop index `i`, so it uses O(1) extra space regardless of list size. The `findMax` example similarly keeps one variable `max`, also O(1). Recognizing that an algorithm uses no data structures that grow with input is the first step toward writing constant-space solutions.

## 14. Practice problems

| Problem | Difficulty | Hint |
| --- | --- | --- |
| Write pseudocode that outputs the larger of two numbers. | Easy | Compare with an `IF`, then output. |
| Translate `FOR i <- 1 TO 5 DO OUTPUT i END FOR` into expected output. | Easy | Numbers 1 through 5, one per line. |
| Write pseudocode for the sum of all elements in a list. | Easy | Start `sum <- 0`, loop, add, return. |
| Dry run your sum pseudocode on `[3, 1, 4]`. | Easy | Final sum is 8. |
| Write pseudocode that counts how many even numbers are in a list. | Medium | Use the remainder operator and a counter. |
| Write pseudocode for binary search on a sorted list and dry run it on `[1, 3, 5, 7, 9]` searching for 7. | Medium | Maintain `low`, `high`, and `mid`. |

## 15. Further learning

- Previous topic: [Flowcharts](../12-flowcharts/README.md)
- Next topic: [Problem-Solving Fundamentals](../14-problem-solving-fundamentals/README.md)
- Conceptual background: [What Is Programming?](../02-what-is-programming/README.md)
- From idea to code: [Your First Java Program](../11-first-java-program/README.md)
