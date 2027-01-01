# Terminal Basics

## 1. Introduction

A terminal (also called a command line or shell) lets you type commands as text instead of clicking buttons. Many developer tools, including `javac`, `java`, and Maven, are easiest to run from a terminal. This topic covers the essential commands for moving around folders, inspecting files, and running your first Java program, using generic command names that exist on Windows, macOS, and Linux.

## 2. Prerequisites

- A computer with a terminal application available.
- Recommended: [Installing Java](../08-installing-java/README.md) so `java` and `javac` are on your path.

## 3. Learning objectives

By the end of this topic you will be able to:

1. Open a terminal and recognize the prompt.
2. Navigate folders with `pwd`, `ls`, and `cd`.
3. Understand absolute and relative paths.
4. Create, copy, move, and remove files and directories.
5. Compile and run a Java class from the command line.

## 4. Simple explanation

When you open a terminal, you see a prompt showing your current folder, often followed by a cursor. Whatever you type is executed by a shell program: Command Prompt or PowerShell on Windows, and shells such as Bash or Zsh on macOS and Linux.

The core commands are similar everywhere:

| Task | Unix-like (macOS/Linux) | Windows (cmd/PowerShell) |
| --- | --- | --- |
| Show current folder | `pwd` | `cd` |
| List folder contents | `ls` | `dir` |
| Change folder | `cd path/to/folder` | `cd path\to\folder` |
| Go to parent folder | `cd ..` | `cd ..` |
| Go to home folder | `cd` | `cd %USERPROFILE%` |
| Make a directory | `mkdir name` | `mkdir name` |
| Remove a file | `rm file` | `del file` |
| Remove an empty directory | `rmdir dir` | `rmdir dir` |
| Print a file | `cat file` | `type file` |
| Clear screen | `clear` | `cls` |

A **path** describes where a file lives. An **absolute path** starts from the root of the file system, such as `/home/ada/projects` or `C:\Users\ada\projects`. A **relative path** starts from your current folder: `java-dsa/pom.xml` or `../notes.txt`. The special names `.` mean the current folder and `..` mean the parent folder.

Paths with spaces need quotes: `cd "my projects"`. On Unix-like systems, file and command names are case-sensitive; on Windows they are usually not, but matching case is a good habit everywhere.

## 5. Real-world applications

- **Build and deploy scripts** are sequences of terminal commands run on servers.
- **Continuous integration** executes Maven or Gradle commands in a shell on every commit.
- **Remote servers** usually provide only a terminal, not a graphical interface.
- **Troubleshooting** often requires starting an application directly to see console errors.

## 6. Important terminology

| Term | Meaning |
| --- | --- |
| Terminal | The application window that accepts typed commands. |
| Shell | The program interpreting commands, such as Bash, Zsh, or PowerShell. |
| Prompt | Text shown before the cursor, often including the current folder. |
| Working directory | The current folder commands operate in. |
| Absolute path | A path starting from the file system root. |
| Relative path | A path interpreted from the current working directory. |
| Flag / option | A modifier prefixed with `-` or `--` that changes a command's behavior. |
| Argument | A value passed to a command after its name. |
| Command history | Previously typed commands, recalled with the up arrow key. |

## 7. Internal working

Every time you press Enter, the shell reads your command line, splits it into a program name and arguments, and looks for the program in the directories listed in the `PATH` environment variable. If found, the shell starts a child process, waits for it to finish (for foreground commands), and then displays a new prompt.

Built-in commands like `cd` run inside the shell itself, because changing the working directory must affect the shell's own state. External commands like `javac` run as separate processes. That is why `cd` persists in your session while a program's internal changes never come back to the shell.

The working directory matters for relative paths. Running `javac src/main/java/com/dsa/stage00/hello/HelloWorld.java` only works if your terminal is currently in the repository root. If you are elsewhere, the shell cannot find the relative path and reports an error.

## 8. Visual representation

```text
Typical prompt and command

ada@laptop ~/projects/java-dsa $ ls
pom.xml  src  topics

  |          |              |       |
  |          |              |       +-- arguments
  |          |              +---------- command
  |          +------------------------- current folder
  +------------------------------------ user and machine
```

