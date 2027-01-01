# DSA with Java: Complete Learning Repository

A comprehensive, project-based Java 17 curriculum covering 20 stages (00-19) plus Stage 20 Advanced Java extensions. Designed for self-paced learning with practical implementations and tests.

## Audience

This repository is for:
- Beginners learning Java fundamentals before starting DSA
- Students preparing for coding interviews
- Developers wanting hands-on algorithmic practice with modern Java
- Anyone seeking a well-structured study path from basics to advanced

## Prerequisites

- Java 17 or later
- Maven 3.9+ (or compatible)
- Basic text editor or IDE

## Clone and Run

```bash
git clone <repo-url>
cd java-dsa
mvn test
```

To run specific test classes:
```bash
mvn test -Dtest=ClassNameTest
```

## Directory Map

```
java-dsa/
├── pom.xml                          # Maven build (Java 17, JUnit 5)
├── README.md                        # This file
├── .gitignore
├── src/main/java/com/dsa/          
│   ├── stage00/                     # Getting Started (hello, concepts)
│   ├── stage01/                     # Java Fundamentals (variables, operators, etc.)
│   ├── stage02/                     # Object-Oriented Programming
│   ├── stage03/                     # Math Foundations
│   ├── stage04/                     # Arrays & Strings
│   ├── stage05/                     # Complexity Analysis
│   ├── stage06/                     # Searching & Sorting
│   ├── stage07/                     # Recursion & Divide-Conquer
│   ├── stage08/                     # Backtracking
│   ├── stage09/                     # Linear Data Structures (lists, stacks, queues)
│   ├── stage10/                     # Hashing
│   ├── stage11/                     # Trees & Binary Search Trees
│   ├── stage12/                     # Heaps & Priority Queues
│   ├── stage13/                     # Tries
│   ├── stage14/                     # Greedy Algorithms
│   ├── stage15/                     # Graph Algorithms (Basics & Advanced)
│   ├── stage16/                     # Dynamic Programming (Fundamentals & Advanced)
│   ├── stage17/                     # Range Queries (Segment Trees, Fenwick, etc.)
│   ├── stage18/                     # Advanced Algorithms (patterns, geometry, etc.)
│   ├── stage19/                     # Interview Practice & Design Patterns
│   └── stage20/                     # Advanced Java (Collections, Streams, Concurrency, JVM)
├── src/test/java/com/dsa/           # JUnit 5 test coverage
└── topics/                          # Per-topic READMEs with explanations and practice
    ├── stage00-getting-started/
    ├── stage01-java-fundamentals/
    ├── ... (one folder per stage)
```

## Curriculum

| Stage | Topics | Focus |
|-------|--------|-------|
| 00 | 14 | Getting Started, Hello World |
| 01 | 19 | Java Basics, Control Flow |
| 02 | 22 | OOP: Classes, Inheritance, Polymorphism |
| 03 | 14 | Math: Primes, GCD, Fibonacci, Combinatorics |
| 04 | 28 | Arrays, Strings, Matrix Operations |
| 05 | 15 | Complexity, Big-O, Operation Counting |
| 06 | 20 | Linear & Binary Search, Sorting Algorithms |
| 07 | 12 | Recursion, DFS, Divide & Conquer |
| 08 | 11 | Backtracking: Subsets, Permutations, Sudoku |
| 09 | 31 | Lists, Stacks, Queues, Linked Lists |
| 10 | 12 | Hashing, HashMaps, Collision Resolution |
| 11 | 25 | Binary Trees, BSTs, AVL Trees |
| 12 | 10 | Heaps, Priority Queues |
| 13 | 8 | Tries, Prefix Trees |
| 14 | 13 | Greedy Algorithms |
| 15 | 24 | Graph Basics & Advanced (MST, Shortest Path, SCC) |
| 16 | 37 | DP Fundamentals to Advanced Problems |
| 17 | 11 | Range Queries: Segment Trees, Fenwick, Sparse Table |
| 18 | 23 | Advanced Patterns: Two Pointers, Pattern Matching |
| 19 | 16 | Interview Problems, LRU Cache, Design Patterns |
| 20 | 21 | Advanced Java: Collections Internals, Streams, Concurrency, JVM |

## Learning Order

Recommended sequence (with stage dependencies):

1. **Stage 00**: Introduction and Hello World
2. **Stage 01**: Java fundamentals
3. **Stage 02**: Object-Oriented Programming
4. **Stage 03**: Mathematical foundations
5. **Stage 04**: Arrays and Strings
6. **Stage 05**: Complexity analysis
7. **Stage 06**: Searching, Sorting, Linear data structures
8. **Stage 07-08**: Recursion and Backtracking
9. **Stage 09**: Linked Lists, Stacks, Queues
10. **Stage 10**: Hashing
11. **Stage 11**: Trees and BSTs
12. **Stage 12-13**: Heaps and Tries
13. **Stage 14**: Greedy algorithms
14. **Stage 15**: Graph algorithms
15. **Stage 16**: Dynamic Programming
16. **Stage 17**: Range queries
17. **Stage 18**: Advanced patterns
18. **Stage 19**: Interview preparation
19. **Stage 20**: Advanced Java internals

## Progress Tracker

See `docs/progress.md` for a checklist of completed topics with status indicators.

## Practice

Each topic README includes a "Practice Problems" section with 3-4 original problems:

| Problem | Difficulty | Hint |
|---------|------------|------|
| ... | Easy/Medium/Hard | Brief hint |

Use these tables to test your understanding. All problems are original generic questions - no company-specific queries.

## Contribute

Contributions welcome! Follow our conventions:

- One public class per file
- No comments, Javadoc, or TODOs in `.java` files
- Use Java 17 standard library only
- Run tests before submitting

See `docs/contributing.md` for full details.

## Adding Problems

To add practice problems:

1. Edit the topic's README.md
2. Add rows to the "Practice problems" section table
3. Use only generic names (no company claims)
4. Keep difficulty as Easy, Medium, or Hard only

## Testing

Run all tests:
```bash
mvn test
```

Run tests for a specific stage:
```bash
mvn test -Dtest="com.dsa.stage07.*Test"
```

Test reports available in `target/surefire-reports/`

## 49-Topic Alpha Plus Foundation Map

See `docs/dsa-foundation-map.md` for a visual curriculum map connecting concepts across stages.

---

*Built with Java 17, Maven, and JUnit 5. No external dependencies.*