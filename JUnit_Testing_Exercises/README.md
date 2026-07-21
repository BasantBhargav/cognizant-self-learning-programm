# JUnit Testing Exercises

This project contains comprehensive JUnit testing exercises covering fundamental testing concepts.

## Project Structure

```
JUnit_Testing_Exercises/
├── pom.xml                                              # Maven configuration with JUnit and Mockito dependencies
├── src/main/java/com/junit/exercises/                   # Source code (Classes to be tested)
│   ├── Calculator.java                                  # Simple calculator for Exercise 2
│   ├── StringUtility.java                               # String utility for Exercise 4
│   ├── EvenChecker.java                                 # Even/Odd checker for Exercise 1 (Advanced)
│   ├── ExceptionThrower.java                            # Exception throwing for Exercise 4 (Advanced)
│   ├── PerformanceTester.java                           # Performance testing for Exercise 5 (Advanced)
│   ├── ExternalApi.java                                 # External API interface (Mockito)
│   ├── MyService.java                                   # Service for Mockito 1 & 2
│   ├── UserRepository.java                              # Repository for Mockito 3
│   ├── NotificationService.java                         # Service for Mockito 4
│   ├── DataProcessor.java                               # Service for Mockito 5
│   ├── WorkflowService.java                             # Service for Mockito 6
│   └── ExceptionService.java                            # Service for Mockito 7
└── src/test/java/com/junit/exercises/                   # Test code
    ├── Exercise2_BasicJUnitTest.java                    # Basic JUnit tests
    ├── Exercise3_AssertionsTest.java                    # Different assertions
    ├── Exercise4_AAAPatternTest.java                    # AAA pattern with setup/teardown
    ├── Exercise1_ParameterizedTest.java                 # Parameterized tests (Advanced)
    ├── Exercise3_OrderedTests.java                      # Test method ordering (Advanced)
    ├── Exercise4_ExceptionThrowerTest.java              # Exception testing (Advanced)
    ├── Exercise5_PerformanceTesterTest.java             # Timeout & Performance testing (Advanced)
    ├── AllTests.java                                    # Test suite combining all tests
    ├── Mockito_Exercise1_MockingAndStubbing.java        # Mockito basics
    ├── Mockito_Exercise2_VerifyingInteractions.java     # Mockito verification
    ├── Mockito_Exercise3_ArgumentMatching.java          # Mockito argument matchers
    ├── Mockito_Exercise4_HandlingVoidMethods.java       # Mockito void methods
    ├── Mockito_Exercise5_MultipleReturns.java           # Mockito multiple returns
    ├── Mockito_Exercise6_VerifyingInteractionOrder.java # Mockito order verification
    └── Mockito_Exercise7_VoidMethodsWithExceptions.java # Mockito exception handling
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
- **Mockito 5.3.1** - Mocking framework
  - mockito-core - Core mocking functionality
  - mockito-junit-jupiter - Integration with JUnit 5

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

Advanced JUnit Exercises (Exercises 1-5)
├── Exercise 1 (Advanced): Parameterized Tests
├── Exercise 2 (Advanced): Test Suites and Categories
├── Exercise 3 (Advanced): Test Execution Order
├── Exercise 4 (Advanced): Exception Testing
└── Exercise 5 (Advanced): Timeout and Performance Testing

Mockito Exercises (7 Exercises)
├── Mockito Exercise 1: Mocking and Stubbing
├── Mockito Exercise 2: Verifying Interactions
├── Mockito Exercise 3: Argument Matching
├── Mockito Exercise 4: Handling Void Methods
├── Mockito Exercise 5: Multiple Returns
├── Mockito Exercise 6: Verifying Interaction Order
└── Mockito Exercise 7: Void Methods with Exceptions
```

---

## 🎓 Mockito Exercises Overview

### Mockito Exercise 1: Mocking and Stubbing

**Objective**: Create mock objects and stub methods to return predefined values.

**Test Class**: `Mockito_Exercise1_MockingAndStubbing.java`

**Key Concepts**:

- `Mockito.mock()`: Creates a mock object
- `when().thenReturn()`: Stubs a method to return a predefined value
- Mock isolation from real implementations
- Stubbing multiple methods

**Example**:

```java
ExternalApi mockApi = Mockito.mock(ExternalApi.class);
when(mockApi.getData()).thenReturn("Mock Data");
MyService service = new MyService(mockApi);
assertEquals("Mock Data", service.fetchData());
```

