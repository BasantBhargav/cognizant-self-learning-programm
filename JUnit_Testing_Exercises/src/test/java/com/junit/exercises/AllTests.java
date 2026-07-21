package com.junit.exercises;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

/**
 * Exercise 2: Test Suites and Categories
 * 
 * Scenario:
 * You want to group related tests into a test suite and categorize them.
 * 
 * Key Concepts:
 * - @Suite: Marks this class as a test suite
 * - @SelectClasses: Specifies which test classes to include
 * - @SelectPackages: Specifies which packages to scan for tests
 * - @SuiteDisplayName: Provides a custom display name for the suite
 * 
 * Test Suite Usage:
 * Run this class to execute all the selected test classes at once.
 * This is useful for organizing tests into logical groups.
 */
@Suite
@SuiteDisplayName("Complete JUnit Testing Exercises Suite")
@SelectClasses({
    Exercise1_ParameterizedTest.class,
    Exercise3_OrderedTests.class,
    Exercise4_ExceptionThrowerTest.class,
    Exercise5_PerformanceTesterTest.class,

    // Include original basic exercises
    Exercise2_BasicJUnitTest.class,
    Exercise3_AssertionsTest.class,
    Exercise4_AAAPatternTest.class
})
public class AllTests {
  /*
   * This class remains empty, it is used only as a holder
   * for the above annotations to define which tests to run.
   */
}
