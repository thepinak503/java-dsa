# Contributing Guide

## Code Conventions

### Package Structure
```
src/main/java/com/dsa/stageXX/<topic-package>/
src/test/java/com/dsa/stageXX/<topic-package>/
```

### Java Files

- **One public class per file**
- Filename must exactly match the public class name
- Package statement is always the first line
- **No comments, Javadoc, or TODOs**
- All explanations go in README.md
- Only standard library imports (Java 17)
- No external dependencies

### Method Naming
- Descriptive, noun-based names for data structure methods
- Predicate methods return `boolean` (e.g., `isEmpty()`, `contains()`)
- Transformation methods return new values (e.g., `sort()`, `reverse()`)

### Edge Cases
- Throw `IllegalArgumentException` for invalid input
- Document behavior for empty inputs
- Handle null where appropriate (or document rejection)

## Topic README Requirements

Each topic gets a README with 15 sections:

1. Introduction
2. Prerequisites
3. Learning objectives
4. Simple explanation
5. Real-world applications
6. Important terminology
7. Internal working
8. Visual representation (Mermaid diagram)
9. Step-by-step dry run
10. Java implementation (link to classes)
11. Common mistakes
12. Time complexity
13. Space complexity
14. Practice problems (markdown table)
15. Further learning (relative links)

## Practice Problems Guidelines

- **Difficulty**: Easy, Medium, or Hard only
- **Problem names**: Generic, no company attribution
- **Hints**: Brief, actionable guidance

Problem table format:
```markdown
| Problem | Difficulty | Hint |
|---------|------------|------|
| Title   | Easy       | Concept to apply |
```

## Submitting Changes

1. Run `mvn test` before committing
2. Ensure all tests pass
3. Add/update topic README with any new classes
4. Follow the one-class-per-file rule

## Pull Request Process

1. Create feature branch
2. Add code and tests
3. Update relevant README
4. Run full test suite locally
5. Submit PR with description of changes