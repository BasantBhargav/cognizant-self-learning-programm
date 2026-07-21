package com.junit.exercises;

/**
 * Exercise 1: Parameterized Tests
 * 
 * This class checks if a number is even.
 */
public class EvenChecker {

  /**
   * Checks if a number is even
   * 
   * @param number the number to check
   * @return true if the number is even, false otherwise
   */
  public boolean isEven(int number) {
    return number % 2 == 0;
  }

  /**
   * Checks if a number is odd
   * 
   * @param number the number to check
   * @return true if the number is odd, false otherwise
   */
  public boolean isOdd(int number) {
    return number % 2 != 0;
  }
}
