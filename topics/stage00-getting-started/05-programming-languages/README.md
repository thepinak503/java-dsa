# Programming Languages

## 1. Introduction

A programming language is a formal notation for describing computations. Thousands exist, from raw assembly to expressive high-level languages. This topic surveys how languages are classified: by level of abstraction, by execution model, by programming paradigm, and by type system, and explains where Java fits.

## 2. Prerequisites

- [What Is Programming?](../02-what-is-programming/README.md)
- [Source Code, Compilation and Execution](../04-compilation-and-execution/README.md)

## 3. Learning objectives

By the end of this topic you will be able to:

1. Explain the difference between low-level and high-level languages.
2. Compare compiled, interpreted, and hybrid execution models.
3. Name major programming paradigms and identify Java's primary paradigm.
4. Distinguish static typing from dynamic typing.
5. Explain syntax versus semantics with an example.

## 4. Simple explanation

Programming languages differ along several independent axes.

**Level of abstraction.** Low-level languages such as assembly map closely to CPU instructions and memory addresses. High-level languages such as Java, Python, and C++ use readable names, expressions, and structured control flow, hiding hardware details.

**Execution model.**

- *Compiled*: source is translated to machine code ahead of time, as in C or Rust.
- *Interpreted*: a program reads and executes source directly, as in many scripting languages.
- *Hybrid*: source is compiled to an intermediate form that a virtual machine executes, as Java does with bytecode.

**Paradigm.** A paradigm is a style of organizing code:

- *Procedural*: programs are sequences of steps grouped into functions.
- *Object-oriented*: programs are collections of objects that combine data and behavior.
- *Functional*: programs are built by composing functions, emphasizing immutability.

Java is primarily object-oriented with strong procedural and functional features.

**Type system.** With **static typing**, every variable's type is known at compile time and checked before running, as in Java. With **dynamic typing**, types are checked while the program runs, as in Python. Static typing catches many mistakes earlier.

**Syntax and semantics.** Syntax is the grammar of the language; semantics is the meaning. `int x = 5;` is syntactically valid Java and means "store 5 in a variable named x". `int = x 5;` is invalid syntax even if a reader can guess the intent.

## 5. Real-world applications

- **Web backends** commonly use Java, JavaScript/TypeScript, Python, Go, or C#.
- **Operating systems** are mostly written in C, C++, and Rust for direct hardware control.
- **Data analysis** leans on Python and R for rapid expression.
- **Mobile apps** use Kotlin or Java on Android and Swift on iOS.
- **Embedded systems** favor C, C++, and Rust where memory and timing are tight.

## 6. Important terminology

| Term | Meaning |
| --- | --- |
| High-level language | A language with abstractions far from raw CPU instructions. |
| Assembly language | A human-readable representation of machine instructions. |
| Paradigm | A style or philosophy of structuring programs. |
| Static typing | Types are checked at compile time. |
| Dynamic typing | Types are checked at run time. |
| Syntax | The grammatical rules for valid programs. |
| Semantics | The meaning of a valid program. |
| Garbage collection | Automatic reclamation of memory no longer in use. |
| Compiler error | A problem detected while translating source code. |

## 7. Internal working

Every language ultimately reaches machine instructions, but the path differs.

For a compiled language, the compiler performs translation and optimization before any execution, producing a native binary tied to one instruction set and operating system. For an interpreted language, the interpreter reads each statement and performs the corresponding actions immediately, which is flexible but often slower per operation. For a hybrid language like Java, the compiler checks syntax and types, produces portable bytecode, and the runtime environment handles loading, verification, interpretation, and just-in-time compilation.

Languages also differ in how they manage memory. Manual languages require the programmer to allocate and free memory explicitly. Java uses automatic garbage collection: the runtime tracks which objects are still reachable and reclaims the rest, preventing many memory leaks and dangling pointers at the cost of occasional collection pauses.

## 8. Visual representation

```text
Abstraction spectrum

Low level                                                        High level
Machine code | Assembly | C / Rust | Java / C# | Python / SQL
  hardware                   manual/static              automatic/dynamic
```

