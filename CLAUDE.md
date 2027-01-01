# CLAUDE.md - Java DSA Repository Instructions

## Project Overview

This is a comprehensive Java 17 Data Structures & Algorithms learning repository with:
- 21 stages (00-20), 386+ topics
- 749+ JUnit 5 tests passing
- Zero external dependencies
- Per-topic documentation (15-section READMEs)

## Key Commands

```bash
# Run all tests
mvn test

# Run specific stage
mvn test -Dtest="com.dsa.stage07.*Test"

# Run with coverage
mvn test jacoco:report

# Build JAR
mvn package -DskipTests
```

## Repository Structure

```
java-dsa/
├── pom.xml                      # Maven config (Java 17, JUnit 5.10)
├── src/main/java/com/dsa/       # 21 stage packages
├── src/test/java/com/dsa/       # Test packages
├── topics/                      # 386+ topic READMEs
├── docs/                        # Generated indexes
├── .github/workflows/ci.yml     # CI/CD pipeline
├── AGENTS.md                    # Agent instructions
└── CLAUDE.md                    # This file
```

## Coding Standards (MANDATORY)

1. **Java 17 only** - No preview, no Java 21+
2. **Zero comments in .java** - All docs in Markdown
3. **One public class per file** - Filename = ClassName
4. **Standard library only** - No external deps
4. **Descriptive names** - Small methods, clear intent
5. **Edge case handling** - null, empty, boundary, duplicates
6. **IllegalArgumentException** for invalid input

## Test Requirements (JUnit 5)

Every main algorithm must test:
- Normal input
- Empty input
- Single element
- Duplicates
- Negative values
- Boundary values (MIN_VALUE, MAX_VALUE)
- Invalid input (assertThrows)

For brute vs optimal: seeded Random comparison test

## Topic Documentation (15 Sections)

Each topic in `topics/stageXX-*/NN-topic/README.md`:

1. Introduction
2. Prerequisites
3. Learning Objectives
4. Simple Explanation
5. Real-World Applications
6. Important Terminology
7. Internal Working
8. Visual Representation (Mermaid + ASCII)
9. Step-by-Step Dry Run (table)
10. Java Implementation (links + algorithm spec)
11. Common Mistakes
12. Time Complexity
13. Space Complexity
14. Practice Problems (table: Problem | Difficulty | Hint)
15. Further Learning (cross-references)

## Practice Problems Rules

- Difficulty: Easy, Medium, Hard ONLY
- Generic problem names (no company attribution)
- Brief actionable hints

## Stage Map

| Stage | Topics | Status |
|-------|--------|--------|
| 00 | 14 | ✅ Complete |
| 01 | 19 | ✅ Complete |
| 02 | 22 | ✅ Complete |
| 03 | 14 | ✅ Complete |
| 04 | 28 | ✅ Complete |
| 05 | 15 | ✅ Complete |
| 06 | 20 | ✅ Complete |
| 07 | 12 | ✅ Complete |
| 08 | 11 | ✅ Complete |
| 09 | 31 | ✅ Complete |
| 10 | 12 | ✅ Complete |
| 11 | 25 | ✅ Complete |
| 12 | 10 | ✅ Complete |
| 13 | 8 | ✅ Complete |
| 14 | 13 | ✅ Complete |
| 15 | 24 | ✅ Complete |
| 16 | 37 | 🔄 In Progress |
| 17 | 11 | 🔄 In Progress |
| 18 | 23 | 🔄 In Progress |
| 19 | 16 | 🔄 In Progress |
| 20 | 21 | ✅ Complete |

## Quality Gates (CI Enforces)

- `mvn test` - All tests pass
- No `//` or `/* */` in Java files
- Single public class per file
- No Javadoc
- No TODO/FIXME
- README per topic

## Git Workflow

```bash
# Feature branch
git checkout -b feature/stage16-dp-fundamentals

# Commit (Conventional Commits)
git commit -m "feat(stage16): Add FibonacciMemo and FibonacciTabulation"

# Push and PR
git push origin feature/stage16-dp-fundamentals
```

## Common Patterns

### DP Memoization Template
```java
public static int fib(int n) {
    if (n <= 1) return n;
    int[] memo = new int[n + 1];
    Arrays.fill(memo, -1);
    return fibMemo(n, memo);
}
private static int fibMemo(int n, int[] memo) {
    if (n <= 1) return n;
    if (memo[n] != -1) return memo[n];
    memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
    return memo[n];
}
```

### Binary Search Template
```java
int low = 0, high = n - 1;
while (low <= high) {
    int mid = low + (high - low) / 2;
    if (arr[mid] == target) return mid;
    else if (arr[mid] < target) low = mid + 1;
    else high = mid - 1;
}
return -1;
```

### Sliding Window Template
```java
int left = 0, maxLen = 0;
for (int right = 0; right < n; right++) {
    // expand window
    while (windowInvalid()) {
        // shrink window
        left++;
    }
    maxLen = Math.max(maxLen, right - left + 1);
}
```

## Documentation Generation

```bash
# Generate indexes
python3 tools/gen_docs.py
```

## Resources

- [William Fiset Algorithms](https://github.com/williamfiset/algorithms)
- [NeetCode](https://neetcode.io/)
- [LeetCode](https://leetcode.com/)

---

**Remember**: Code quality over quantity. Every file must compile, test, and document.