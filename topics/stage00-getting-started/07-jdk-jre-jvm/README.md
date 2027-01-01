# JDK, JRE and JVM

## 1. Introduction

Three acronyms appear constantly in Java discussions: JDK, JRE, and JVM. They describe nested layers of the platform: the JVM runs bytecode, the JRE bundles the JVM with core libraries for running applications, and the JDK adds development tools such as the compiler. This topic untangles the three and explains what each contains and when you need it.

## 2. Prerequisites

- [Introduction to Java](../06-java-introduction/README.md)
- [Source Code, Compilation and Execution](../04-compilation-and-execution/README.md)

## 3. Learning objectives

By the end of this topic you will be able to:

1. Define JDK, JRE, and JVM and state their relationship.
2. List the key components inside each layer.
3. Explain why developers install a JDK while end users historically needed only a JRE.
4. Describe how a JVM loads, verifies, and executes a class.
5. Choose the right command-line tool for compiling versus running.

## 4. Simple explanation

Think of three nested boxes:

- **JVM (Java Virtual Machine)** is the engine that executes bytecode. It is an abstract specification; each operating system has implementations such as HotSpot. It knows nothing about `.java` source files.
- **JRE (Java Runtime Environment)** is the JVM plus the core class library (the standard classes your program calls, such as `String` and `System`) and configuration. It is everything needed to *run* a Java application.
- **JDK (Java Development Kit)** is the JRE plus development tools: `javac` the compiler, launchers, a debugger, documentation tools, and utilities for packaging applications. It is everything needed to *build* and run Java applications.

So the containment is:

```text
JDK = JRE + development tools
JRE = JVM + core libraries + configuration
```

When you install Java to learn programming, you install a JDK. Modern JDK distributions usually no longer ship a separate JRE folder; you can create a trimmed runtime for deployment if needed. What matters conceptually is the layering.

## 5. Real-world applications

- **Developer machines** have a JDK installed, often several versions managed by a version manager.
- **Servers** may run container images with either a full JDK or a smaller custom runtime built for the application.
- **CI pipelines** use a JDK to compile and test code, then package artifacts.
- **Desktop and Android tools** bundle or require a JDK to build projects.

## 6. Important terminology

| Term | Meaning |
| --- | --- |
| JVM | Abstract machine that executes Java bytecode. |
| JRE | Runtime environment: JVM plus standard libraries. |
| JDK | Development kit: JRE plus compiler and tools. |
| HotSpot | The default JVM implementation in OpenJDK builds. |
| Class loader | JVM component that finds and loads classes. |
| Bytecode verifier | JVM component that checks class files for safety. |
| JIT compiler | JVM component that compiles hot bytecode into native code. |
| `JAVA_HOME` | Environment variable pointing to the installed JDK directory. |
| `PATH` | Environment variable listing directories searched for commands like `java` and `javac`. |
| Classpath | Locations the JVM searches for `.class` files and libraries. |

## 7. Internal working

When you run `java com.example.Main`, the launcher starts a JVM. The JVM performs class loading in stages: bootstrap classes from the core library are loaded by the bootstrap loader, then application classes from the classpath by the application loader. Each loaded class is linked and its bytecode verified so it cannot perform unsafe memory operations. Static initializers run when the class is first actively used.

Execution starts at `public static void main(String[] args)`. The JVM interprets bytecode instructions, and methods that run frequently are compiled by the JIT compiler into optimized native machine code. Meanwhile, the garbage collector runs in the background to reclaim heap objects that are no longer reachable.

The JDK wraps this runtime with tools:

- `javac` compiles `.java` files into `.class` files.
- `java` launches a JVM and runs a main class.
- `jar` packages classes and resources into an archive.
- `javadoc` generates HTML documentation from source comments.
- `jshell` offers an interactive Java REPL for quick experiments.

## 8. Visual representation

```mermaid
flowchart TB
    subgraph JDK[JDK - Development Kit]
        subgraph JRE[JRE - Runtime Environment]
            subgraph JVM[JVM - Virtual Machine]
                CL[Class loader]
                VF[Bytecode verifier]
                EX[Interpreter and JIT]
                GC[Garbage collector]
            end
            LIB[Core class library]
        end
        DEV[javac, jar, javadoc, jshell, debugger]
    end
```

