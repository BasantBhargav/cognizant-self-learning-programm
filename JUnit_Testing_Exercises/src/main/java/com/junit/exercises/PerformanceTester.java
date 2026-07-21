package com.junit.exercises;

/**
 * Exercise 5: Timeout and Performance Testing
 * 
 * This class contains methods for performance testing.
 */
public class PerformanceTester {

  /**
   * Performs a quick task
   * 
   * @return true when task is complete
   */
  public boolean performQuickTask() {
    try {
      Thread.sleep(100); // Sleep for 100ms
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
    return true;
  }

  /**
   * Performs a slow task
   * 
   * @return true when task is complete
   */
  public boolean performSlowTask() {
    try {
      Thread.sleep(5000); // Sleep for 5 seconds
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
    return true;
  }

  /**
   * Calculates sum of numbers from 1 to n
   * 
   * @param n the upper limit
   * @return sum of numbers from 1 to n
   */
  public long calculateSum(long n) {
    long sum = 0;
    for (long i = 1; i <= n; i++) {
      sum += i;
    }
    return sum;
  }

  /**
   * Performs task with adjustable delay
   * 
   * @param delayInMillis delay in milliseconds
   * @return true when task is complete
   */
  public boolean performTaskWithDelay(long delayInMillis) {
    try {
      Thread.sleep(delayInMillis);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
    return true;
  }

  /**
   * Searches for value in array (simulates search operation)
   * 
   * @param array the array to search
   * @param value the value to find
   * @return index of the value, or -1 if not found
   */
  public int search(int[] array, int value) {
    for (int i = 0; i < array.length; i++) {
      if (array[i] == value) {
        return i;
      }
    }
    return -1;
  }
}
