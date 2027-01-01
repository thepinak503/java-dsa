# Your First Java Program

## 1. Introduction

This is the first topic with real, runnable code. You will dissect a complete Java class that prints a personalized greeting, compile it, run it with and without arguments, and understand every part of its structure: package declaration, class, `main` method, `String[] args`, and `System.out.println`. The same example introduces the idea of a testable static method alongside a runnable entry point.

## 2. Prerequisites

- [Installing Java](../08-installing-java/README.md) with `java` and `javac` version 17 available.
- [Terminal Basics](../10-terminal-basics/README.md) for navigation and running commands.
- [Source Code, Compilation and Execution](../04-compilation-and-execution/README.md) for why compilation is needed.

## 3. Learning objectives

By the end of this topic you will be able to:

1. Identify every part of a minimal Java class and explain its purpose.
2. Write and compile a `.java` file whose class name matches its file name.
3. Run a class from the command line with and without program arguments.
4. Extract logic into a static method that returns a value instead of printing.
5. Explain why `HelloWorld.greet` rejects `null` and trims whitespace.
6. Read and run the accompanying JUnit 5 tests.

## 4. Simple explanation

Here is the complete program:

```java
package com.dsa.stage00.hello;

public class HelloWorld {

    public static void main(String[] args) {
        String name = args.length > 0 ? args[0] : "World";
        System.out.println(greet(name));
    }

    public static String greet(String name) {
        if (name == null) {
            throw new IllegalArgumentException("name must not be null");
        }
        String trimmed = name.trim();
        if (trimmed.isEmpty()) {
            return "Hello, World!";
        }
        return "Hello, " + trimmed + "!";
    }
}
```

Line by line:

- `package com.dsa.stage00.hello;` declares the package, which maps to the folder path `com/dsa/stage00/hello`.
- `public class HelloWorld` defines a class whose name must match the file name `HelloWorld.java`.
- `public static void main(String[] args)` is the entry point the JVM looks for when the program starts. `String[] args` holds command-line arguments; `void` means the method returns nothing.
- `args.length > 0 ? args[0] : "World"` uses a ternary expression: if an argument was given, use the first one; otherwise use `"World"`.
- `System.out.println(...)` prints the value of `greet(name)` followed by a line break.
- `greet` is a static method that returns a `String`. It validates input, trims surrounding whitespace, and builds the greeting with string concatenation.

Separating `greet` from `main` is deliberate: `greet` can be tested automatically, while `main` only handles input and output.

## 5. Real-world applications

- **Command-line tools** read arguments from `args` to select files, options, or modes of operation.
- **Entry points** are how every Java application, from a simple utility to a large web service, starts its `main` thread.
- **Pure helper methods** such as `greet` keep logic separate from input/output, making code reusable and testable.
- **Input validation** that throws `IllegalArgumentException` on invalid values is a common defensive programming pattern.

## 6. Important terminology

| Term | Meaning |
| --- | --- |
| Package | Namespace that groups related classes and matches a directory path. |
| Class | Blueprint containing fields and methods; here `HelloWorld`. |
| Method | Named block of code that performs an action. |
| `static` | Belongs to the class itself, so it can be called without creating an object. |
| `void` | Indicates a method returns no value. |
| `main` | The special entry-point method the JVM invokes to start a program. |
| `String[] args` | Array of command-line arguments passed after the class name. |
| `System.out.println` | Standard output call that prints a line of text. |
| `String.trim()` | Returns a copy of the string with leading and trailing whitespace removed. |
| Ternary operator | `condition ? valueIfTrue : valueIfFalse` expression. |
| `IllegalArgumentException` | Exception thrown when a method receives an inappropriate argument. |
| JUnit 5 | Testing framework used by the accompanying test class. |

## 7. Internal working

When you compile `HelloWorld.java`, `javac` creates `HelloWorld.class` with bytecode for the class. Because the class is in package `com.dsa.stage00.hello`, the output sits inside matching folders `com/dsa/stage00/hello`.

When you run `java com.dsa.stage00.hello.HelloWorld Ada`, the JVM loads the class and calls `main` with a newly created array containing one element, `"Ada"`. The method reads `args[0]`, calls `greet("Ada")`, and receives `"Hello, Ada!"`. `println` writes that text to the console, and when `main` returns the JVM exits.

For `greet("  Ada  ")`, the method checks for `null`, calls `trim()` producing `"Ada"`, confirms it is not empty, and concatenates `"Hello, " + "Ada" + "!"`. The `+` operator on strings creates a new `String` holding the combined text; the original input string is never modified because strings in Java are immutable.

A test class works differently from `main`: JUnit discovers every method annotated with `@Test`, invokes it, and checks assertions such as `assertEquals(expected, actual)`. If an assertion fails, JUnit reports the expected and actual values. For `assertThrows`, JUnit verifies that the supplied lambda throws the specified exception type.

## 8. Visual representation

```mermaid
flowchart TD
    A[JVM starts HelloWorld.main] --> B{args.length > 0?}
    B -- yes --> C[name = args[0]]
    B -- no --> D[name = World]
    C --> E[call greet name]
    D --> E
    E --> F{name is null?}
    F -- yes --> G[throw IllegalArgumentException]
    F -- no --> H[trimmed = name.trim]
    H --> I{trimmed is empty?}
    I -- yes --> J[return Hello, World!]
    I -- no --> K[return Hello, + trimmed + !]
    J --> L[System.out.println result]
    K --> L
    L --> M[main returns, JVM exits]
```

```text
HelloWorld.java  --javac-->  com/dsa/stage00/hello/HelloWorld.class
run with:  java -cp out com.dsa.stage00.hello.HelloWorld [name]
```