```text
+---------------------------------------------------+
| JDK                                               |
|  +---------------------------------------------+  |
|  | JRE                                         |  |
|  |  +----------------------+  +-------------+  |  |
|  |  | JVM                  |  | Core        |  |  |
|  |  | loader, verifier,    |  | libraries   |  |  |
|  |  | JIT, GC              |  |             |  |  |
|  |  +----------------------+  +-------------+  |  |
|  +---------------------------------------------+  |
|  javac, jar, javadoc, jshell, debugger            |
+---------------------------------------------------+
```

## 9. Step-by-step dry run

Compile and run a file using the JDK and JRE layers:

| Step | Component | Action |
| --- | --- | --- |
| 1 | JDK `javac` | Reads `HelloWorld.java`, checks types, writes `HelloWorld.class`. |
| 2 | JDK `java` launcher | Starts a JVM and requests the main class. |
| 3 | JVM class loader | Finds the class on the classpath and loads it into memory. |
| 4 | JVM verifier | Confirms the bytecode is valid and safe. |
| 5 | JVM interpreter | Begins executing `main`. |
| 6 | JRE core library | `System.out.println` writes text to the console using library code. |
| 7 | JVM JIT and GC | If the program is long-running, optimize hot methods and reclaim unused objects. |

Only step 1 requires the JDK; steps 2 through 7 need only the runtime environment.

## 10. Java implementation

There is no code in this topic because it explains the platform architecture rather than an algorithm. To see the layers in action, follow [Your First Java Program](../11-first-java-program/README.md), which uses `src/main/java/com/dsa/stage00/hello/HelloWorld.java` and its test `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java`.

## 11. Common mistakes

- **Installing only a JRE when you plan to code**: you need the JDK for `javac` and build tools.
- **Confusing a JVM implementation with the specification**: HotSpot is one implementation of the JVM specification.
- **Mismatching compiler and runtime versions**: compiling with a newer JDK and running on an older JVM fails with an unsupported class version error.
- **Leaving `JAVA_HOME` unset on systems that expect it**: some tools rely on this variable to find the JDK.
- **Thinking the JVM reads `.java` files**: it executes `.class` bytecode produced by the compiler.

## 12. Time complexity

This topic contains no algorithmic code, so there is no complexity in terms of input size. A related practical concept is class loading cost: the JVM loads classes lazily, so programs that touch many classes pay a small startup cost per class. JIT compilation adds a warm-up phase during which methods run interpreted before optimized versions replace them. Neither affects the asymptotic complexity of your algorithms.

## 13. Space complexity

No code is attached to this topic, so no algorithm's memory use is analyzed. The JVM reserves memory for class metadata, thread stacks, code cache for JIT-compiled methods, and the heap where objects live. You can tune these regions through launcher flags, but for learning purposes default settings are fine. Algorithm space complexity remains a property of the algorithm itself, independent of JVM configuration.

## 14. Practice problems

| Problem | Difficulty | Hint |
| --- | --- | --- |
| Arrange JDK, JRE, and JVM from smallest scope to largest. | Easy | JVM, then JRE, then JDK. |
| Which tool do you need to compile `.java` files: `java` or `javac`? | Easy | One is the launcher, the other the compiler. |
| Name two tools included in the JDK but not needed to run a compiled program. | Easy | Think of the compiler and documentation generator. |
| Explain why an end user who only opens a finished Java application may not need a JDK. | Easy | Running versus developing. |
| List the three JVM responsibilities during execution. | Medium | Loading, verifying, and executing/optimizing. |
| A colleague gets "UnsupportedClassVersionError". What mismatch likely caused it? | Medium | Compare compile-time JDK and run-time JVM versions. |

## 15. Further learning

- Previous topic: [Introduction to Java](../06-java-introduction/README.md)
- Next topic: [Installing Java](../08-installing-java/README.md)
- Execution model context: [Source Code, Compilation and Execution](../04-compilation-and-execution/README.md)
- First program: [Your First Java Program](../11-first-java-program/README.md)
