# JUnit Testing Exercises

This project contains comprehensive JUnit testing exercises covering fundamental testing concepts.

## Project Structure

```
JUnit_Testing_Exercises/
├── pom.xml                                              # Maven configuration with JUnit dependencies
├── src/main/java/com/junit/exercises/                   # Source code (Classes to be tested)
│   ├── Calculator.java                                  # Simple calculator for Exercise 2
│   ├── StringUtility.java                               # String utility for Exercise 4
│   ├── EvenChecker.java                                 # Even/Odd checker for Exercise 1 (Advanced)
│   ├── ExceptionThrower.java                            # Exception throwing for Exercise 4 (Advanced)
│   └── PerformanceTester.java                           # Performance testing for Exercise 5 (Advanced)
└── src/test/java/com/junit/exercises/                   # Test code
    ├── Exercise2_BasicJUnitTest.java                    # Basic JUnit tests
    ├── Exercise3_AssertionsTest.java                    # Different assertions
    ├── Exercise4_AAAPatternTest.java                    # AAA pattern with setup/teardown
    ├── Exercise1_ParameterizedTest.java                 # Parameterized tests (Advanced)
    ├── Exercise3_OrderedTests.java                      # Test method ordering (Advanced)
    ├── Exercise4_ExceptionThrowerTest.java              # Exception testing (Advanced)
    ├── Exercise5_PerformanceTesterTest.java             # Timeout & Performance testing (Advanced)
    └── AllTests.java                                    # Test suite combining all tests
```

## Exercises Overview

### Exercise 1: Setting Up JUnit

**Objective**: Set up JUnit in your Java project.

**Completed Steps**:

1. ✅ Maven project created with proper directory structure
2. ✅ JUnit dependency added to `pom.xml`
3. ✅ Test class directories configured

**Key Files**:

- `pom.xml` - Contains JUnit 4.13.2 dependency

### Exercise 2: Writing Basic JUnit Tests

**Objective**: Write basic JUnit tests for a simple Java class.

**Test Class**: `Exercise2_BasicJUnitTest.java`

**What You'll Learn**:

- Creating test methods with `@Test` annotation
- Using `assertEquals()` for assertions
- Testing multiple methods
- Using `expected` parameter for exception testing

**Example Test**:

```java
@Test
public void testAddition() {
    int result = calculator.add(5, 3);
    assertEquals("5 + 3 should equal 8", 8, result);
}
```

### Exercise 3: Assertions in JUnit

**Objective**: Use different assertions in JUnit to validate test results.

**Test Class**: `Exercise3_AssertionsTest.java`

**Assertions Covered**:

- `assertEquals()` - Compare expected vs actual values
- `assertTrue()` - Assert condition is true
- `assertFalse()` - Assert condition is false
- `assertNull()` - Assert object is null
- `assertNotNull()` - Assert object is not null
- `assertSame()` - Assert two references point to same object
- `assertNotSame()` - Assert two references point to different objects
- `assertArrayEquals()` - Assert arrays are equal

**Example**:

```java
@Test
public void testAssertEquals() {
    assertEquals("2 + 3 should equal 5", 5, 2 + 3);
}

@Test
public void testAssertTrue() {
    assertTrue("5 > 3", 5 > 3);
}
```

### Exercise 4: Arrange-Act-Assert (AAA) Pattern with Setup/Teardown

**Objective**: Organize tests using AAA pattern and manage test fixtures.

**Test Class**: `Exercise4_AAAPatternTest.java`

**Key Concepts**:

#### Arrange-Act-Assert Pattern

1. **ARRANGE**: Set up test data and objects
2. **ACT**: Execute the method being tested
3. **ASSERT**: Verify the results

#### Setup and Teardown

- `@Before`: Executes before each test method (similar to constructor)
- `@After`: Executes after each test method (similar to destructor)

**Benefits**:

- Test isolation - each test starts with fresh fixtures
- Reduced code duplication
- Clear test structure
- Easy cleanup of resources

**Example**:

```java
@Before
public void setUp() {
    stringUtility = new StringUtility();
    stringUtility.setTestString("Hello");
}

@Test
public void testReverseString() {
    // ARRANGE - done in @Before

    // ACT
    String result = stringUtility.reverseString();

    // ASSERT
    assertEquals("olleH", result);
}

@After
public void tearDown() {
    stringUtility.clear();
    stringUtility = null;
}
```

## Running the Tests

### Using Maven

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=Exercise2_BasicJUnitTest

