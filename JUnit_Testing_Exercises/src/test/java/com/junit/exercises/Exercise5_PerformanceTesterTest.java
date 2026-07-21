package com.junit.exercises;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.DisplayName;
import java.util.concurrent.TimeUnit;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Exercise 5: Timeout and Performance Testing
 * 
 * Scenario:
 * You want to ensure that a method completes within a specified time limit.
 * 
 * Key Concepts:
 * - @Timeout: Specifies maximum time a test can take (default unit is seconds)
 * - @Timeout with TimeUnit: Specify custom time units (MILLISECONDS, SECONDS,
 * MINUTES)
 * - assertTimeout(): Asserts that a method completes within a time limit
 * - assertTimeoutPreemptively(): Interrupts execution if timeout is exceeded
 */
@DisplayName("Timeout and Performance Testing")
public class Exercise5_PerformanceTesterTest {

  private PerformanceTester performanceTester = new PerformanceTester();

  /**
   * Test that quick task completes within 1 second
   */
  @Test
  @Timeout(1) // Default unit is seconds
  @DisplayName("Test quick task completes within 1 second")
  public void testQuickTaskWithTimeoutAnnotation() {
    // ARRANGE

    // ACT
    boolean result = performanceTester.performQuickTask();

    // ASSERT
    assertTrue(result, "Quick task should complete");
  }

  /**
   * Test slow task with timeout using assertTimeout
   * This does NOT interrupt the task, it just waits for completion
   */
  @Test
  @DisplayName("Test slow task with assertTimeout")
  public void testSlowTaskWithAssertTimeout() {
    // ARRANGE

    // ACT & ASSERT - assertTimeout waits for the execution to complete
    assertTimeout(
        java.time.Duration.ofSeconds(6),
        () -> performanceTester.performSlowTask(),
        "Slow task should complete within 6 seconds");
  }

  /**
   * Test that slow task fails with shorter timeout
   * Uses assertTimeoutPreemptively which interrupts execution
   */
  @Test
  @DisplayName("Test slow task fails with shorter timeout")
  public void testSlowTaskFailsWithShorterTimeout() {
    // ARRANGE

    // ACT & ASSERT - assertTimeoutPreemptively will throw AssertionFailedError
    // since task takes 5 seconds but we only allow 2 seconds
    assertThrows(
        org.opentest4j.AssertionFailedError.class,
        () -> assertTimeoutPreemptively(
            java.time.Duration.ofSeconds(2),
            () -> performanceTester.performSlowTask()));
  }

  /**
   * Test calculation with timeout
   */
  @Test
  @Timeout(value = 100, unit = TimeUnit.MILLISECONDS)
  @DisplayName("Test quick calculation within 100 milliseconds")
  public void testQuickCalculationWithMillisecondTimeout() {
    // ARRANGE
    long n = 1000;

    // ACT
    long result = performanceTester.calculateSum(n);

    // ASSERT
    assertEquals(500500, result, "Sum of 1 to 1000 should be 500500");
  }

  /**
   * Test task with custom delay within timeout
   */
  @Test
  @DisplayName("Test task with 500ms delay within 1 second timeout")
  public void testTaskWithCustomDelayWithinTimeout() {
    // ARRANGE
    long delayInMillis = 500;

    // ACT & ASSERT
    boolean result = assertDoesNotThrow(
        () -> performanceTester.performTaskWithDelay(delayInMillis),
        "Task with 500ms delay should complete within timeout");

    assertTrue(result);
  }

  /**
   * Test search operation with timeout
   */
  @Test
  @Timeout(value = 500, unit = TimeUnit.MILLISECONDS)
  @DisplayName("Test search operation completes quickly")
  public void testSearchOperationWithTimeout() {
    // ARRANGE
    int[] array = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
    int value = 7;

    // ACT
    int index = performanceTester.search(array, value);

    // ASSERT
    assertEquals(6, index, "Value 7 should be found at index 6");
  }

  /**
   * Test that task completes with assertTimeout
   * Returns the value from the executable
   */
  @Test
  @DisplayName("Test assertTimeout with return value")
  public void testAssertTimeoutWithReturnValue() {
    // ARRANGE

    // ACT & ASSERT - assertTimeout can return a value
    boolean result = assertTimeout(
        java.time.Duration.ofSeconds(2),
        () -> performanceTester.performTaskWithDelay(500),
        "Task should complete within 2 seconds");

    // ASSERT
    assertTrue(result);
  }

  /**
   * Test multiple operations within timeout
   */
  @Test
  @Timeout(value = 1000, unit = TimeUnit.MILLISECONDS)
  @DisplayName("Test multiple operations within 1 second timeout")
  public void testMultipleOperationsWithTimeout() {
    // ARRANGE
    int[] array = new int[1000];
    for (int i = 0; i < 1000; i++) {
      array[i] = i;
    }

    // ACT
    int index1 = performanceTester.search(array, 500);
    int index2 = performanceTester.search(array, 750);
    long sum = performanceTester.calculateSum(100);

    // ASSERT
    assertEquals(500, index1);
    assertEquals(750, index2);
    assertEquals(5050, sum);
  }
}
