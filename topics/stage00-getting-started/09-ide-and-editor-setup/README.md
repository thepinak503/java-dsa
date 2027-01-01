# IDE and Editor Setup

## 1. Introduction

An editor is where you write code; an IDE (Integrated Development Environment) adds project awareness, navigation, compilation, debugging, and test running in one application. This topic explains the difference, describes common Java development environments, and shows how this repository's Maven layout works in any of them, including plain text editors.

## 2. Prerequisites

- [Installing Java](../08-installing-java/README.md) completed with a working JDK 17.
- [JDK, JRE and JVM](../07-jdk-jre-jvm/README.md) for vocabulary.

## 3. Learning objectives

By the end of this topic you will be able to:

1. Distinguish a code editor from a full IDE.
2. List the main features an editor or IDE provides for Java.
3. Open this Maven project in an editor or IDE and locate sources, tests, and docs.
4. Run a single test and a whole test suite from inside your tool.
5. Use a minimal plain-text workflow if you prefer lightweight tools.

## 4. Simple explanation

A **text editor** edits text and may add syntax highlighting and plugins for Java. A **full IDE** understands Java projects: it indexes classes, completes names, shows errors as you type, jumps to definitions, runs tests, and attaches a debugger.

Common choices, in alphabetical order:

- **Eclipse**: long-standing open-source Java IDE with a large plugin ecosystem.
- **IntelliJ IDEA**: popular Java IDE from JetBrains, with a free Community edition and an Ultimate edition.
- **Visual Studio Code**: lightweight editor; installing a Java extension pack adds language support, debugging, and test running.
- **Terminal editors** such as Vim, Neovim, or Emacs: fast and keyboard-driven, paired with a language server for Java.

There is no single right answer. Beginners often benefit from an IDE because errors appear immediately and tests run with one click. Experienced developers may prefer a lightweight editor plus terminal commands and Maven.

A minimal Java-oriented setup should provide:

1. Java syntax highlighting and error reporting.
2. A project view that shows folders and files.
3. A run button or menu action for `main` methods.
4. Test integration that displays passing and failing tests.
5. Formatting on save or on demand.

## 5. Real-world applications

- **Debuggers** let developers pause a running program, inspect variables, and step line by line.
- **Refactoring tools** rename variables or extract methods safely across an entire codebase.
- **Test runners** show a red/green summary for every test in a project.
- **Code navigation** answers "where is this method defined?" in large repositories with thousands of files.

## 6. Important terminology

| Term | Meaning |
| --- | --- |
| Editor | A program for writing and modifying text, optionally with code features. |
| IDE | Integrated Development Environment combining editor, build tools, debugger, and navigation. |
| Syntax highlighting | Coloring tokens in source code to improve readability. |
| Auto-completion | Suggesting identifiers and method names while you type. |
| Language server | Background process that provides code intelligence to an editor. |
| Debugger | Tool to pause execution, inspect state, and step through code. |
| Workspace / project | The folder a tool has opened and indexed. |
| Run configuration | Saved settings describing which class and arguments to run. |
| Test explorer | A panel listing tests and their pass/fail status. |

## 7. Internal working

When you open this repository's root folder, an IDE or Java-aware editor reads `pom.xml`. From the Maven layout it identifies two source roots:

- `src/main/java` for production code.
- `src/test/java` for test code.

It indexes classes under these roots, resolves the JUnit 5 dependency declared in `pom.xml` (downloading it if the tool manages dependencies), and builds a symbol index so autocompletion and navigation work. When you press Run on a `main` method, the tool compiles the relevant classes to an output folder and launches `java` with the fully qualified class name. When you press Run on a test, it launches a test runner that discovers `@Test` methods and reports results.

Language servers power many modern editors. They speak a protocol that lets an editor ask questions like "what type is this variable?" or "where is this method declared?". The server responds with structured information the editor displays. This is how lightweight editors approach IDE-level intelligence without becoming monolithic applications.

## 8. Visual representation

