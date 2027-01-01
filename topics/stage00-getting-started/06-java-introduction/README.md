# Introduction to Java

## 1. Introduction

Java is a general-purpose, object-oriented programming language designed around portability, reliability, and readability. First released in 1995 by Sun Microsystems (now maintained by Oracle with an active OpenJDK community), Java remains one of the most widely used languages for backend services, Android apps, and enterprise systems. This topic introduces Java's origins, key properties, editions, and the version used throughout this repository.

## 2. Prerequisites

- [Programming Languages](../05-programming-languages/README.md)
- [Source Code, Compilation and Execution](../04-compilation-and-execution/README.md)

## 3. Learning objectives

By the end of this topic you will be able to:

1. Describe what Java is and the design goals behind it.
2. Explain the phrase "write once, run anywhere".
3. Identify Java's main features: objects, static typing, garbage collection, and libraries.
4. Distinguish Java SE, Java EE, and Java ME, and know what a release version like Java 17 means.
5. Explain why this repository targets Java 17.

## 4. Simple explanation

Java source looks like this:

```java
public class Greeting {
    public static void main(String[] args) {
        System.out.println("Hello from Java");
    }
}
```

The source is compiled to bytecode, which runs on any platform with a Java Virtual Machine. That portability is the origin of Java's slogan, **"Write Once, Run Anywhere"**.

Java's main characteristics:

- **Object-oriented**: programs are organized around classes and objects that bundle data with behavior.
- **Statically typed**: every variable has a declared type checked at compile time.
- **Managed memory**: garbage collection frees unused objects automatically.
- **Rich standard library**: collections, input/output, networking, concurrency, and time utilities ship with the platform.
- **Mature tooling**: compilers, build tools like Maven and Gradle, debuggers, and IDEs are widely available.
- **Backward compatible**: code written for older versions generally still compiles and runs on newer versions.

**Editions** group capabilities by target:

- *Java SE (Standard Edition)*: the core language and libraries you learn in this repository.
- *Java EE / Jakarta EE*: enterprise APIs for web and server applications.
- *Java ME*: legacy edition for small embedded devices.

Java releases appear roughly every six months. Every few years a **Long-Term Support (LTS)** release arrives, such as Java 8, 11, 17, and 21. This repository targets **Java 17**, an LTS release with modern language features and broad support.

## 5. Real-world applications

- **Backend APIs** for banking, retail, and streaming services.
- **Android applications**, which use Java and Kotlin on the Android runtime.
- **Big data systems** such as Apache Kafka and Hadoop ecosystems.
- **Trading platforms** that need predictable performance and strong typing.
- **Teaching**: Java's explicitness makes it popular for data structures and algorithms courses.

## 6. Important terminology

| Term | Meaning |
| --- | --- |
| JVM | Java Virtual Machine, the runtime that executes bytecode. |
| JRE | Java Runtime Environment: JVM plus core libraries for running programs. |
| JDK | Java Development Kit: tools for developing, including the compiler and JRE. |
| Bytecode | Portable intermediate instructions stored in `.class` files. |
| Class | A blueprint defining data (fields) and behavior (methods). |
| Object | An instance of a class created at run time. |
| LTS | Long-Term Support release with extended updates. |
| Standard library | Built-in classes and packages available without extra downloads. |
| `System.out` | The standard output stream used by `println` for console text. |

## 7. Internal working

A Java program begins as `.java` source files. The compiler checks syntax and types and produces `.class` files containing bytecode. At run time, the `java` launcher starts a JVM, which:

1. Loads the main class and referenced classes through class loaders.
2. Verifies bytecode for safety.
3. Executes bytecode, interpreting it at first and compiling frequently used code to native instructions with the JIT compiler.
4. Manages heap memory, allocating objects and reclaiming unreachable ones through garbage collection.

Java code runs inside this managed environment. The JVM isolates programs from raw hardware details, so the same bytecode behaves consistently across operating systems. Note that the JVM itself is platform-specific; only the bytecode is portable.

Java 17 brings several language conveniences used in later topics, including records, switch expressions, text blocks, and pattern matching for `instanceof`. This repository uses only standard Java 17 features so programs remain portable and dependency-free.

## 8. Visual representation

```mermaid
flowchart LR
    A[Greeting.java] -->|javac| B[Greeting.class]
    B --> C[JVM on Windows]
    B --> D[JVM on macOS]
    B --> E[JVM on Linux]
    C --> F[Same program behavior]
    D --> F
    E --> F
```

## 9. Step-by-step dry run

Follow a Java source file from creation to output:

| Step | State | Action |
| --- | --- | --- |
| 1 | `Greeting.java` written | Programmer saves the class with a `main` method. |
| 2 | Source parsed | `javac` checks syntax, types, and class name matching file name. |
| 3 | `Greeting.class` produced | Bytecode written to disk. |
| 4 | JVM started | `java Greeting` loads the class and finds `main`. |
| 5 | `main` executes | `System.out.println` sends text to standard output. |
| 6 | Program ends | JVM exits after `main` returns and non-daemon threads finish. |

## 10. Java implementation

This topic introduces the platform but has no code of its own; it explains the language's background and design. The first runnable example is in [Your First Java Program](../11-first-java-program/README.md), featuring `src/main/java/com/dsa/stage00/hello/HelloWorld.java` and its test `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java`.

## 11. Common mistakes

- **Saying the JVM is platform-independent**: bytecode is portable; JVM implementations are platform-specific.
- **Confusing Java with JavaScript**: they are unrelated languages with similar names.
- **Thinking Java is slow**: modern JVMs with JIT compilation are competitive with native languages for long-running workloads.
- **Ignoring the version**: features from newer Java releases will not compile when targeting Java 17.
- **Believing Java is only for enterprise servers**: it also powers Android apps, embedded systems, and teaching projects.

## 12. Time complexity

No algorithm is attached to this topic, so there is no per-input complexity to state. One practical performance characteristic worth knowing is JVM startup time: every `java` invocation starts a virtual machine, loads classes, and warms up the JIT, which takes a noticeable constant amount of time. For long-running programs this cost is negligible; for short scripts it explains why startup can feel slower than native binaries.

## 13. Space complexity

There is no code in this topic, so no algorithm space usage is analyzed. The JVM reserves memory for its own structures such as class metadata, thread stacks, and the heap. Heap size can be configured with command-line flags when needed. Later topics will measure the extra memory used by individual algorithms and data structures, which is a separate and more important concern for problem solving.

## 14. Practice problems

| Problem | Difficulty | Hint |
| --- | --- | --- |
| State the three Java editions and one target domain for each. | Easy | SE, EE/Jakarta EE, ME. |
| Explain "write once, run anywhere" in two sentences. | Easy | Mention bytecode and the JVM. |
| Name three features of Java that help prevent errors before the program runs. | Easy | Consider static typing, compile-time checks, and managed memory. |
| List two LTS Java versions and explain what LTS means. | Easy | Java 8, 11, 17, or 21. |
| Explain why the JVM must be installed separately for each operating system even though bytecode is portable. | Medium | JVM talks to native system calls. |
| Give two reasons a company might pick Java for a large backend service. | Medium | Tooling, libraries, stability, and team familiarity. |

## 15. Further learning

- Previous topic: [Programming Languages](../05-programming-languages/README.md)
- Next topic: [JDK, JRE and JVM](../07-jdk-jre-jvm/README.md)
- Install your tools: [Installing Java](../08-installing-java/README.md)
- Start coding: [Your First Java Program](../11-first-java-program/README.md)
