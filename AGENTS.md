# Agent Instructions for Java DSA Repository

This repository follows strict conventions for AI-assisted development. All agents must adhere to these rules.

## Core Principles

1. **Java 17 Only** - No preview features, no Java 21+ APIs
2. **Zero Comments in Java Files** - All documentation in Markdown
3. **One Public Class Per File** - Filename matches class name exactly
4. **Standard Library Only** - No external dependencies
5. **Comprehensive Tests** - JUnit 5, cover all edge cases

## File Structure

```
src/main/java/com/dsa/stageXX/...   # Production code
src/test/java/com/dsa/stageXX/...   # Test code
topics/stageXX-*/NN-topic/README.md # Documentation (15 sections)
```

## Code Standards

- No `//` or `/* */` comments in `.java` files
- No Javadoc
- No TODO/FIXME
- Single public class per file
- Descriptive method names
- Handle edge cases (null, empty, boundary)
- Throw `IllegalArgumentException` for invalid input

## Test Standards (JUnit 5)

```java
@Test void normalCase() { assertEquals(expected, MyClass.method(input)); }
@Test void emptyCase() { /* test empty input */ }
@Test void singleElement() { /* test single element */ }
@Test void duplicates() { /* test duplicates */ }
@Test void negativeValues() { /* test negatives */ }
@Test void boundaryValues() { /* test Integer.MIN/MAX */ }
@Test void invalidInput() { assertThrows(IllegalArgumentException.class, () -> MyClass.method(invalid)); }
```

## Topic README Structure (15 Sections)

1. Introduction
2. Prerequisites
3. Learning Objectives
4. Simple Explanation
5. Real-World Applications
6. Important Terminology
7. Internal Working
8. Visual Representation (Mermaid + ASCII)
9. Step-by-Step Dry Run (concrete table)
10. Java Implementation (links to source)
11. Common Mistakes
12. Time Complexity
13. Space Complexity
14. Practice Problems (table with Easy/Medium/Hard)
15. Further Learning

## Quality Gates (Automated)

- All tests pass: `mvn test`
- No comments in Java files
- Single public class per file
- No Javadoc
- No TODO/FIXME
- All topics have README.md

## Stage Completion Checklist

- [ ] All Java classes implemented
- [ ] All tests written and passing
- [ ] Topic READMEs complete (15 sections each)
- [ ] Practice problems added (3-4 per topic)
- [ ] Cross-references in section 15
- [ ] Mermaid diagrams in section 8

## Git Workflow

- Feature branches: `feature/stageXX-topic`
- Commit message: Conventional Commits format
- PR must pass all quality gates
- No direct pushes to main