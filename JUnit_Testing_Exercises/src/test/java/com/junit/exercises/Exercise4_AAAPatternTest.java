package com.junit.exercises;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Exercise 4: Arrange-Act-Assert (AAA) Pattern, Test Fixtures, Setup and Teardown Methods
 * 
 * Scenario:
 * You need to organize your tests using the Arrange-Act-Assert (AAA) pattern and use setup 
 * and teardown methods.
 * 
 * The AAA Pattern:
 * - ARRANGE: Set up test data and objects
 * - ACT: Execute the method being tested
 * - ASSERT: Verify that the results are as expected
 * 
 * Setup and Teardown:
 * - @Before: Runs before each test method (setUp)
 * - @After: Runs after each test method (tearDown)
 */
public class Exercise4_AAAPatternTest {
    
    private StringUtility stringUtility;
    
    /**
     * Setup method - runs before each test
     * This is where you initialize objects and prepare test fixtures
     */
    @Before
    public void setUp() {
        System.out.println("Setting up test fixture...");
        stringUtility = new StringUtility();
        stringUtility.setTestString("Hello");
    }
    
    /**
     * Teardown method - runs after each test
     * This is where you clean up resources and reset state
     */
    @After
    public void tearDown() {
        System.out.println("Cleaning up after test...");
        stringUtility.clear();
        stringUtility = null;
    }
    
    /**
     * Test 1: Reverse string using AAA pattern
     * 
     * Arrange: StringUtility is set up with "Hello" in @Before
     * Act: Call reverseString() method
     * Assert: Verify the result is "olleH"
     */
    @Test
    public void testReverseStringWithAAAPattern() {
        // ARRANGE - already done in @Before method
        // stringUtility is initialized with "Hello"
        
        // ACT - execute the method being tested
        String result = stringUtility.reverseString();
        
        // ASSERT - verify the result
        assertEquals("Reverse of 'Hello' should be 'olleH'", "olleH", result);
    }
    
    /**
     * Test 2: Convert to uppercase using AAA pattern
     */
    @Test
    public void testToUpperCaseWithAAAPattern() {
        // ARRANGE
        String testString = "hello";
        stringUtility.setTestString(testString);
        
        // ACT
        String result = stringUtility.toUpperCase();
        
        // ASSERT
        assertEquals("'hello' should become 'HELLO'", "HELLO", result);
    }
    
    /**
     * Test 3: Convert to lowercase using AAA pattern
     */
    @Test
    public void testToLowerCaseWithAAAPattern() {
        // ARRANGE
        String testString = "HELLO";
        stringUtility.setTestString(testString);
        
        // ACT
        String result = stringUtility.toLowerCase();
        
        // ASSERT
        assertEquals("'HELLO' should become 'hello'", "hello", result);
    }
    
    /**
     * Test 4: Demonstrate fixture independence
     * Each test gets a fresh StringUtility object
     */
    @Test
    public void testFixtureIndependence1() {
        // ARRANGE
        // stringUtility already has "Hello" from @Before
        
        // ACT
        int length = stringUtility.getTestString().length();
        
        // ASSERT
        assertEquals("Length of 'Hello' should be 5", 5, length);
    }
    
    /**
     * Test 5: Demonstrate fixture independence with different data
     */
    @Test
    public void testFixtureIndependence2() {
        // ARRANGE - modify the test fixture
        stringUtility.setTestString("World");
        
        // ACT
        String reversed = stringUtility.reverseString();
        
        // ASSERT
        assertEquals("Reverse of 'World' should be 'dlroW'", "dlroW", reversed);
    }
    
    /**
     * Test 6: Test with null value
     */
    @Test
    public void testNullHandling() {
        // ARRANGE
        stringUtility.setTestString(null);
        
        // ACT
        String result = stringUtility.reverseString();
        
        // ASSERT
        assertNull("Reverse of null should be null", result);
    }
    
    /**
     * Test 7: Test setup and teardown execution
     */
    @Test
    public void testSetupAndTeardownExecution() {
        // ARRANGE - StringUtility is set up with "Hello"
        String setupString = stringUtility.getTestString();
        
        // ACT
        boolean isNotNull = setupString != null;
        
        // ASSERT
        assertTrue("StringUtility should be initialized by @Before", isNotNull);
        assertEquals("String should be 'Hello' from @Before", "Hello", setupString);
    }
}
