# Source Code, Compilation and Execution

## 1. Introduction

Humans read and write source code; CPUs execute machine code. Bridging that gap requires translation. This topic explains the two classic strategies, compilation and interpretation, how Java combines both with bytecode and the Java Virtual Machine, and the exact commands that turn a `.java` file into a running program.

## 2. Prerequisites

- [How Computers Execute Programs](../03-how-computers-execute-programs/README.md)
- Ability to open a terminal in the project folder (see [Terminal Basics](../10-terminal-basics/README.md)).

## 3. Learning objectives

By the end of this topic you will be able to:

1. Distinguish source code, bytecode, and machine code.
2. Explain the difference between a compiler and an interpreter.
3. Describe the Java toolchain: `javac` compiles `.java` to `.class`, `java` runs `.class`.
4. Compile and run a simple program from the command line.
5. Explain what Maven automates when building a project.

## 4. Simple explanation

**Source code** is the text you write, such as `HelloWorld.java`. It is designed for humans.

A **compiler** translates the entire source file into another form before the program runs. A **interpreter** translates and executes the source line by line while the program runs.

Java uses a hybrid approach:

1. `javac` (the Java compiler) translates `HelloWorld.java` into **bytecode** stored in `HelloWorld.class`.
2. The `java` launcher starts the **JVM** (Java Virtual Machine), which loads the `.class` file and executes the bytecode, translating hot parts into machine code for the host CPU.

This is why the same `.class` file can run on Windows, macOS, and Linux as long as a compatible JVM is installed.

The full workflow for a program:

1. Write source in a `.java` file.
2. Compile it into one or more `.class` files.
3. Run the class whose `main` method should start the program.
4. Read output, fix errors, and repeat.

## 5. Real-world applications

- **Build systems**: Maven and Gradle automate compile-test-package cycles for large codebases.
- **Cross-platform software**: bytecode and virtual machines let one build target many operating systems.
- **Continuous integration**: servers compile and test every change automatically.
- **Deployment**: compiled artifacts such as `.jar` files bundle classes for distribution.

## 6. Important terminology

| Term | Meaning |
| --- | --- |
| Source code | Human-readable program text in a language like Java. |
| Bytecode | Intermediate instructions stored in `.class` files, understood by the JVM. |
| Machine code | Native instructions executed directly by the CPU. |
| Compiler | Program that translates source code into another form ahead of time. |
| Interpreter | Program that executes instructions one at a time as it reads them. |
| `javac` | The Java compiler shipped with the JDK. |
| `java` | The launcher that starts a JVM and runs a class. |
| JIT compiler | Just-In-Time compiler inside the JVM that optimizes hot bytecode to machine code. |
| Classpath | The list of locations where the JVM and compiler search for classes. |
| Maven | A build tool that manages dependencies and runs compile, test, and package steps. |

## 7. Internal working

When you run `javac HelloWorld.java`, the compiler performs several phases: it reads the text, tokenizes it, checks syntax, builds a symbol table, verifies types, and emits bytecode into `HelloWorld.class`. Syntax errors stop this stage and report file name, line number, and a message.

When you run `java HelloWorld`, the launcher starts a JVM, creates a class loader that finds `HelloWorld.class`, verifies the bytecode, and invokes the `main` method. The JVM interprets bytecode initially; methods executed many times are compiled to native machine code by the JIT compiler and cached in memory.

If your class belongs to a package, the class name passed to `java` must be the fully qualified name, and the class file must sit in a matching directory structure. For example, package `com.dsa.stage00.hello` compiles to `com/dsa/stage00/hello/HelloWorld.class`.

Maven standardizes this: `mvn compile` compiles everything under `src/main/java` into `target/classes`, and `mvn test` additionally compiles `src/test/java` and runs JUnit tests.

## 8. Visual representation

```mermaid
flowchart LR
    A[HelloWorld.java source] -->|javac| B[HelloWorld.class bytecode]
    B -->|java launcher| C[JVM]
    C -->|interprets and JIT compiles| D[CPU machine code]
    D --> E[Program output]
```

```text
HelloWorld.java  -->  javac  -->  HelloWorld.class  -->  java  -->  output
```

## 9. Step-by-step dry run

Compile and run the repository's first program from the project root:

| Step | Command | Result |
| --- | --- | --- |
| 1 | `javac -d out src/main/java/com/dsa/stage00/hello/HelloWorld.java` | Creates `out/com/dsa/stage00/hello/HelloWorld.class`. |
| 2 | `java -cp out com.dsa.stage00.hello.HelloWorld` | JVM runs `main` with no arguments; prints `Hello, World!`. |
| 3 | `java -cp out com.dsa.stage00.hello.HelloWorld Ada` | Prints `Hello, Ada!`. |
| 4 | Introduce a missing semicolon in the source | `javac` reports an error with the line number and writes no new class file. |
| 5 | `mvn compile` at project root | Maven compiles all production sources into `target/classes`. |

## 10. Java implementation

There is no code specific to this topic. It describes the toolchain that processes code, not an algorithm you implement. The program used in the dry run lives in `src/main/java/com/dsa/stage00/hello/HelloWorld.java` and is explained fully in [Your First Java Program](../11-first-java-program/README.md), with tests in `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java`.

## 11. Common mistakes

- **Running `java HelloWorld.java` by habit**: some newer launchers accept source files, but the standard flow is compile first, then run the class name.
- **Forgetting the package in the class name**: use `com.dsa.stage00.hello.HelloWorld`, not just `HelloWorld`.
- **Ignoring the `-d` output directory**: without it, class files scatter next to your sources.
- **Confusing compile-time and run-time errors**: syntax and type errors appear at compile time; wrong results and exceptions appear at run time.
- **Editing the `.class` file**: always edit the source and recompile.

## 12. Time complexity

This topic has no algorithmic code, so there is no input-dependent complexity. Compilation time is roughly proportional to the total size of the source files being compiled, plus the cost of resolving referenced classes. Execution time depends on the algorithm in the program, not on the fact that Java uses bytecode. The JIT adds a small warm-up cost that is repaid by faster repeated execution.

## 13. Space complexity

There is no code here to analyze for memory usage. Conceptually, compilation uses memory proportional to the size of the source being compiled, and stores one `.class` file per class (or more for nested classes). The JVM itself consumes a fixed baseline amount of memory for its runtime, plus heap and stack space proportional to what the running program allocates. Later algorithm topics will focus on the extra space a single method needs.

## 14. Practice problems

| Problem | Difficulty | Hint |
| --- | --- | --- |
| Explain in one sentence each what `javac` and `java` do. | Easy | One translates, one executes. |
| Predict the file path of the class file for a class `Greeter` in package `com.example.app` compiled with `-d out`. | Easy | Packages become directories. |
| List two differences between a compiler and an interpreter. | Easy | Consider when translation happens and what errors are reported. |
| Suppose `javac` prints "cannot find symbol". Is this a compile-time or run-time error? | Easy | Symbol resolution happens during compilation. |
| Describe what Maven does when you run `mvn test`. | Medium | It compiles both source trees and runs JUnit. |
| If a `.class` file is created on one operating system, explain why it can run on another. | Medium | Think about bytecode and the JVM. |

## 15. Further learning

- Previous topic: [How Computers Execute Programs](../03-how-computers-execute-programs/README.md)
- Next topic: [Programming Languages](../05-programming-languages/README.md)
- Deeper dive on the runtime: [JDK, JRE and JVM](../07-jdk-jre-jvm/README.md)
- Try it yourself: [Your First Java Program](../11-first-java-program/README.md)
