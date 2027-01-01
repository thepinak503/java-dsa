# Welcome and Project Overview

## 1. Introduction

Welcome to this Java and Data Structures and Algorithms (DSA) learning repository. This first stage, **Getting Started**, answers the questions every new programmer has before writing serious code: what is programming, how does a computer run a program, what do Java, the JDK, the JRE, and the JVM actually mean, and how do you set up the tools you need? This topic gives you the map of the whole repository and explains how to study each lesson effectively.

## 2. Prerequisites

- Curiosity and persistence; no prior programming experience is assumed.
- A computer where you can install software and open a terminal.
- Patience to read, type code yourself, and make mistakes on purpose.

## 3. Learning objectives

By the end of this topic you will be able to:

1. Describe what this repository contains and how its stages are organized.
2. Locate the production code, test code, and topic documentation for any lesson.
3. Follow a repeatable study routine for each topic.
4. Explain the difference between reading about code and practicing code.

## 4. Simple explanation

Think of this repository as a textbook whose chapters are folders. Every topic has one `README.md` file that teaches the idea in plain language, shows a diagram, walks through an example step by step, and ends with practice problems. Topics that involve real algorithms also have Java source files and automated tests.

The material moves from beginner foundations to advanced data structures and algorithms:

- **Getting Started** (this stage): mindset, tools, the Java platform, and your first program.
- **Core Java and Programming Basics**: variables, types, operators, control flow, methods, arrays, classes and objects.
- **Data Structures**: arrays, linked lists, stacks, queues, hash maps, trees, heaps, graphs, tries, segment trees, disjoint-set unions.
- **Algorithms**: sorting, searching, recursion, greedy, dynamic programming, graph algorithms, and complexity analysis.
- **Practice**: problem-solving patterns that combine the above.

Each topic lives under `topics/<stage-folder>/<number-topic-slug>/README.md`. Java production code lives under `src/main/java/com/dsa/<stage package>/`, and JUnit 5 tests live under `src/test/java/com/dsa/<same package>/`.

## 5. Real-world applications

- **Personal study plan**: the folder structure doubles as a checklist of everything you have covered.
- **Team onboarding**: companies keep similarly structured knowledge bases so new developers can ramp up quickly.
- **Portfolio**: your tests and documented notes demonstrate that you can both implement and explain ideas.

## 6. Important terminology

| Term | Meaning |
| --- | --- |
| Repository | The top-level folder (`java-dsa`) containing all code and documentation. |
| Topic | A single short lesson stored in its own numbered folder. |
| Stage | A group of related topics, such as Getting Started. |
| Production code | Code under `src/main/java` that is compiled into the final program. |
| Test code | Code under `src/test/java` that verifies production behavior. |
| JUnit 5 | The testing framework used to run automated tests in this repository. |
| Maven | The build tool that compiles code and runs tests from the project root. |

## 7. Internal working

The repository is a single Maven module. Maven reads `pom.xml` and knows two important locations:

1. `src/main/java` — production classes are compiled first.
2. `src/test/java` — test classes are compiled against the production classes and the JUnit 5 library, then executed.

Each stage owns a Java package such as `com.dsa.stage00`, and each topic owns a sub-package such as `com.dsa.stage00.hello`. Stages are self-contained: a class in one stage never imports classes from another stage, so you can study any topic independently.

Documentation mirrors the code layout: `topics/` contains one folder per stage, and inside it one folder per topic. The folder numbering (`01`, `02`, ...) reflects the recommended reading order.

## 8. Visual representation

```mermaid
flowchart TD
    A[java-dsa repository] --> B[pom.xml]
    A --> C[src/main/java/com/dsa]
    A --> D[src/test/java/com/dsa]
    A --> E[topics]
    E --> F[stage00-getting-started]
    F --> G[01-welcome-overview/README.md]
    F --> H[11-first-java-program/README.md]
    C --> I[stage00/hello/HelloWorld.java]
    D --> J[stage00/hello/HelloWorldTest.java]
```

A topic folder contains only a `README.md` until the topic needs code. When it does, matching production and test packages appear under `src`.

## 9. Step-by-step dry run

Follow a learner completing the very first lesson:

| Step | Where you are | Action |
| --- | --- | --- |
| 1 | Repository root | Open `topics/stage00-getting-started/01-welcome-overview/README.md` and read sections 1 to 6. |
| 2 | Same file | Study the diagram in section 8 to see how topics map to source folders. |
| 3 | Same file | Trace the dry-run table in section 9. |
| 4 | Repository root | Move to `topics/stage00-getting-started/02-what-is-programming/README.md` and repeat. |
| 5 | Topic 11 | Open `src/main/java/com/dsa/stage00/hello/HelloWorld.java` and match each line to the README. |
| 6 | Topic 11 | Open `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java` and read what each test checks. |
| 7 | End of stage | Answer the practice problems in section 14 without looking back. |

## 10. Java implementation

There is no code for this topic. It is an orientation lesson that explains how the repository is organized; a class or test would add nothing you could execute. The first runnable code appears in [Your First Java Program](../11-first-java-program/README.md), where the class `src/main/java/com/dsa/stage00/hello/HelloWorld.java` and its test `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java` are introduced.

## 11. Common mistakes

- **Skipping the setup topics**: installing Java and learning basic terminal commands first saves hours later.
- **Reading without typing**: passively reading code creates the illusion of understanding; type and run every example.
- **Jumping straight to advanced algorithms**: DSA builds on variables, loops, methods, and arrays.
- **Editing tests to make them pass**: tests describe expected behavior; change your code, not the assertions.
- **Ignoring the folder numbering**: the numbers exist so each topic builds on the previous ones.

## 12. Time complexity

This topic contains no executable code, so there is no algorithm with a time complexity to analyze. The only cost here is human study time. A reasonable pace is one to two topics per sitting, spending more time on topics that include code. Complexity analysis itself is introduced alongside algorithms in later stages, where you will learn to express running time as a function of input size using Big-O notation.

## 13. Space complexity

There is no executable code in this topic, so there is no memory usage to analyze. The documentation itself is plain Markdown text and uses negligible storage. Remember that in later topics, space complexity describes how much extra memory an algorithm needs beyond its input, usually written with Big-O notation such as O(1) or O(n).

## 14. Practice problems

| Problem | Difficulty | Hint |
| --- | --- | --- |
| Draw the folder tree of the repository and label which folders hold docs, production code, and tests. | Easy | Start from `topics/`, `src/main/java/`, and `src/test/java/`. |
| Write down the difference between a topic, a stage, and a package in your own words. | Easy | Topics are lessons; stages group lessons; packages group Java classes. |
| List three goals you want to achieve by finishing this repository. | Easy | Keep them specific and measurable, such as "implement bubble sort from memory". |
| Open the repository in a text editor and locate the first topic that contains Java code. | Easy | Look for a `src/main/java` path mentioned in a README. |
| Design your own weekly study schedule with specific topics assigned to each day. | Medium | Use the topic numbering as the order. |

## 15. Further learning

- Next topic: [What Is Programming?](../02-what-is-programming/README.md)
- Stage roadmap: [How Computers Execute Programs](../03-how-computers-execute-programs/README.md)
- Jump ahead to the first program: [Your First Java Program](../11-first-java-program/README.md)
- Problem-solving mindset: [Problem-Solving Fundamentals](../14-problem-solving-fundamentals/README.md)