```mermaid
flowchart LR
    A[Type command and press Enter] --> B{Internal shell command?}
    B -->|Yes, e.g. cd| C[Modify shell state]
    B -->|No, e.g. javac| D[Search PATH for program]
    D --> E{Found?}
    E -->|Yes| F[Run program, show output]
    E -->|No| G[Print command not found]
    C --> H[Show new prompt]
    F --> H
    G --> H
```

## 9. Step-by-step dry run

From a fresh terminal to running the first HelloWorld program:

| Step | Command | State after command |
| --- | --- | --- |
| 1 | `pwd` (or `cd` on Windows) | Prints the home folder, for example `/home/ada`. |
| 2 | `ls` | Lists folders such as `projects`. |
| 3 | `cd projects/java-dsa` | Working directory is now the repository root. |
| 4 | `ls` | Shows `pom.xml`, `src`, `topics`. |
| 5 | `javac -d out src/main/java/com/dsa/stage00/hello/HelloWorld.java` | Creates `out/com/dsa/stage00/hello/HelloWorld.class`. |
| 6 | `java -cp out com.dsa.stage00.hello.HelloWorld` | Prints `Hello, World!`. |
| 7 | `java -cp out com.dsa.stage00.hello.HelloWorld Ada` | Prints `Hello, Ada!`. |
| 8 | `cd ..` | Working directory returns to `projects`. |

## 10. Java implementation

There is no code for this topic; it is a practical guide to the command line. The commands in the dry run operate on `src/main/java/com/dsa/stage00/hello/HelloWorld.java`, explained in [Your First Java Program](../11-first-java-program/README.md). A build tool such as Maven can replace the manual `javac` step with a single build command.

## 11. Common mistakes

- **Running commands from the wrong folder**: most "file not found" errors come from an unexpected working directory; check with `pwd` or `cd` first.
- **Leaving out quotes around paths with spaces**: the shell splits unquoted spaces into separate arguments.
- **Deleting without checking**: `rm` and `del` remove files immediately; list the folder before destructive commands.
- **Assuming `cd` in a script affects your terminal**: each script runs in its own process.
- **Copying commands with smart quotes**: use plain straight quotes only.
- **Typing `HelloWorld.java` as the class name for `java`**: the launcher expects the class name, optionally fully qualified.

## 12. Time complexity

This topic has no algorithm, so Big-O complexity does not apply to it. In practice, commands like `ls` take time proportional to the number of entries in a folder, and launching `javac` or `java` pays a fixed startup cost. When typing paths, Tab completion reduces keystrokes and typos by letting the shell complete file and folder names for you.

## 13. Space complexity

No code belongs to this topic, so there is no algorithmic space usage to measure. Terminal sessions themselves use very little memory. Keep in mind that compiled output files and build directories consume disk space; they are regenerated by compilation and need not be kept permanently. Cleaning old build output is a routine housekeeping task.

## 14. Practice problems

| Problem | Difficulty | Hint |
| --- | --- | --- |
| Name the command that prints your current directory on both Unix-like systems and Windows. | Easy | `pwd` on Unix-like systems, `cd` on Windows. |
| Explain the difference between an absolute and a relative path. | Easy | Where does each path start? |
| Write a path that refers to `pom.xml` from inside the folder `topics/stage00-getting-started`. | Easy | Go up two levels first. |
| List the commands to create a folder named `notes` and move into it. | Easy | `mkdir` then `cd`. |
| From the repository root, give the two commands to compile `HelloWorld.java` into `out` and run it. | Medium | Use `javac -d out` and `java -cp out`. |
| A file name has a space in it. Explain how to pass it as an argument. | Medium | Wrap the path in quotes. |

## 15. Further learning

- Previous topic: [IDE and Editor Setup](../09-ide-and-editor-setup/README.md)
- Next topic: [Your First Java Program](../11-first-java-program/README.md)
- Toolchain details: [Source Code, Compilation and Execution](../04-compilation-and-execution/README.md)
- Verify your setup: [Installing Java](../08-installing-java/README.md)
