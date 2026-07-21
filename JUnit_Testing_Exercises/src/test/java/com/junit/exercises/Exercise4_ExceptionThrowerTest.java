package com.junit.exercises;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Exercise 4: Exception Testing
 * 
 * Scenario:
 * You want to test that a method throws the expected exception.
 * 
 * Key Concepts:
 * - assertThrows(): Asserts that a method throws a specific exception
 * - assertDoesNotThrow(): Asserts that a method does not throw an exception
 * - assertThrowsExactly(): Asserts that the exact exception type is thrown (not
 * subclass)
 * - getMessage(): Get the exception message
 * - getCause(): Get the cause of the exception
 */
@DisplayName("Exception Testing")
public class Exercise4_ExceptionThrowerTest {

  private ExceptionThrower exceptionThrower = new ExceptionThrower();

  /**
   * Test that divide by zero throws ArithmeticException
   */
  @Test
  @DisplayName("Test divide by zero throws ArithmeticException")
  public void testDivideByZeroThrowsException() {
    // ARRANGE
    int dividend = 10;
    int divisor = 0;

    // ACT & ASSERT - assertThrows checks that exception is thrown
    ArithmeticException exception = assertThrows(
        ArithmeticException.class,
        () -> exceptionThrower.divide(dividend, divisor),
        "divide(10, 0) should throw ArithmeticException");

    // ASSERT - verify exception message
    assertEquals("Cannot divide by zero", exception.getMessage());
  }

  /**
   * Test that valid division does not throw exception
   */
  @Test
  @DisplayName("Test valid division does not throw exception")
  public void testValidDivisionDoesNotThrow() {
    // ARRANGE
    int dividend = 10;
    int divisor = 2;

    // ACT & ASSERT - assertDoesNotThrow checks that no exception is thrown
    int result = assertDoesNotThrow(
        () -> exceptionThrower.divide(dividend, divisor),
        "divide(10, 2) should not throw exception");

    // ASSERT - verify result
    assertEquals(5, result);
  }

  /**
   * Test that invalid string throws NumberFormatException
   */
  @Test
  @DisplayName("Test parseInteger with invalid string throws NumberFormatException")
  public void testParseInvalidStringThrowsException() {
    // ARRANGE
    String invalidString = "abc";

    // ACT & ASSERT
    assertThrows(
        NumberFormatException.class,
        () -> exceptionThrower.parseInteger(invalidString),
        "parseInteger('abc') should throw NumberFormatException");
  }

  /**
   * Test that null string throws NumberFormatException
   */
  @Test
  @DisplayName("Test parseInteger with null string throws NumberFormatException")
  public void testParseNullStringThrowsException() {
    // ARRANGE
    String nullString = null;

    // ACT & ASSERT
    assertThrows(
        NumberFormatException.class,
        () -> exceptionThrower.parseInteger(nullString),
        "parseInteger(null) should throw NumberFormatException");
  }

  /**
   * Test that valid string parsing succeeds
   */
  @Test
  @DisplayName("Test parseInteger with valid string succeeds")
  public void testParseValidStringSucceeds() {
    // ARRANGE
    String validString = "42";

    // ACT & ASSERT
    int result = assertDoesNotThrow(
        () -> exceptionThrower.parseInteger(validString),
        "parseInteger('42') should not throw exception");

    // ASSERT
    assertEquals(42, result);
  }

  /**
   * Test that accessing out-of-bounds index throws IndexOutOfBoundsException
   */
  @Test
  @DisplayName("Test getArrayElement with invalid index throws exception")
  public void testGetArrayElementWithInvalidIndexThrowsException() {
    // ARRANGE
    int[] array = { 1, 2, 3 };
    int invalidIndex = 5;

    // ACT & ASSERT
    IndexOutOfBoundsException exception = assertThrows(
        IndexOutOfBoundsException.class,
        () -> exceptionThrower.getArrayElement(array, invalidIndex),
        "getArrayElement(array, 5) should throw IndexOutOfBoundsException");

    // ASSERT
    assertTrue(exception.getMessage().contains("5"));
  }

  /**
   * Test that accessing negative index throws IndexOutOfBoundsException
   */
  @Test
  @DisplayName("Test getArrayElement with negative index throws exception")
  public void testGetArrayElementWithNegativeIndexThrowsException() {
    // ARRANGE
    int[] array = { 1, 2, 3 };
    int negativeIndex = -1;

    // ACT & ASSERT
    assertThrows(
        IndexOutOfBoundsException.class,
        () -> exceptionThrower.getArrayElement(array, negativeIndex),
        "getArrayElement(array, -1) should throw IndexOutOfBoundsException");
  }

  /**
   * Test that valid array access succeeds
   */
  @Test
  @DisplayName("Test getArrayElement with valid index succeeds")
  public void testGetArrayElementWithValidIndexSucceeds() {
    // ARRANGE
    int[] array = { 10, 20, 30 };
    int validIndex = 1;

    // ACT & ASSERT
    int result = assertDoesNotThrow(
        () -> exceptionThrower.getArrayElement(array, validIndex),
        "getArrayElement(array, 1) should not throw exception");

    // ASSERT
    assertEquals(20, result);
  }

  /**
   * Test that custom exception is thrown
   */
  @Test
  @DisplayName("Test throwCustomException throws IllegalArgumentException")
  public void testThrowCustomException() {
    // ACT & ASSERT
    IllegalArgumentException exception = assertThrows(
        IllegalArgumentException.class,
        () -> exceptionThrower.throwCustomException(),
        "throwCustomException() should throw IllegalArgumentException");

    // ASSERT
    assertEquals("This is a custom exception", exception.getMessage());
  }

  /**
   * Test exception type checking with assertThrowsExactly
   */
  @Test
  @DisplayName("Test exception type with assertThrowsExactly")
  public void testExceptionTypeWithAssertThrowsExactly() {
    // ACT & ASSERT - assertThrowsExactly checks for exact type, not subclass
    assertThrowsExactly(
        IllegalArgumentException.class,
        () -> exceptionThrower.throwCustomException(),
        "Should throw exactly IllegalArgumentException");
  }
}
