# Testing Guide

## Running Tests

### Run All Tests
```bash
mvn test
```

### Run Tests for a Specific Stage
```bash
mvn test -Dtest="com.dsa.stage07.*Test"
```

### Run Tests for a Specific Class
```bash
mvn test -Dtest=ClassNameTest
```

### Run Specific Test Methods
```bash
mvn test -Dtest=ClassNameTest#methodName
```

## Test Output Location

JUnit 5 test reports are written to:
```
target/surefire-reports/
```

- `TEST-*.xml` files contain JUnit XML results
- `com.dsa.*.txt` files contain plain text failure output

## Continuous Integration

For CI/CD pipelines, Maven test is the standard entry point. Tests are deterministic (no sleeps, no timing-dependent assertions) and run in parallel where safe.

## Writing Tests

All tests follow these patterns:

```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExampleTest {
    
    @Test
    void normalCase() {
        assertEquals(expected, Example.method(input));
    }
    
    @Test
    void edgeCase() {
        // test boundary values
    }
    
    @Test
    void emptyCase() {
        // test empty input
    }
    
    @Test
    void invalidCase() {
        assertThrows(IllegalArgumentException.class, 
            () -> Example.method(invalidInput));
    }
}
```

## Coverage Requirements

Each topic's main algorithm must have tests covering:
- Normal input
- Empty/minimal input
- Single-element input
- Duplicate values (where relevant)
- Negative values (where applicable)
- Boundary values
- Invalid input (assertThrows)

For brute vs optimal implementations, include:
- Fixed test cases comparing both
- Seeded random comparison test