# Run specific test method
mvn test -Dtest=Exercise2_BasicJUnitTest#testAddition
```

### Using IDE

1. Right-click on test class → Run
2. Or use keyboard shortcut (usually Ctrl+Shift+F10 in IntelliJ, Ctrl+F11 in Eclipse)

## Dependencies

The project uses:

- **JUnit 4.13.2** - Classic JUnit framework
- **JUnit 5.9.2** (Jupiter) - Modern JUnit framework
  - junit-jupiter-api - API for writing tests
  - junit-jupiter-engine - Engine for running tests
  - junit-jupiter-params - Support for parameterized tests
- **JUnit Platform 1.9.2** - Foundation for JUnit 5 test suites

## Best Practices Demonstrated

1. **Test Naming**: Descriptive test method names (`testAddition`, `testReverseString`)
2. **Assertion Messages**: Clear messages for failed assertions
3. **Test Independence**: Each test is independent and can run in any order
4. **Fixture Management**: `@Before` and `@After` for setup/cleanup
5. **Single Responsibility**: Each test focuses on one scenario
6. **AAA Pattern**: Clear structure - Arrange, Act, Assert

## Key Takeaways

- ✅ JUnit provides annotations to mark test methods
- ✅ Assertions validate expected behavior
- ✅ Setup/Teardown methods manage test fixtures
- ✅ AAA pattern makes tests readable and maintainable
- ✅ Test independence ensures reliable test execution
- ✅ Meaningful test names document test purpose

## Next Steps

After completing these exercises, explore:

- Test-Driven Development (TDD)
- Mocking and Stubbing with Mockito
- Integration Testing
- Test Coverage Analysis

---

## 🚀 ADVANCED EXERCISES

### Exercise 1 (Advanced): Parameterized Tests

**Objective**: Test a method with different inputs without writing multiple test cases.

**Test Class**: `Exercise1_ParameterizedTest.java`

**Source Class**: `EvenChecker.java`

**Key Concepts**:

- **@ParameterizedTest**: Marks a method as a parameterized test that runs multiple times
- **@ValueSource**: Provides a single array of values as test parameters
- **@CsvSource**: Provides CSV-formatted test parameters for multiple columns
- **@DisplayName**: Provides custom display names for tests

**Advantages**:

- Reduces code duplication
- Single test method for multiple input cases
- Better readability and maintainability
- Easy to add new test cases

**Example**:

```java
@ParameterizedTest
@ValueSource(ints = {2, 4, 6, 8, 10})
public void testIsEvenWithEvenNumbers(int number) {
    assertTrue(evenChecker.isEven(number));
}

@ParameterizedTest
@CsvSource({
    "2, true",
    "3, false",
    "4, true"
})
public void testIsEvenWithCsvSource(int number, boolean expected) {
    assertEquals(expected, evenChecker.isEven(number));
}
```

**Running Parameterized Tests**:

```bash
mvn test -Dtest=Exercise1_ParameterizedTest
```

---

### Exercise 2 (Advanced): Test Suites and Categories

**Objective**: Group related tests into a test suite.

**Test Suite Class**: `AllTests.java`

**Key Concepts**:

- **@Suite**: Marks a class as a test suite
- **@SelectClasses**: Specifies which test classes to include in the suite
- **@SelectPackages**: Specifies packages to scan for tests
- **@SuiteDisplayName**: Provides a custom display name for the suite

**Benefits**:

- Organize tests into logical groups
- Run multiple test classes with one command
- Better test organization in large projects
- Easy to run specific test categories

**Example**:

```java
@Suite
@SuiteDisplayName("Complete JUnit Testing Suite")
@SelectClasses({
    Exercise1_ParameterizedTest.class,
    Exercise4_ExceptionThrowerTest.class,
    Exercise5_PerformanceTesterTest.class
})
public class AllTests {
    // This class remains empty
}
```

**Running Test Suites**:

```bash
mvn test -Dtest=AllTests
```

---

### Exercise 3 (Advanced): Test Execution Order

**Objective**: Control the order in which tests are executed.

**Test Class**: `Exercise3_OrderedTests.java`

**Key Concepts**:

- **@TestMethodOrder**: Specifies how tests should be ordered
- **@Order**: Specifies the priority order of a test method
- **MethodOrderer.OrderAnnotation**: Orders tests by @Order annotation values (lowest to highest)
- **MethodOrderer.MethodName**: Orders tests alphabetically by method name
- **MethodOrderer.Random**: Orders tests randomly

**Use Cases**:

- Dependent tests (setup → execute → cleanup)
- Test initialization and verification sequence
- Performance testing with specific order

**Example**:

```java
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class Exercise3_OrderedTests {

    @Test
    @Order(1)
    public void testA_First() {
        // Setup operations
    }

    @Test
    @Order(2)
    public void testB_Second() {
        // Test operations
    }

    @Test
    @Order(3)
    public void testC_Third() {
        // Cleanup/Verification
    }
}
```

**Running Ordered Tests**:

```bash
mvn test -Dtest=Exercise3_OrderedTests
```

---

### Exercise 4 (Advanced): Exception Testing

**Objective**: Test that methods throw the expected exceptions.

**Test Class**: `Exercise4_ExceptionThrowerTest.java`

**Source Class**: `ExceptionThrower.java`

**Key Concepts**:

- **assertThrows()**: Asserts that a method throws a specific exception
- **assertDoesNotThrow()**: Asserts that a method does not throw an exception
- **assertThrowsExactly()**: Asserts the exact exception type (not subclass)
- **getMessage()**: Gets the exception message
- **getCause()**: Gets the cause of the exception

**Exception Types Tested**:

- ArithmeticException (divide by zero)
- NumberFormatException (invalid string parsing)
- IndexOutOfBoundsException (invalid array access)
- IllegalArgumentException (custom exceptions)

**Example**:

```java
@Test
public void testDivideByZeroThrowsException() {
    ArithmeticException exception = assertThrows(
        ArithmeticException.class,
        () -> exceptionThrower.divide(10, 0),
        "divide(10, 0) should throw ArithmeticException"
    );
    assertEquals("Cannot divide by zero", exception.getMessage());
}

