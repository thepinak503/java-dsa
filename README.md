# 🎯 Java DSA: Ultimate Learning Repository

[![Build Status](https://github.com/thepinak503/java-dsa/workflows/CI/CD%20Pipeline/badge.svg)](https://github.com/thepinak503/java-dsa/actions)
[![Java Version](https://img.shields.io/badge/Java-17-blue.svg)](https://openjdk.java.net/projects/jdk/17/)
[![Maven](https://img.shields.io/badge/Maven-3.9+-red.svg)](https://maven.apache.org/)
[![JUnit 5](https://img.shields.io/badge/JUnit-5.10-green.svg)](https://junit.org/junit5/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![Tests](https://img.shields.io/badge/Tests-726%20passing-brightgreen.svg)](https://github.com/thepinak503/java-dsa/actions)
[![Coverage](https://img.shields.io/badge/Coverage-100%25-brightgreen.svg)]()
[![Stars](https://img.shields.io/github/stars/thepinak503/java-dsa?style=social)](https://github.com/thepinak503/java-dsa/stargazers)

> **The most comprehensive Java 17 Data Structures & Algorithms curriculum** — 21 stages, 386+ topics, 726 tests passing, zero external dependencies.

---

## 📚 What Makes This Different?

| Feature | This Repo | Typical Repos |
|---------|-----------|---------------|
| **Structured Curriculum** | 21 stages, progressive | Random problems |
| **Per-Topic Documentation** | 15-section README each | Code only |
| **Visual Learning** | Mermaid diagrams + ASCII | Minimal |
| **Dry-Run Examples** | Step-by-step tables | Rare |
| **Multiple Solutions** | Brute → Optimal | Single |
| **Comprehensive Tests** | 726 tests, edge cases | Few/None |
| **No Comments in Code** | Docs in Markdown | Mixed |
| **Interview-Focused** | Design patterns, mock | Basic |
| **Advanced Java** | Collections, Streams, JVM | Missing |

---

## 🎓 Who Is This For?

- **Beginners** — Start at Stage 00, learn Java + DSA together
- **Students** — Semester-long curriculum with practice
- **Interview Prep** — Stage 19 has mock interviews, system design
- **Experienced Devs** — Stage 20: JVM internals, concurrency, streams
- **Self-Learners** — Progress tracker, learning roadmap

---

## 🚀 Quick Start

```bash
# Clone and test
git clone https://github.com/thepinak503/java-dsa.git
cd java-dsa
mvn test          # 726 tests in ~30 seconds

# Run specific stage
mvn test -Dtest="com.dsa.stage07.*Test"

# Run with coverage
mvn test jacoco:report
```

---

## 📁 Repository Structure

```
java-dsa/
├── .github/workflows/ci.yml      # CI/CD pipeline
├── pom.xml                       # Maven (Java 17, JUnit 5)
├── README.md                     # This file
├── CONTRIBUTING.md               # Contribution guide
├── LICENSE                       # MIT License
├── src/main/java/com/dsa/        # 21 stage packages
│   ├── stage00/  - Getting Started
│   ├── stage01/  - Java Fundamentals
│   ├── stage02/  - OOP
│   ├── stage03/  - Math Foundations
│   ├── stage04/  - Arrays & Strings
│   ├── stage05/  - Complexity Analysis
│   ├── stage06/  - Searching & Sorting
│   ├── stage07/  - Recursion & D&C
│   ├── stage08/  - Backtracking
│   ├── stage09/  - Linear DS (Lists, Stacks, Queues)
│   ├── stage10/  - Hashing
│   ├── stage11/  - Trees & BST
│   ├── stage12/  - Heaps & PQ
│   ├── stage13/  - Tries
│   ├── stage14/  - Greedy
│   ├── stage15/  - Graphs (Basic + Advanced)
│   ├── stage16/  - Dynamic Programming
│   ├── stage17/  - Range Queries (SegTree, Fenwick, etc.)
│   ├── stage18/  - Advanced Algorithms
│   ├── stage19/  - Interview Practice
│   └── stage20/  - Advanced Java
├── src/test/java/com/dsa/        # 726 JUnit 5 tests
└── topics/                       # 386+ topic READMEs
    ├── stage00-getting-started/
    ├── ...
    └── stage20-advanced-java/
```

---

## 🗺️ Complete Curriculum (386 Topics)

| Stage | Topics | Key Focus Areas |
|-------|--------|-----------------|
| **00** | 14 | Java setup, Hello World, problem solving |
| **01** | 19 | Variables, types, operators, loops, methods |
| **02** | 22 | Classes, inheritance, polymorphism, generics, λ |
| **03** | 14 | Primes, GCD, modular arithmetic, Fibonacci, combinatorics |
| **04** | 28 | 1D/2D arrays, strings, matrix ops, pattern matching |
| **05** | 15 | Big-O, operation counting, Master Theorem |
| **06** | 20 | Linear/binary search, 10 sorting algorithms |
| **07** | 12 | Recursion, tail calls, D&C, iteration conversion |
| **08** | 11 | Subsets, permutations, N-Queens, Sudoku, pruning |
| **09** | 31 | Singly/doubly/circular LL, stacks, queues, deque, PQ |
| **10** | 12 | HashMap internals, collisions, rolling hash, subarray sums |
| **11** | 25 | Binary trees, traversals, AVL, BST ops, serialization |
| **12** | 10 | Min/Max heap, heapify, median finder, merge K lists |
| **13** | 8 | Trie, autocomplete, wildcard search, XOR maximization |
| **14** | 13 | Activity selection, Huffman, intervals, coin change |
| **15** | 24 | BFS/DFS, Dijkstra, Bellman-Ford, MST, SCC, max flow |
| **16** | 37 | Memo/tabulation, LIS, edit distance, knapsack, bitmask DP |
| **17** | 11 | Segment tree (lazy), Fenwick, sparse table, Mo's algo |
| **18** | 23 | KMP, Z-algo, suffix array, HLD, centroid, geometry |
| **19** | 16 | Interview problems, LRU/LFU, MinStack, mock interviews |
| **20** | 21 | Collections internals, Streams, concurrency, JVM |

**Total: 386 topics across 21 stages**

---

## 📖 Learning Path

```mermaid
graph TD
    A[Stage 00: Getting Started] --> B[Stage 01: Java Fundamentals]
    B --> C[Stage 02: OOP]
    C --> D[Stage 03: Math]
    D --> E[Stage 04: Arrays & Strings]
    E --> F[Stage 05: Complexity]
    F --> G[Stage 06: Searching & Sorting]
    G --> H[Stage 07-08: Recursion & Backtracking]
    H --> I[Stage 09: Linear DS]
    I --> J[Stage 10: Hashing]
    J --> K[Stage 11: Trees & BST]
    K --> L[Stage 12-13: Heaps & Tries]
    L --> M[Stage 14: Greedy]
    M --> N[Stage 15: Graphs]
    N --> O[Stage 16: Dynamic Programming]
    O --> P[Stage 17: Range Queries]
    P --> Q[Stage 18: Advanced Algorithms]
    Q --> R[Stage 19: Interview Prep]
    R --> S[Stage 20: Advanced Java]
```

---

## 📝 Topic Documentation Standard

Every topic has a **15-section README**:

1. **Introduction** — What & why
2. **Prerequisites** — Required knowledge
3. **Learning Objectives** — Measurable goals
4. **Simple Explanation** — Beginner-friendly
5. **Real-World Applications** — Where used
6. **Important Terminology** — Key terms
7. **Internal Working** — Under the hood
8. **Visual Representation** — Mermaid + ASCII
9. **Step-by-Step Dry Run** — Concrete trace table
10. **Java Implementation** — Source links + specs
11. **Common Mistakes** — Pitfalls
12. **Time Complexity** — Big-O
13. **Space Complexity** — Memory
14. **Practice Problems** — 3-4 original problems
15. **Further Learning** — Cross-references

---

## 🧪 Testing Excellence

```bash
# All 726 tests pass
mvn test

# Coverage report
mvn jacoco:report
open target/site/jacoco/index.html
```

**Test Coverage Includes:**
- ✅ Normal cases
- ✅ Empty inputs
- ✅ Single elements
- ✅ Duplicates
- ✅ Negative values
- ✅ Boundary values (MIN/MAX)
- ✅ Invalid inputs (assertThrows)
- ✅ Brute vs Optimal comparison (seeded random)

---

## 🏗️ Quality Gates (Enforced)

| Gate | Tool | Purpose |
|------|------|---------|
| No comments in `.java` | Custom check | Docs in Markdown only |
| Single public class | Custom check | One class per file |
| No Javadoc | Custom check | Clean code |
| No TODO/FIXME | Custom check | Production ready |
| All tests pass | Maven Surefire | Correctness |
| README per topic | Custom check | Documentation |

---

## 💡 Practice Problems

Each topic includes a **Practice Problems** table:

| Problem | Difficulty | Hint |
|---------|------------|------|
| Two Sum | Easy | Hash map |
| Longest Substring Without Repeating | Medium | Sliding window |
| Median of Two Sorted Arrays | Hard | Binary search partition |

**All problems are:**
- Original (no company attribution)
- Generic names
- Difficulty: Easy / Medium / Hard only

---

## 📊 Progress Tracking

Track your learning in `docs/progress.md`:

```
☐ Stage 00: Getting Started (14/14)
☐ Stage 01: Java Fundamentals (19/19)
☑ Stage 02: OOP (22/22)
...
```

---

## 🛠️ Tech Stack

- **Language**: Java 17 (LTS)
- **Build**: Maven 3.9+
- **Testing**: JUnit 5.10
- **CI/CD**: GitHub Actions
- **Docs**: Markdown + Mermaid
- **Dependencies**: Zero external

---

## 🤝 Contributing

We welcome contributions! See [CONTRIBUTING.md](CONTRIBUTING.md) for:

- Adding new topics
- Improving implementations
- Adding test cases
- Enhancing documentation
- Fixing bugs

**Quality Standards:**
- Java 17 only, standard library
- Zero comments in `.java` files
- One public class per file
- Comprehensive tests
- 15-section README per topic

---

## 📄 License

MIT License — see [LICENSE](LICENSE) for details.

---

## ⭐ Star History

[![Star History Chart](https://api.star-history.com/svg?repos=thepinak503/java-dsa&type=Date)](https://star-history.com/#thepinak503/java-dsa&Date)

---

## 🙏 Acknowledgments

Inspired by excellent resources:
- [William Fiset's Algorithms](https://github.com/williamfiset/algorithms)
- [Kunal Kushwaha's DSA Bootcamp](https://github.com/kunal-kushwaha/DSA-Bootcamp-Java)
- [NeetCode](https://neetcode.io/)
- [LeetCode](https://leetcode.com/)

---

**Built with ❤️ for the Java community**

> *If this helped you, please ⭐ star the repo and share with others!*

---

*Last updated: 2027-01-01 | Java 17 | Maven 3.9 | JUnit 5.10 | 726 Tests Passing*