```mermaid
flowchart TD
    A[Programming languages] --> B[Level]
    A --> C[Execution]
    A --> D[Paradigm]
    A --> E[Typing]
    B --> B1[Low-level]
    B --> B2[High-level]
    C --> C1[Compiled]
    C --> C2[Interpreted]
    C --> C3[Hybrid bytecode]
    D --> D1[Procedural]
    D --> D2[Object-oriented]
    D --> D3[Functional]
    E --> E1[Static]
    E --> E2[Dynamic]
```

## 9. Step-by-step dry run

Task: add 2 and 3. The same idea appears at three levels of the stack.

| Step | Level | Representation or action |
| --- | --- | --- |
| 1 | Algorithm | "Take two numbers, add them, report the sum." |
| 2 | High-level language | Java expression `int sum = 2 + 3;` — readable, portable, type-checked. |
| 3 | Compilation | `javac` turns the expression into bytecode instructions such as load constants and add. |
| 4 | Runtime | JVM executes bytecode, possibly compiling the hot path to native code. |
| 5 | Hardware | CPU performs an addition instruction in registers and stores the result. |
| 6 | Output | The program prints `5`. |

Each lower level is more concrete and less portable than the one above it.

## 10. Java implementation

There is no code for this topic. It is a conceptual survey of language families and design choices, so a single class could not represent it. Java itself is demonstrated starting in [Your First Java Program](../11-first-java-program/README.md), which walks through `src/main/java/com/dsa/stage00/hello/HelloWorld.java` and its test `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java`.

## 11. Common mistakes

- **Calling Java purely interpreted or purely compiled**: it is a hybrid of compilation to bytecode and runtime execution.
- **Believing one paradigm is always best**: procedural, object-oriented, and functional styles each fit different problems.
- **Equating dynamic typing with weak typing**: Python is dynamically but strongly typed; types are enforced at run time.
- **Thinking a language is only its syntax**: semantics and standard libraries matter just as much.
- **Assuming newer languages are automatically faster**: performance depends on the runtime, the compiler, and the algorithm.

## 12. Time complexity

No executable code belongs to this topic, so there is no time complexity to report for an algorithm. Language choice affects constant factors and startup behavior: interpreted execution usually does more work per operation than optimized native code, while a virtual machine with just-in-time compilation can approach native speed after warm-up. Still, an O(n log n) algorithm in a slow language usually beats an O(n^2) algorithm in a fast one for large inputs.

## 13. Space complexity

This topic has no code, so there is no space complexity specific to it. Language runtime environments differ in memory overhead: interpreted languages and virtual machines keep runtime metadata and automatic memory management structures, while native binaries have smaller fixed overhead. As with time, the algorithm's own space complexity (O(1), O(n), and so on) dominates these fixed costs for large inputs.

## 14. Practice problems

| Problem | Difficulty | Hint |
| --- | --- | --- |
| Classify Java, C, and Python by execution model. | Easy | Compiled, interpreted, or hybrid. |
| Give one example of valid syntax with wrong semantics. | Easy | Think of a formula that compiles but computes the wrong value. |
| Explain the difference between static and dynamic typing in one sentence. | Easy | When are types checked? |
| Name two advantages of garbage collection over manual memory management. | Easy | Safety and programmer effort. |
| Categorize these features of Java: object-oriented, statically typed, hybrid execution. | Easy | One term per axis. |
| A team must ship one program on Windows, macOS, and Linux. Compare compiling separately versus using a bytecode runtime. | Medium | Consider build effort, portability, and startup cost. |

## 15. Further learning

- Previous topic: [Source Code, Compilation and Execution](../04-compilation-and-execution/README.md)
- Next topic: [Introduction to Java](../06-java-introduction/README.md)
- Where bytecode runs: [JDK, JRE and JVM](../07-jdk-jre-jvm/README.md)
- Writing your first program: [Your First Java Program](../11-first-java-program/README.md)