---

### Mockito Exercise 2: Verifying Interactions

**Objective**: Ensure that methods are called on the mock with proper verification.

**Test Class**: `Mockito_Exercise2_VerifyingInteractions.java`

**Key Concepts**:

- `verify()`: Verify a method was called
- `verify(mock, times(n))`: Verify call count
- `never()`, `atLeastOnce()`, `atLeast()`, `atMost()`: Call frequency matchers

---

### Mockito Exercise 3: Argument Matching

**Objective**: Verify that methods are called with specific or matching arguments.

**Test Class**: `Mockito_Exercise3_ArgumentMatching.java`

**Key Concepts**:

- `ArgumentMatchers`: `eq()`, `anyInt()`, `anyString()`, `any()`
- Flexible argument matching
- Combining matchers with verification

---

### Mockito Exercise 4: Handling Void Methods

**Objective**: Test void methods using `doNothing()` and verification.

**Test Class**: `Mockito_Exercise4_HandlingVoidMethods.java`

**Key Concepts**:

- `doNothing()`: Explicit void method configuration
- Verifying void method calls
- Void methods return nothing but can be verified

---

### Mockito Exercise 5: Multiple Returns

**Objective**: Stub methods to return different values on consecutive calls.

**Test Class**: `Mockito_Exercise5_MultipleReturns.java`

**Key Concepts**:

- `thenReturn(v1).thenReturn(v2)...`: Multiple return values
- Different returns on consecutive calls
- Simulating state changes

---

### Mockito Exercise 6: Verifying Interaction Order

**Objective**: Ensure that methods are called in a specific order.

**Test Class**: `Mockito_Exercise6_VerifyingInteractionOrder.java`

**Key Concepts**:

- `InOrder`: Verify the order of interactions
- `Mockito.inOrder(mock)`: Create an InOrder verifier
- Sequence validation

---

### Mockito Exercise 7: Exception Handling

**Objective**: Test void methods that throw exceptions using `doThrow()`.

**Test Class**: `Mockito_Exercise7_VoidMethodsWithExceptions.java`

**Key Concepts**:

- `doThrow()`: Make void methods throw exceptions
- Exception handling in services
- Verification with exception throwing

---

## Running Mockito Tests

```bash
# Run all Mockito exercises
mvn test

# Run specific Mockito exercise
mvn test -Dtest=Mockito_Exercise1_MockingAndStubbing
mvn test -Dtest=Mockito_Exercise2_VerifyingInteractions
mvn test -Dtest=Mockito_Exercise3_ArgumentMatching
mvn test -Dtest=Mockito_Exercise4_HandlingVoidMethods
mvn test -Dtest=Mockito_Exercise5_MultipleReturns
mvn test -Dtest=Mockito_Exercise6_VerifyingInteractionOrder
mvn test -Dtest=Mockito_Exercise7_VoidMethodsWithExceptions
```

---

## Quick Mockito Reference

### Creating Mocks

```java
MyClass mock = Mockito.mock(MyClass.class);
MyClass mock = mock(MyClass.class);  // with static import
```

### Stubbing

```java
when(mock.method()).thenReturn(value);
when(mock.method(arg)).thenReturn(value);
when(mock.method()).thenThrow(exception);
```

### Void Methods

```java
doNothing().when(mock).voidMethod();
doThrow(exception).when(mock).voidMethod();
```

### Verification

```java
verify(mock).method();
verify(mock, times(n)).method();
verify(mock, never()).method();
verify(mock, atLeastOnce()).method();

InOrder inOrder = inOrder(mock);
inOrder.verify(mock).method1();
inOrder.verify(mock).method2();
```

### Argument Matchers

```java
eq(value)     // Exact match
anyInt()      // Any integer
anyString()   // Any string
any()         // Any object
```

---

## Next Steps

After completing these exercises, explore:

- Test-Driven Development (TDD) with parameterized tests
- Advanced Mockito patterns (ArgumentCaptor, spy())
- Integration Testing with TestContainers
- Test Coverage Analysis with JaCoCo
- Spring Boot Testing Framework
- BDD Testing with Cucumber

---

**Author**: JUnit & Mockito Learning Program  
**Created**: 2026  
**Java Version**: 11+  
**Framework Versions**: JUnit 5.9.2, Mockito 5.3.1
