# Installing Java

## 1. Introduction

Before writing Java code you need a JDK installed on your machine. This topic walks through the installation in a tool-agnostic way: which JDK version to pick, how to download and install it from a vendor of your choice, how to configure environment variables, and how to verify everything works. Exact screens and paths vary by operating system and vendor, so focus on the concepts and the verification steps.

## 2. Prerequisites

- [JDK, JRE and JVM](../07-jdk-jre-jvm/README.md)
- Permission to install software on your computer.

## 3. Learning objectives

By the end of this topic you will be able to:

1. Choose a JDK 17 LTS distribution from a reputable provider.
2. Install the JDK on Windows, macOS, or Linux using an installer or an archive.
3. Configure `JAVA_HOME` and `PATH` so `java` and `javac` work from any terminal.
4. Verify the installation with version commands.
5. Diagnose common installation problems.

## 4. Simple explanation

Java is a specification, and many vendors ship builds of the OpenJDK project that implement it. For this repository you need **any JDK 17** distribution. Common choices include builds from Oracle, Eclipse Adoptium (Temurin), Microsoft, Amazon (Corretto), Azul (Zulu), and the Ubuntu package repositories. All of them compile and run the code in this repository identically.

Pick the installation method that matches your system:

- **Installer package**: download an installer (`.msi` on Windows, `.pkg` on macOS) or use your system package manager. The installer usually sets environment variables and updates the system path automatically.
- **Archive download**: download a compressed archive (`.zip` or `.tar.gz`), extract it to a stable location such as `C:\Program Files\Java\jdk-17` or `/opt/jdk-17`, and configure `JAVA_HOME` and `PATH` yourself.

After installation, two commands should work in a fresh terminal:

- `java -version` prints the runtime version.
- `javac -version` prints the compiler version.

Both should report version 17. If you see version 17 for both, your setup is complete.

## 5. Real-world applications

- **Team standardization**: projects document a required JDK version so every developer builds with the same toolchain.
- **Version managers**: tools such as SDKMAN! and asdf let developers switch JDK versions per project.
- **Containers**: server images install a specific JDK distribution to guarantee reproducible builds.
- **CI runners**: build servers choose a JDK 17 image before running Maven.

## 6. Important terminology

| Term | Meaning |
| --- | --- |
| OpenJDK | Open-source reference implementation of the Java platform. |
| JDK distribution | A vendor's packaged build of the JDK, such as Temurin or Corretto. |
| `JAVA_HOME` | Environment variable holding the path to the JDK installation directory. |
| `PATH` | Environment variable listing directories searched when you type a command name. |
| `java -version` | Command that prints the runtime's version information. |
| `javac -version` | Command that prints the compiler's version. |
| Package manager | System tool such as apt, Homebrew, or winget that installs software. |

## 7. Internal working

When you type `javac`, the shell searches each directory listed in `PATH` from left to right until it finds an executable named `javac`. Installers add the JDK's `bin` directory to `PATH` so the command resolves. `JAVA_HOME` points to the JDK root directory; many tools like Maven read it to locate the compiler and runtime.

If two JDK versions are installed, the first matching entry in `PATH` wins. That is why terminals opened before installation may still report an old version or "command not found": the shell inherited the old environment. Opening a new terminal reloads the environment variables.

On Linux and macOS, environment variables are usually set in shell startup files such as `~/.zshrc`, `~/.bashrc`, or `~/.profile`, or managed through a version manager. On Windows, they are set through the system environment variables dialog. The key values are:

- `JAVA_HOME` = the JDK root directory (the folder that contains `bin`).
- `PATH` should include `%JAVA_HOME%\bin` on Windows or `$JAVA_HOME/bin` on Unix-like systems, or the `bin` directory added directly.

## 8. Visual representation

