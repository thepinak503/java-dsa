# How Computers Execute Programs

## 1. Introduction

A computer looks like a single magical box, but it performs only a small set of very simple operations, extremely fast. This topic explains the parts involved in running a program: the CPU, memory, the fetch-decode-execute cycle, machine language, and the role of the operating system. Understanding this pipeline removes much of the mystery around what happens when you press "Run".

## 2. Prerequisites

- [What Is Programming?](../02-what-is-programming/README.md)
- Basic idea of binary numbers is helpful but not required.

## 3. Learning objectives

By the end of this topic you will be able to:

1. Name the main components involved in executing a program: CPU, registers, memory, and storage.
2. Describe the fetch-decode-execute cycle.
3. Explain why source code must be translated into machine code.
4. Explain the difference between a program stored on disk and a running process.
5. Trace simple instructions through registers and memory.

## 4. Simple explanation

A computer's processor (CPU) understands only **machine instructions**: binary patterns that mean things like "add the numbers in registers A and B" or "load the number at this memory address". Human-written code is translated into these instructions before execution.

Two places store information:

- **Main memory (RAM)** is where programs and data live while they run. It is fast, large, and erased when power is lost.
- **Storage (disk or SSD)** keeps files permanently, including program files and source code.

The CPU keeps a few tiny, ultra-fast storage cells called **registers**. The program counter register always points to the next instruction to run. Execution is a loop:

1. **Fetch** the instruction at the address in the program counter.
2. **Decode** what the instruction means.
3. **Execute** the operation, which may read or write registers and memory.
4. Repeat with the next instruction.

The **operating system** sets up this environment: it loads the program into memory, assigns a process, manages memory and files, and schedules the CPU among programs.

## 5. Real-world applications

- **Startup optimization**: knowing that loading and initializing a program costs time explains why large applications launch slowly.
- **Debugging crashes**: memory access errors make sense once you know programs read and write numbered addresses.
- **Embedded devices**: microcontrollers run the same fetch-decode-execute loop in cars, thermostats, and watches.
- **Performance tuning**: cache-friendly code and fewer instructions per workload run faster on real CPUs.

## 6. Important terminology

| Term | Meaning |
| --- | --- |
| CPU | The processor that executes instructions. |
| Register | A small, very fast storage location inside the CPU. |
| Program counter | A register holding the address of the next instruction. |
| RAM | Working memory that holds the running program and its data. |
| Machine code | Binary instructions directly understood by the CPU. |
| Instruction set (ISA) | The set of instructions a CPU family supports, such as x86-64 or ARM. |
| Process | A running instance of a program with its own memory. |
| Operating system | Software that manages hardware and runs processes. |

## 7. Internal working

When a program starts, the operating system creates a process and loads its code into RAM. The CPU then executes instructions one by one.

A simplified instruction like `ADD R1, R2, R3` means "place the sum of registers R2 and R3 into register R1". A `LOAD` instruction copies a value from a memory address into a register, and `STORE` does the reverse. Conditional jumps change the program counter, which is how decisions and loops are implemented. Function calls push return addresses onto a stack in memory so execution can return later.

Different CPU families speak different machine languages. A program compiled for ARM will not run directly on x86-64. This is one reason languages like Java compile to an intermediate format that many platforms can run.

## 8. Visual representation

```mermaid
flowchart LR
    A[Program counter] -->|address| B[Fetch instruction from RAM]
    B --> C[Decode instruction]
    C --> D[Execute using registers and ALU]
    D --> E[Write result to register or RAM]
    E --> A
```

The loop continues until a halt instruction or an operating system interruption ends the process.

## 9. Step-by-step dry run

Trace a tiny two-instruction calculation: load values 5 and 3, add them, store the result.

| Step | Registers / Memory | Action |
| --- | --- | --- |
| 1 | PC = 100 | Fetch instruction at address 100: `LOAD R1, [500]`. |
| 2 | R1 = 5 | Decode and execute: memory address 500 holds 5. |
| 3 | PC = 101 | Fetch `LOAD R2, [501]`; execute so R2 = 3. |
| 4 | PC = 102 | Fetch `ADD R3, R1, R2`; execute so R3 = 8. |
| 5 | PC = 103 | Fetch `STORE R3, [502]`; memory address 502 becomes 8. |
| 6 | PC = 104 | Fetch `HALT`; the process stops. |

At no point did the CPU "see" the original high-level line `sum = a + b`; it only followed simple steps.

## 10. Java implementation

There is no code for this topic. It explains the hardware-level execution model beneath every language, which you cannot observe directly from a Java class. In [Your First Java Program](../11-first-java-program/README.md), the code in `src/main/java/com/dsa/stage00/hello/HelloWorld.java` (with test `src/test/java/com/dsa/stage00/hello/HelloWorldTest.java`) is the first example of source code that goes through this pipeline.

## 11. Common mistakes

- **Thinking the CPU runs Java directly**: CPUs run machine instructions; the JVM translates bytecode on the way.
- **Confusing memory with storage**: RAM is temporary working space; disk storage survives restarts.
- **Assuming faster code always means a faster CPU**: poorly chosen algorithms waste instructions no matter how fast the hardware is.
- **Ignoring the operating system**: programs do not access hardware raw; they request services from the OS.
- **Believing execution always follows lines top to bottom**: jumps caused by loops, branches, and method calls redirect the program counter.

## 12. Time complexity

No code is attached to this topic, so there is no algorithmic time complexity to report. Hardware speed is often described by clock rate (instructions per second), but the more important lesson is that the number of instructions executed depends on the algorithm and the input size. A loop that runs `n` times issues roughly `n` times more instructions than a single statement, which foreshadows the linear O(n) complexity you will study later.

## 13. Space complexity

This topic has no code and therefore no space complexity to measure. At the hardware level, a running process consumes memory for its code, stack, and heap, plus space used by the operating system. When you later analyze algorithms, space complexity will refer to the extra memory an algorithm allocates as a function of its input size, not to the physical size of RAM.

## 14. Practice problems

| Problem | Difficulty | Hint |
| --- | --- | --- |
| Name the four stages of the fetch-decode-execute cycle in order. | Easy | Fetch, decode, execute, repeat. |
| Explain in two sentences why RAM is needed if the CPU already has registers. | Easy | Registers are few and small; RAM holds whole programs. |
| List three differences between RAM and a solid-state drive. | Easy | Consider speed, permanence, and cost per gigabyte. |
| A program is compiled for ARM but runs on an x86-64 laptop. Predict the result. | Easy | Machine instructions differ between instruction sets. |
| Trace `LOAD`, `ADD`, `STORE` for values 10 and 7, writing register values after each step. | Medium | Follow the table in section 9 as a template. |
| Describe what happens to a process's memory when the program terminates. | Medium | Think about what the operating system frees. |

## 15. Further learning

- Previous topic: [What Is Programming?](../02-what-is-programming/README.md)
- Next topic: [Source Code, Compilation and Execution](../04-compilation-and-execution/README.md)
- How Java fits in: [JDK, JRE and JVM](../07-jdk-jre-jvm/README.md)
- Language spectrum: [Programming Languages](../05-programming-languages/README.md)