@Test
public void testValidDivisionDoesNotThrow() {
    int result = assertDoesNotThrow(
        () -> exceptionThrower.divide(10, 2),
        "divide(10, 2) should not throw exception"
    );
    assertEquals(5, result);
}
```

**Running Exception Tests**:

```bash
mvn test -Dtest=Exercise4_ExceptionThrowerTest
```

---

### Exercise 5 (Advanced): Timeout and Performance Testing

**Objective**: Ensure that methods complete within specified time limits.

**Test Class**: `Exercise5_PerformanceTesterTest.java`

**Source Class**: `PerformanceTester.java`

**Key Concepts**:

- **@Timeout**: Specifies maximum execution time for a test (default unit: seconds)
- **@Timeout with TimeUnit**: Specify custom time units (MILLISECONDS, SECONDS, MINUTES)
- **assertTimeout()**: Asserts method completes within time limit (doesn't interrupt)
- **assertTimeoutPreemptively()**: Asserts and interrupts if timeout exceeded

**Time Units**:

- TimeUnit.MILLISECONDS
- TimeUnit.SECONDS (default)
- TimeUnit.MINUTES

**Benefits**:

- Detect performance regressions
- Ensure responsiveness
- Identify slow operations
- Prevent infinite loops or deadlocks

**Example**:

```java
@Test
@Timeout(1)  // Default unit is seconds
public void testQuickTaskWithTimeoutAnnotation() {
    boolean result = performanceTester.performQuickTask();
    assertTrue(result);
}

@Test
public void testSlowTaskWithAssertTimeout() {
    assertTimeout(
        java.time.Duration.ofSeconds(6),
        () -> performanceTester.performSlowTask(),
        "Slow task should complete within 6 seconds"
    );
}

@Test
@Timeout(value = 100, unit = TimeUnit.MILLISECONDS)
public void testQuickCalculationWithMillisecondTimeout() {
    long result = performanceTester.calculateSum(1000);
    assertEquals(500500, result);
}
```

**Running Performance Tests**:

```bash
mvn test -Dtest=Exercise5_PerformanceTesterTest
```

---

## Running All Advanced Exercises

```bash
# Run all advanced exercises
mvn test

# Run the complete test suite
mvn test -Dtest=AllTests

# Run specific advanced exercise
mvn test -Dtest=Exercise1_ParameterizedTest
mvn test -Dtest=Exercise3_OrderedTests
mvn test -Dtest=Exercise4_ExceptionThrowerTest
mvn test -Dtest=Exercise5_PerformanceTesterTest
```

---

## Advanced Concepts Summary

| Concept             | Annotation/Method                    | Purpose                            |
| ------------------- | ------------------------------------ | ---------------------------------- |
| Parameterized Tests | @ParameterizedTest, @ValueSource     | Run same test with multiple inputs |
| Test Suites         | @Suite, @SelectClasses               | Group tests together               |
| Execution Order     | @TestMethodOrder, @Order             | Control test execution sequence    |
| Exception Testing   | assertThrows(), assertDoesNotThrow() | Verify exception handling          |
| Timeout Testing     | @Timeout, assertTimeout()            | Test performance/timing            |

---

## 📚 Complete Exercise Structure

```
Basic Exercises (Exercises 1-4)
├── Exercise 1: Setting Up JUnit
├── Exercise 2: Writing Basic JUnit Tests
├── Exercise 3: Assertions in JUnit
└── Exercise 4: AAA Pattern with Setup/Teardown

Advanced Exercises (Exercises 1-5)
├── Exercise 1 (Advanced): Parameterized Tests
├── Exercise 2 (Advanced): Test Suites and Categories
├── Exercise 3 (Advanced): Test Execution Order
├── Exercise 4 (Advanced): Exception Testing
└── Exercise 5 (Advanced): Timeout and Performance Testing
```

---

## Next Steps

After completing these exercises, explore:

- Test-Driven Development (TDD) with parameterized tests
- Mocking and Stubbing with Mockito
- Integration Testing with TestContainers
- Test Coverage Analysis with JaCoCo
- Spring Boot Testing Framework

---

**Author**: JUnit Learning Program  
**Created**: 2026  
**Java Version**: 11+
