# What Is Programming?

## 1. Introduction

Programming is the act of writing precise instructions that tell a computer what to do. A computer cannot guess intent, so every task must be broken into small, unambiguous steps. This topic explains what a program is, how programs relate to algorithms, what kinds of instructions programming languages provide, and why careful thinking matters more than typing speed.

## 2. Prerequisites

- No prior programming experience.
- Basic familiarity with using a computer (files, folders, keyboard).
- Recommended: read [Welcome and Project Overview](../01-welcome-overview/README.md) first.

## 3. Learning objectives

By the end of this topic you will be able to:

1. Define a program and an algorithm and explain how they differ.
2. Describe the input-process-output model of computing.
3. Recognize the basic building blocks of every program: data, operations, decisions, and repetition.
4. Explain what a bug is and why programs need testing.
5. Trace a small program's behavior step by step.

## 4. Simple explanation

A **program** is a list of instructions written in a language a computer can eventually execute. An **algorithm** is the underlying step-by-step recipe, independent of any programming language. You can describe an algorithm in plain English, in a flowchart, in pseudocode, or in Java; a program is one concrete written form of that algorithm.

Consider how you might average three numbers:

1. Read three numbers `a`, `b`, and `c`.
2. Add them together.
3. Divide the sum by 3.
4. Show the result.

That is an algorithm. Written in Java it becomes a few lines of code. The computer only knows how to do tiny operations such as add two numbers or compare two numbers, so the program must spell everything out.

Most programs follow the **input-process-output** pattern: they receive data (input), transform or compute with it (process), and present or store a result (output).

## 5. Real-world applications

- **Banking apps** apply the same algorithm to millions of transactions: validate input, check the balance, subtract the amount, update records.
- **Navigation apps** run shortest-path algorithms over road networks that are really just graphs.
- **Games** combine physics calculations, rules, and input handling in a loop many times per second.
- **Spreadsheets** apply formulas to cells, which is programming with a visual interface.

## 6. Important terminology

| Term | Meaning |
| --- | --- |
| Program | A concrete set of instructions written in a programming language. |
| Algorithm | A finite, unambiguous sequence of steps that solves a problem. |
| Input | Data a program receives from a user, a file, a network, or another program. |
| Output | Data a program produces, such as text on screen or a saved file. |
| Variable | A named place in memory that stores a value. |
| Statement | One instruction that performs an action. |
| Bug | A mistake in a program that causes incorrect behavior. |
| Debugging | The process of finding and fixing bugs. |
| Source code | The human-readable text of a program. |

## 7. Internal working

When you write a program, you are producing text that describes data and operations:

- **Data** is stored in variables of different types: whole numbers, decimal numbers, characters, text, and true/false values.
- **Operations** transform data: arithmetic, comparison, and logic.
- **Decisions** let the program choose between paths depending on a condition.
- **Repetition** lets the program perform the same steps many times, usually over a collection of values.
- **Abstraction** lets you name a reusable chunk of steps as a function or method.

The key idea is that the computer executes instructions **in order**, one after another, unless a decision or loop changes the flow. Programs that look clever but are ambiguous to a human reader are also ambiguous to the computer. Precision is everything.

## 8. Visual representation

```mermaid
flowchart LR
    A[Input: data enters] --> B[Process: instructions transform data]
    B --> C[Output: result leaves]
    B --> D{More data?}
    D -- yes --> B
    D -- no --> C
```

A typical program repeats processing until all input is handled.

## 9. Step-by-step dry run

Problem: average three numbers 4, 8, and 6.

| Step | State | Action |
| --- | --- | --- |
| 1 | `a = 4, b = 8, c = 6` | Read three input values. |
| 2 | `sum = 4 + 8 + 6 = 18` | Add the three values. |
| 3 | `average = 18 / 3 = 6` | Divide the sum by 3. |
| 4 | `average = 6` | Display the average. |

Running the same steps with 10, 20, and 31 gives `average = 20.333...`. The recipe is identical; only the input changes. This is why algorithms are reusable.

## 10. Java implementation

There is no code for this topic. It defines concepts and vocabulary that every later lesson assumes; showing a full Java program here would require syntax you have not learned yet. The first real program is introduced in [Your First Java Program](../11-first-java-program/README.md), where `src/main/java/com/dsa/stage00/hello/HelloWorld.java` and its test `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java` are linked and explained line by line.

## 11. Common mistakes

- **Confusing an algorithm with a program**: one algorithm can be written in many languages and styles.
- **Assuming the computer understands intent**: "sort the numbers" is not a step; "compare two adjacent numbers and swap them if out of order" is.
- **Ignoring edge cases**: what if all three inputs are zero, or there are no inputs at all?
- **Believing code that runs is correct**: running without errors only means the syntax was acceptable, not that the result is right.
- **Trying to memorize syntax before understanding steps**: solve the problem in plain language first.

## 12. Time complexity

No executable code is attached to this topic, so no specific algorithm is analyzed here. Conceptually, time complexity measures how the number of steps grows as input size grows. Averaging three numbers always takes the same number of steps regardless of their values, which is called **constant time**, written O(1). Averaging a list of `n` numbers requires visiting each number once, giving **linear time**, O(n). You will formalize these ideas in later stages.

## 13. Space complexity

No code exists in this topic to measure. In general, space complexity counts the extra memory used beyond the input. The three-number average needs a few variables, so its extra space is constant, O(1). Processing a list without copying it also needs O(1) extra space, while creating a new list of the same length as the input uses O(n) extra space.

## 14. Practice problems

| Problem | Difficulty | Hint |
| --- | --- | --- |
| Write an algorithm in plain English to decide whether a number is even or odd. | Easy | Divide by 2 and look at the remainder. |
| Describe the input, process, and output of a calculator app. | Easy | Think about buttons pressed and the number shown. |
| Write step-by-step instructions to find the largest of three numbers. | Easy | Compare pairs and keep the current largest value. |
| Explain why two programmers can write different programs that solve the same problem. | Easy | Focus on algorithms versus language and style. |
| Write an algorithm that reverse a word spelled one letter at a time without using a helper tool. | Medium | Think about which letter is read first versus printed first. |
| Find the bug in: "To make tea, boil water, add tea bag, pour water, drink." | Medium | Look at the order of steps. |

## 15. Further learning

- Previous topic: [Welcome and Project Overview](../01-welcome-overview/README.md)
- Next topic: [How Computers Execute Programs](../03-how-computers-execute-programs/README.md)
- Formalizing steps: [Pseudocode](../13-pseudocode/README.md)
- Drawing algorithms: [Flowcharts](../12-flowcharts/README.md)
- Solving method: [Problem-Solving Fundamentals](../14-problem-solving-fundamentals/README.md)