## 9. Step-by-step dry run

First, the command-line flow from the repository root:

| Step | Command | State or output |
| --- | --- | --- |
| 1 | `javac -d out src/main/java/com/dsa/stage00/hello/HelloWorld.java` | Writes `out/com/dsa/stage00/hello/HelloWorld.class`. |
| 2 | `java -cp out com.dsa.stage00.hello.HelloWorld` | `args` is empty, name defaults to `"World"`, prints `Hello, World!`. |
| 3 | `java -cp out com.dsa.stage00.hello.HelloWorld Ada` | `args[0]` is `"Ada"`, prints `Hello, Ada!`. |
| 4 | `mvn test` (from the coordinator's build) | Compiles main and test sources and runs all seven tests. |

Second, a trace inside `greet("  Ada  ")`:

| Step | State | Action |
| --- | --- | --- |
| 1 | `name = "  Ada  "` | Method entered. |
| 2 | `name != null` | Null check passes. |
| 3 | `trimmed = "Ada"` | Leading and trailing spaces removed. |
| 4 | `trimmed` not empty | Empty check fails, continue to return. |
| 5 | result `"Hello, Ada!"` | Concatenate prefix, trimmed name, and exclamation mark. |
| 6 | `"Hello, Ada!"` | Value returned to caller and printed. |

## 10. Java implementation

Related files:

- Production class: `src/main/java/com/dsa/stage00/hello/HelloWorld.java`
- Test class: `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java`

### Algorithm specification

**Problem statement.** Given an optional name, produce a greeting in the form `Hello, <name>!`. If the name is missing, empty, or only whitespace, greet `"World"`. Reject a `null` name with `IllegalArgumentException`.

**Input example.** `greet("  Ada  ")`

**Output example.** `"Hello, Ada!"`

**Approach.**

1. If `name` is `null`, throw `IllegalArgumentException`.
2. Remove leading and trailing whitespace with `trim()`.
3. If the trimmed string is empty, return `"Hello, World!"`.
4. Otherwise return `"Hello, "` plus the trimmed name plus `"!"`.

The `main` method simply chooses the first command-line argument or `"World"` and prints the result of `greet`.

**Edge cases.**

- `null` input throws `IllegalArgumentException` with a message mentioning `name`.
- Empty string `""` and whitespace-only strings such as `"   "` return `"Hello, World!"`.
- Surrounding whitespace is removed: `"  Ada  "` becomes `"Hello, Ada!"`.
- Spaces inside the name are preserved: `"Mary Jane"` becomes `"Hello, Mary Jane!"`.
- No command-line argument produces `"Hello, World!"`; extra arguments after the first are ignored.

The test class covers each edge case above, including the thrown exception with `assertThrows`.

## 11. Common mistakes

- **File name not matching the public class name**: `HelloWorld` must live in `HelloWorld.java`.
- **Wrong package or folder**: `package com.dsa.stage00.hello;` requires the file to live under `com/dsa/stage00/hello`.
- **Running `java HelloWorld` from the wrong folder**: either run from the directory containing the package tree or pass the fully qualified name with the correct classpath.
- **Forgetting `static` on `main`**: the JVM requires `public static void main(String[] args)`.
- **Comparing strings with `==`**: use `equals` for content comparison; `==` compares references.
- **Putting output inside logic methods**: printing inside `greet` would make it harder to test; return a value and print only in `main`.
- **Assuming `trim()` removes all whitespace**: it removes characters at both ends only, not spaces in the middle.

## 12. Time complexity

`greet` calls `trim()`, which scans the input string from both ends, and concatenation, which copies the characters of the result. For a name of length `n`, the time is **O(n)**. For inputs like `"Ada"` this is effectively constant, but the analysis scales with the length of the name. `main` adds O(1) work beyond calling `greet`. Reading command-line arguments is handled by the JVM before `main` starts.

## 13. Space complexity

`greet` allocates a trimmed copy of the name (up to `n` characters) and a new result string of length about `n + 8`, so its extra space is **O(n)**. The input string and the `args` array are provided by the caller and are not counted as extra space. No collections or recursion are used, so there is no hidden growth with the number of arguments.

## 14. Practice problems

| Problem | Difficulty | Hint |
| --- | --- | --- |
| Change the default greeting so that no-argument runs print `Hello, learner!` and update the tests. | Easy | Adjust the fallback in `main` and the empty/blank cases in `greet`. |
| Add a test verifying that `greet("Maria")` returns `"Hello, Maria!"`. | Easy | Follow the pattern of existing tests with `assertEquals`. |
| Run the program with two arguments and explain which one is used. | Easy | Look at `args[0]`. |
| Write a `farewell(String name)` method that returns `"Goodbye, <name>!"` and handles `null` like `greet`. | Easy | Copy the validation pattern and change the message. |
| Make `greet` count how many characters the trimmed name has and write a test for a three-letter name. | Medium | Store the length before building the result. |
| Add a `main` loop that prints one greeting per command-line argument. | Medium | Iterate over `args` with an enhanced for loop. |

## 15. Further learning

- Previous topic: [Terminal Basics](../10-terminal-basics/README.md)
- Next topic: [Flowcharts](../12-flowcharts/README.md)
- Setup and tooling: [Installing Java](../08-installing-java/README.md) and [IDE and Editor Setup](../09-ide-and-editor-setup/README.md)
- Compilation background: [Source Code, Compilation and Execution](../04-compilation-and-execution/README.md)
- Writing steps before code: [Pseudocode](../13-pseudocode/README.md)
