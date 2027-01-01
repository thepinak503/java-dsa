# Flowcharts

## 1. Introduction

A flowchart is a diagram that represents an algorithm using standard shapes connected by arrows. It makes control flow visible at a glance: where a program starts, what it computes, where it makes decisions, and where it ends. Flowcharts are especially helpful for beginners because they separate the logic of a solution from the syntax of any programming language.

## 2. Prerequisites

- [What Is Programming?](../02-what-is-programming/README.md)
- Basic idea of conditions, loops, and variables from [Problem-Solving Fundamentals](../14-problem-solving-fundamentals/README.md).

## 3. Learning objectives

By the end of this topic you will be able to:

1. Recognize the standard flowchart symbols and what each represents.
2. Read a flowchart and predict the output for a given input.
3. Convert a simple algorithm into a flowchart using correct shapes and arrows.
4. Convert a flowchart into pseudocode or Java control flow.
5. Avoid common flowchart errors such as missing arrows and ambiguous decision labels.

## 4. Simple explanation

A flowchart uses a small set of symbols:

| Symbol | Shape | Purpose |
| --- | --- | --- |
| Terminator | Oval or rounded rectangle | Start or end of the algorithm. |
| Process | Rectangle | An action or calculation, such as `sum = sum + i`. |
| Input / Output | Parallelogram | Read data or display a result. |
| Decision | Diamond | A yes/no or true/false question with two outgoing arrows. |
| Connector | Small circle | Joins arrows, usually to avoid crossing lines. |
| Flow line | Arrow | Shows the direction of execution. |

Every flowchart needs exactly one start terminator and at least one end terminator. Arrows show order: follow them from the start. A diamond always has two labeled exits, typically `Yes`/`No` or `True`/`False`. A rectangle has exactly one exit; if you feel the need for two, you actually need a diamond.

Example: decide whether a number is even.

1. Start.
2. Input `n`.
3. Decision: is `n % 2 == 0`?
4. If yes, output "Even"; otherwise output "Odd".
5. End.

Flowcharts are a communication and planning tool, not executable code. They are most useful while designing a solution, explaining it to someone else, or finding a logical mistake before writing code.

## 5. Real-world applications

- **Process documentation**: businesses diagram approval workflows and customer support procedures.
- **Software design**: developers sketch request handling or authentication flows before coding.
- **Education**: flowcharts make loops and branches concrete for new programmers.
- **Debugging**: comparing a flowchart of intended logic with actual code often reveals missing cases.

## 6. Important terminology

| Term | Meaning |
| --- | --- |
| Start terminator | Oval marking where execution begins. |
| End terminator | Oval marking where execution stops. |
| Process box | Rectangle containing an assignment or calculation. |
| Input/output box | Parallelogram for reading input or showing output. |
| Decision diamond | Diamond containing a condition with two labeled branches. |
| Flow line | Arrow connecting shapes in execution order. |
| Loop | A path that returns to an earlier shape, repeating steps. |
| Trace | Following a flowchart with specific input values and recording each shape visited. |

## 7. Internal working

Each shape maps directly to a programming construct:

- Input/output parallelograms map to reading input and printing output.
- Rectangles map to statements such as assignments and method calls.
- Diamonds map to `if`, `else`, `while`, or `for` conditions.
- Arrows returning upward form loops, which become `while` or `for` loops in code.
- A terminator maps to the start of `main` and its final closing brace.

Execution in a flowchart is like following a board game path. At a rectangle, perform the action and follow the single outgoing arrow. At a diamond, evaluate the condition using current variable values, then follow the arrow whose label matches the result. Because loops create cycles, the same shapes can be visited many times with different variable values. Termination is guaranteed only if every loop has a condition that eventually becomes false; a flowchart with a loop and no reachable exit represents an infinite loop.

## 8. Visual representation

Flowchart for printing the sum of numbers from 1 to `n`:

```mermaid
flowchart TD
    A([Start]) --> B[/Input n/]
    B --> C[i = 1, sum = 0]
    C --> D{i <= n?}
    D -- Yes --> E[sum = sum + i]
    E --> F[i = i + 1]
    F --> D
    D -- No --> G[/Output sum/]
    G --> H([End])
```

