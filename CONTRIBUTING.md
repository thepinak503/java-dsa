# Contributing to Java DSA

Thank you for your interest in contributing! This repository aims to be the ultimate Java Data Structures & Algorithms learning resource.

## Code of Conduct

- Be respectful and inclusive
- Focus on educational value
- No company-specific problem claims
- Original content only

## How to Contribute

### 1. Adding New Topics

1. Check if the topic exists in `topics/stageXX-*/`
2. Create a new directory with format: `NN-topic-slug/`
3. Add a comprehensive `README.md` with all 15 sections
4. Implement Java classes in `src/main/java/com/dsa/stageXX/`
5. Add tests in `src/test/java/com/dsa/stageXX/`

### 2. Improving Existing Content

- Fix bugs in implementations
- Add more test cases
- Enhance README explanations
- Add Mermaid diagrams
- Improve dry-run examples

### 3. Pull Request Process

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/topic-name`
3. Make your changes
4. Run tests: `mvn test`
5. Ensure quality gates pass (no comments, single public class, etc.)
6. Submit PR with clear description

## Code Standards

### Java Files

- **Java 17 only** - No preview features
- **Zero comments** - All documentation in Markdown
- **One public class per file** - Filename matches class name
- **Standard library only** - No external dependencies
- **Descriptive names** - Small methods, clear intent
- **Edge case handling** - Throw `IllegalArgumentException` for invalid input

### Tests (JUnit 5)

```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyClassTest {
    @Test void normalCase() { assertEquals(expected, MyClass.method(input)); }
    @Test void emptyCase() { /* test empty input */ }
    @Test void singleElement() { /* test single element */ }
    @Test void duplicates() { /* test duplicates */ }
    @Test void negativeValues() { /* test negatives */ }
    @Test void boundaryValues() { /* test boundaries */ }
    @Test void invalidInput() { assertThrows(IllegalArgumentException.class, () -> MyClass.method(invalid)); }
}
```

### Topic README Structure (15 Sections)

1. **Introduction** - What this topic covers
2. **Prerequisites** - Required prior knowledge
3. **Learning Objectives** - What you'll learn
4. **Simple Explanation** - Beginner-friendly overview
5. **Real-World Applications** - Practical use cases
6. **Important Terminology** - Key terms defined
7. **Internal Working** - How it works under the hood
8. **Visual Representation** - Mermaid diagram + ASCII art
9. **Step-by-Step Dry Run** - Concrete example with table
10. **Java Implementation** - Links to source files
11. **Common Mistakes** - Pitfalls to avoid
12. **Time Complexity** - Big-O analysis
13. **Space Complexity** - Memory analysis
14. **Practice Problems** - Table with Easy/Medium/Hard
15. **Further Learning** - Links to related topics

### Practice Problems Format

```markdown
| Problem | Difficulty | Hint |
|---------|------------|------|
| Reverse Array | Easy | Use two pointers |
| Find Duplicate | Medium | Hash set or Floyd's cycle |
| Median of Two Sorted Arrays | Hard | Binary search partition |
```

- Difficulty: **Easy**, **Medium**, or **Hard** only
- Generic problems - no company attribution
- Brief, actionable hints

## Stage Structure

| Stage | Focus | Status |
|-------|-------|--------|
| 00 | Getting Started | ✅ Complete |
| 01 | Java Fundamentals | ✅ Complete |
| 02 | OOP | ✅ Complete |
| 03 | Math Foundations | ✅ Complete |
| 04 | Arrays & Strings | ✅ Complete |
| 05 | Complexity | ✅ Complete |
| 06 | Searching & Sorting | ✅ Complete |
| 07 | Recursion & D&C | ✅ Complete |
| 08 | Backtracking | ✅ Complete |
| 09 | Linear DS | ✅ Complete |
| 10 | Hashing | ✅ Complete |
| 11 | Trees & BST | ✅ Complete |
| 12 | Heaps | ✅ Complete |
| 13 | Tries | 📝 Stubs |
| 14 | Greedy | ✅ Complete |
| 15 | Graphs | ✅ Complete |
| 16 | DP | 📝 Stubs |
| 17 | Range Queries | 📝 Stubs |
| 18 | Advanced Algorithms | 📝 Stubs |
| 19 | Interview Practice | 📝 Stubs |
| 20 | Advanced Java | ✅ Complete |

## Quality Gates (Automated)

Every PR must pass:
- ✅ All tests pass (`mvn test`)
- ✅ No `//` comments in Java files
- ✅ No `/* */` Javadoc in Java files
- ✅ Single public class per file
- ✅ No TODO/FIXME in source
- ✅ All topics have README.md

## Getting Help

- Check existing issues
- Review similar topics for patterns
- Ask questions in PR discussions

## Recognition

Contributors will be acknowledged in:
- README.md contributors section
- Release notes
- GitHub contributors graph

---

*This project follows semantic versioning. See [CHANGELOG.md](CHANGELOG.md) for version history.*