```mermaid
flowchart TD
    A[Choose a JDK 17 distribution] --> B{Installer or archive?}
    B -->|Installer| C[Run installer: variables usually set automatically]
    B -->|Archive| D[Extract to stable folder]
    D --> E[Set JAVA_HOME to JDK root]
    E --> F[Add JDK bin folder to PATH]
    C --> G[Open a fresh terminal]
    F --> G
    G --> H[java -version and javac -version]
    H -->|Both report 17| I[Ready to code]
    H -->|Missing or wrong version| J[Check PATH order and JAVA_HOME]
```

## 9. Step-by-step dry run

Verification on a fresh installation:

| Step | Command | Expected result |
| --- | --- | --- |
| 1 | Open a new terminal | Shell loads current environment variables. |
| 2 | `java -version` | Prints the Java runtime version, for example `17.0.x`. |
| 3 | `javac -version` | Prints the compiler version, for example `javac 17.0.x`. |
| 4 | `echo $JAVA_HOME` (Unix-like) or `echo %JAVA_HOME%` (Windows) | Prints the JDK root path containing a `bin` directory. |
| 5 | `ls "$JAVA_HOME/bin"` or `dir "%JAVA_HOME%\bin"` | Lists `java` and `javac` executables. |
| 6 | Compile and run the repository example | Produces the greeting output shown in topic 11. |

If step 2 or 3 fails with "command not found" or "not recognized", `PATH` is not configured correctly. If the reported version is not 17, an older or newer JDK appears earlier in `PATH`.

## 10. Java implementation

There is no code for this topic; it covers environment setup rather than a programming concept. The first program to run after verifying your installation is described in [Your First Java Program](../11-first-java-program/README.md), with code in `src/main/java/com/dsa/stage00/hello/HelloWorld.java` and tests in `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java`.

## 11. Common mistakes

- **Installing only a JRE**: end users can run programs with a runtime, but developers need `javac` from a JDK.
- **Installing a version other than 17 for this repository**: code may still compile, but the intended baseline is Java 17.
- **Setting `JAVA_HOME` to the `bin` directory**: it must point to the JDK root, one level above `bin`.
- **Not opening a new terminal**: environment changes do not reach already-open shells.
- **Downloading from unofficial sites**: prefer established vendors or your operating system's package manager.
- **Multiple JDKs without choosing one**: whichever appears first in `PATH` silently wins.

## 12. Time complexity

This topic has no algorithm and therefore no time complexity in the Big-O sense. Installation itself is a one-time operation taking a few minutes depending on download speed and disk. Verifying with `java -version` is effectively constant time. None of this influences the running time of the programs you will write.

## 13. Space complexity

No code is attached to this topic. In practical terms, a JDK installation occupies a few hundred megabytes of disk space, and the JDK is the only component required to compile and run the repository. That fixed footprint is unrelated to the memory complexity of algorithms you will study later, which measures extra memory as a function of input size.

## 14. Practice problems

| Problem | Difficulty | Hint |
| --- | --- | --- |
| State the two commands that verify a JDK installation and what each prints. | Easy | One checks the runtime, one checks the compiler. |
| Name two JDK 17 distributions from different vendors. | Easy | OpenJDK builds are offered by several organizations. |
| Explain why `JAVA_HOME` should point to the JDK root and not the `bin` folder. | Easy | Tools append `bin` themselves to locate executables. |
| A terminal prints "javac: command not found" while `java -version` works. What is the likely cause? | Medium | The runtime is on `PATH` but the compiler is not. |
| Describe how you would switch between two installed JDK versions for different projects. | Medium | Consider `PATH` ordering or a version manager. |
| List the checks you would perform after installing a JDK from an archive on a new machine. | Medium | Environment variables, fresh terminal, version output, and a test compile. |

## 15. Further learning

- Previous topic: [JDK, JRE and JVM](../07-jdk-jre-jvm/README.md)
- Next topic: [IDE and Editor Setup](../09-ide-and-editor-setup/README.md)
- Command-line practice: [Terminal Basics](../10-terminal-basics/README.md)
- Run your first program: [Your First Java Program](../11-first-java-program/README.md)