```text
      ( Start )
          |
       /Input n/
          |
   [ i = 1, sum = 0 ] <---------+
          |                     |
      < i <= n? > -- Yes --> [ sum = sum + i ] --> [ i = i + 1 ]
          |
         No
          |
      /Output sum/
          |
       ( End )
```

## 9. Step-by-step dry run

Trace the sum flowchart with input `n = 4`:

| Step | i | sum | Decision `i <= 4` | Action |
| --- | --- | --- | --- | --- |
| 1 | - | - | - | Start, input `n = 4`. |
| 2 | 1 | 0 | - | Initialize `i = 1`, `sum = 0`. |
| 3 | 1 | 0 | Yes | Add `i`: `sum = 1`. |
| 4 | 2 | 1 | - | Increment `i`; loop back. |
| 5 | 2 | 1 | Yes | Add `i`: `sum = 3`. |
| 6 | 3 | 3 | - | Increment `i`; loop back. |
| 7 | 3 | 3 | Yes | Add `i`: `sum = 6`. |
| 8 | 4 | 6 | - | Increment `i`; loop back. |
| 9 | 4 | 6 | Yes | Add `i`: `sum = 10`. |
| 10 | 5 | 10 | - | Increment `i`; loop back. |
| 11 | 5 | 10 | No | Output `sum = 10`, then end. |

## 10. Java implementation

There is no code for this topic. Flowcharts are a language-independent design notation; the concepts they teach become Java `if` and loop statements in later stages. The only runnable example in this stage is the greeting class described in [Your First Java Program](../11-first-java-program/README.md) (`src/main/java/com/dsa/stage00/hello/HelloWorld.java` with tests in `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java`), whose branching in `greet` corresponds to decision diamonds.

## 11. Common mistakes

- **Using rectangles for decisions**: only a diamond may have two outgoing labeled arrows.
- **Forgetting to update loop variables**: if `i` never changes, the loop never ends.
- **Leaving branches unlabeled**: a diamond's exits must say Yes/No or True/False.
- **Missing an end terminator**: every path must lead to an end.
- **Trying to draw code instead of logic**: flowcharts should stay readable; move repeated detail into a clearly named process box.
- **Multiple arrows entering a process without a connector**: crossing lines confuse readers; use connector circles.

## 12. Time complexity

No code is attached to this topic, so there is nothing to execute. A flowchart itself has no runtime, but it describes the complexity of the algorithm it represents. For example, the summing flowchart visits its loop once per value from 1 to `n`, so it describes an O(n) algorithm: doubling the input roughly doubles the steps. Reading the flowchart's size gives a hint, but actual complexity depends on how many times loop shapes repeat.

## 13. Space complexity

This topic has no code, so there is no algorithmic memory use to measure. A flowchart as a document takes space proportional to the number of shapes drawn. The algorithm it depicts uses a fixed number of variables (`n`, `i`, `sum`), which does not grow with input size, so the represented algorithm has O(1) auxiliary space. Later you will see flowcharts whose shapes store lists or arrays, which require O(n) space.

## 14. Practice problems

| Problem | Difficulty | Hint |
| --- | --- | --- |
| Draw a flowchart to find the larger of two numbers. | Easy | One decision diamond comparing `a` and `b`. |
| Draw a flowchart that outputs "Even" or "Odd" for an input number. | Easy | Use the remainder operator `%`. |
| List the shape used for input, output, process, and decision. | Easy | Parallelogram, parallelogram with output role, rectangle, diamond. |
| Trace the section 8 flowchart with `n = 3` and state the final sum. | Easy | Sum should be 6. |
| Draw a flowchart to compute the factorial of `n` using a loop. | Medium | Initialize `result = 1`, multiply by `i`, increment until `i > n`. |
| Draw a flowchart that reads numbers until 0 is entered and outputs their count. | Medium | Loop back until the input equals 0. |

## 15. Further learning

- Previous topic: [Your First Java Program](../11-first-java-program/README.md)
- Next topic: [Pseudocode](../13-pseudocode/README.md)
- Foundations: [What Is Programming?](../02-what-is-programming/README.md)
- Planning logic: [Problem-Solving Fundamentals](../14-problem-solving-fundamentals/README.md)