```text
+-----------------------------------------------------------+
|  IDE / Editor                                             |
|  +-----------------+   +-------------------------------+  |
|  | Project tree    |   | Editor pane                   |  |
|  |  src/main/java  |   |  HelloWorld.java              |  |
|  |  src/test/java  |   |  line numbers, highlighting   |  |
|  |  topics         |   |  inline error markers         |  |
|  +-----------------+   +-------------------------------+  |
|  +-----------------+   +-------------------------------+  |
|  | Run / Debug     |   | Test results                  |  |
|  | configurations  |   |  passed / failed counts       |  |
|  +-----------------+   +-------------------------------+  |
+-----------------------------------------------------------+
```

```mermaid
flowchart LR
    A[Open project root folder] --> B[Tool reads pom.xml]
    B --> C[Index src/main/java and src/test/java]
    C --> D[Highlight, complete, navigate]
    D --> E[Run main or execute tests]
    E --> F[Read output and failures]
```

## 9. Step-by-step dry run

Opening the repository for the first time in an IDE:

| Step | Where | Action |
| --- | --- | --- |
| 1 | Welcome screen | Choose "Open" and select the repository root folder containing `pom.xml`. |
| 2 | Project panel | Confirm `src/main/java`, `src/test/java`, and `topics` are visible. |
| 3 | Settings | Point the project SDK at your installed JDK 17. |
| 4 | Dependency import | Allow the tool to load the JUnit 5 dependency declared in `pom.xml`. |
| 5 | Navigation | Open `src/main/java/com/dsa/stage00/hello/HelloWorld.java`. |
| 6 | Run | Run the `main` method; the console prints `Hello, World!`. |
| 7 | Tests | Open `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java` and run all tests; all seven pass. |
| 8 | Debug | Set a breakpoint in `greet`, run a test, and inspect the `name` variable. |

## 10. Java implementation

There is no code for this topic; it is about choosing and configuring tools. The classes you open while following the dry run are `src/main/java/com/dsa/stage00/hello/HelloWorld.java` and `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java`, both introduced in [Your First Java Program](../11-first-java-program/README.md).

## 11. Common mistakes

- **Opening only a single `.java` file instead of the project root**: the tool loses package and dependency awareness.
- **Selecting the wrong JDK**: features fail or tests do not run if the project points at a JRE or an old version.
- **Installing many conflicting extensions**: pick one Java extension pack and keep the setup simple.
- **Ignoring the Problems panel**: compile errors are often listed with clickable locations.
- **Editing generated files under `target/`**: always edit sources under `src/`; build outputs are regenerated.
- **Relying only on IDE buttons without learning commands**: understanding `javac`, `java`, and Maven helps when the GUI misbehaves.

## 12. Time complexity

No algorithm exists in this topic, so there is no Big-O time complexity. Practically, IDE responsiveness depends on project size and indexing time: the first open takes longer while the tool builds its symbol index, and later opens are faster due to caches. These are fixed setup costs that do not change the complexity of the code you write.

## 13. Space complexity

This topic has no code, so there is no algorithm space complexity. Editors and IDEs differ in resource usage: full IDEs typically index the whole project and run background analysis using more memory and disk cache, while lightweight editors with language servers use less. Choose based on your machine and preferences; both compile the same code identically with the same JDK.

## 14. Practice problems

| Problem | Difficulty | Hint |
| --- | --- | --- |
| Name three features an IDE offers that a basic text editor does not. | Easy | Autocompletion, debugging, test integration. |
| Explain why you should open the repository root rather than a single Java file. | Easy | Think about `pom.xml` and package structure. |
| List the two source roots Maven uses and what each contains. | Easy | Production code and tests. |
| Describe what a language server does. | Easy | It answers code-intelligence questions for the editor. |
| Set up a minimal editor to compile and run the project using only terminal commands. | Medium | Use `javac` and `java`, or Maven. |
| Use the debugger on the `greet` method with input `"  Ada  "` and record each variable value. | Medium | Step over each line and watch `trimmed`. |

## 15. Further learning

- Previous topic: [Installing Java](../08-installing-java/README.md)
- Next topic: [Terminal Basics](../10-terminal-basics/README.md)
- Compile and run commands: [Source Code, Compilation and Execution](../04-compilation-and-execution/README.md)
- First code to open: [Your First Java Program](../11-first-java-program/README.md)
