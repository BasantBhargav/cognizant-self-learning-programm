package com.junit.exercises;

/**
 * Exercise 4: Exception Testing
 * 
 * This class demonstrates methods that throw different exceptions.
 */
public class ExceptionThrower {

  /**
   * Divides two numbers
   * 
   * @param dividend the dividend
   * @param divisor  the divisor
   * @return the quotient
   * @throws ArithmeticException if divisor is zero
   */
  public int divide(int dividend, int divisor) {
    if (divisor == 0) {
      throw new ArithmeticException("Cannot divide by zero");
    }
    return dividend / divisor;
  }

  /**
   * Parses a string to an integer
   * 
   * @param str the string to parse
   * @return the parsed integer
   * @throws NumberFormatException if string is not a valid integer
   */
  public int parseInteger(String str) {
    if (str == null) {
      throw new NumberFormatException("String cannot be null");
    }
    return Integer.parseInt(str);
  }

  /**
   * Gets element from array at specified index
   * 
   * @param array the array
   * @param index the index
   * @return the element at the specified index
   * @throws IndexOutOfBoundsException if index is out of bounds
   */
  public int getArrayElement(int[] array, int index) {
    if (index < 0 || index >= array.length) {
      throw new IndexOutOfBoundsException("Index " + index + " out of bounds for array of length " + array.length);
    }
    return array[index];
  }

  /**
   * Throws a custom exception
   * 
   * @throws IllegalArgumentException always
   */
  public void throwCustomException() {
    throw new IllegalArgumentException("This is a custom exception");
  }
}
