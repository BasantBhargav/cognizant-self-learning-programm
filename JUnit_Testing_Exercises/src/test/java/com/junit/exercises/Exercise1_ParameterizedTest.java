package com.junit.exercises;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Exercise 1: Parameterized Tests
 * 
 * Scenario:
 * You want to test a method that checks if a number is even. Instead of writing
 * multiple
 * test cases, you will use parameterized tests to run the same test with
 * different inputs.
 * 
 * Key Concepts:
 * - @ParameterizedTest: Marks a method as a parameterized test
 * - @ValueSource: Provides a single array of values as parameters
 * - @CsvSource: Provides CSV formatted parameters (multiple columns)
 * - @DisplayName: Provides a custom display name for the test
 */
@DisplayName("Parameterized Tests for EvenChecker")
public class Exercise1_ParameterizedTest {

  private EvenChecker evenChecker = new EvenChecker();

  /**
   * Test isEven method with multiple values using @ValueSource
   * This test will run 5 times, once for each value provided
   * 
   * @param number the even number to test
   */
  @ParameterizedTest
  @ValueSource(ints = { 2, 4, 6, 8, 10 })
  @DisplayName("Test that even numbers are correctly identified")
  public void testIsEvenWithEvenNumbers(int number) {
    // ARRANGE - evenChecker is already initialized

    // ACT
    boolean result = evenChecker.isEven(number);

    // ASSERT
    assertTrue(result, number + " should be even");
  }

  /**
   * Test isEven method with odd numbers
   * This test will run 5 times, once for each odd value provided
   * 
   * @param number the odd number to test
   */
  @ParameterizedTest
  @ValueSource(ints = { 1, 3, 5, 7, 9 })
  @DisplayName("Test that odd numbers are not identified as even")
  public void testIsEvenWithOddNumbers(int number) {
    // ARRANGE

    // ACT
    boolean result = evenChecker.isEven(number);

    // ASSERT
    assertFalse(result, number + " should not be even");
  }

  /**
   * Test isOdd method with odd numbers using @ValueSource
   * 
   * @param number the odd number to test
   */
  @ParameterizedTest
  @ValueSource(ints = { 1, 3, 5, 7, 9, 11 })
  @DisplayName("Test that odd numbers are correctly identified")
  public void testIsOddWithOddNumbers(int number) {
    // ARRANGE

    // ACT
    boolean result = evenChecker.isOdd(number);

    // ASSERT
    assertTrue(result, number + " should be odd");
  }

  /**
   * Test with negative numbers
   * 
   * @param number the negative number to test
   */
  @ParameterizedTest
  @ValueSource(ints = { -2, -4, -6, -8 })
  @DisplayName("Test with negative even numbers")
  public void testIsEvenWithNegativeNumbers(int number) {
    // ARRANGE

    // ACT
    boolean result = evenChecker.isEven(number);

    // ASSERT
    assertTrue(result, number + " should be even");
  }

  /**
   * Parameterized test with CSV source
   * This allows testing with multiple parameters and assertions
   * Format: "number,expectedIsEven"
   * 
   * @param number         the number to test
   * @param expectedIsEven expected result of isEven()
   */
  @ParameterizedTest
  @CsvSource({
      "2, true", // 2 is even
      "3, false", // 3 is odd
      "4, true", // 4 is even
      "5, false", // 5 is odd
      "0, true", // 0 is even
      "-1, false", // -1 is odd
      "-2, true", // -2 is even
      "100, true" // 100 is even
  })
  @DisplayName("Test isEven with CSV source")
  public void testIsEvenWithCsvSource(int number, boolean expectedIsEven) {
    // ARRANGE

    // ACT
    boolean result = evenChecker.isEven(number);

    // ASSERT
    assertEquals(expectedIsEven, result,
        "isEven(" + number + ") should return " + expectedIsEven);
  }

  /**
   * Test with zero
   */
  @ParameterizedTest
  @ValueSource(ints = { 0 })
  @DisplayName("Test that zero is even")
  public void testIsEvenWithZero(int number) {
    // ARRANGE

    // ACT
    boolean result = evenChecker.isEven(number);

    // ASSERT
    assertTrue(result, "Zero should be even");
  }
}
