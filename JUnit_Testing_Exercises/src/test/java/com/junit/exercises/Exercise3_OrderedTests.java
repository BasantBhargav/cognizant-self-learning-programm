package com.junit.exercises;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Exercise 3: Test Execution Order
 * 
 * Scenario:
 * You want to control the order in which tests are executed.
 * 
 * Key Concepts:
 * - @TestMethodOrder: Specifies the order in which tests should be executed
 * - @Order: Specifies the priority order of a test method
 * - MethodOrderer.OrderAnnotation: Orders tests by @Order annotation
 * - MethodOrderer.MethodName: Orders tests alphabetically by method name
 * - MethodOrderer.Random: Orders tests randomly
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Test Method Ordering")
public class Exercise3_OrderedTests {

  private static StringBuilder executionLog = new StringBuilder();

  /**
   * First test to execute (lowest @Order value)
   */
  @Test
  @Order(1)
  @DisplayName("First test - Setup")
  public void testA_First() {
    System.out.println("Executing test 1");
    executionLog.append("Test1-");
    assertEquals(1, 1, "First test");
  }

  /**
   * Second test to execute
   */
  @Test
  @Order(2)
  @DisplayName("Second test - Operation 1")
  public void testB_Second() {
    System.out.println("Executing test 2");
    executionLog.append("Test2-");
    assertEquals(2, 1 + 1, "Second test");
  }

  /**
   * Third test to execute
   */
  @Test
  @Order(3)
  @DisplayName("Third test - Operation 2")
  public void testC_Third() {
    System.out.println("Executing test 3");
    executionLog.append("Test3-");
    assertEquals(3, 1 + 2, "Third test");
  }

  /**
   * Fourth test to execute
   */
  @Test
  @Order(4)
  @DisplayName("Fourth test - Operation 3")
  public void testD_Fourth() {
    System.out.println("Executing test 4");
    executionLog.append("Test4-");
    assertEquals(4, 2 + 2, "Fourth test");
  }

  /**
   * Fifth test to execute (highest @Order value)
   */
  @Test
  @Order(5)
  @DisplayName("Fifth test - Cleanup/Verification")
  public void testE_Fifth() {
    System.out.println("Executing test 5");
    executionLog.append("Test5");
    assertEquals(5, 2 + 3, "Fifth test");

    // Verify execution order
    System.out.println("Execution log: " + executionLog.toString());
  }
}
