package com.junit.exercises;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Exercise 3: Assertions in JUnit
 * 
 * Scenario:
 * You need to use different assertions in JUnit to validate your test results.
 * 
 * This test class demonstrates various JUnit assertions:
 * - assertEquals() : Asserts that two values are equal
 * - assertTrue() : Asserts that a condition is true
 * - assertFalse() : Asserts that a condition is false
 * - assertNull() : Asserts that an object is null
 * - assertNotNull() : Asserts that an object is not null
 * - assertSame() : Asserts that two objects refer to the same object
 * - assertNotSame() : Asserts that two objects do not refer to the same object
 * - assertArrayEquals() : Asserts that two arrays are equal
 */
public class Exercise3_AssertionsTest {
    
    /**
     * Test assertEquals assertion
     */
    @Test
    public void testAssertEquals() {
        int actual = 2 + 3;
        int expected = 5;
        assertEquals("2 + 3 should equal 5", expected, actual);
    }
    
    /**
     * Test assertTrue assertion
     */
    @Test
    public void testAssertTrue() {
        assertTrue("5 is greater than 3", 5 > 3);
        assertTrue("String contains 'Hello'", "Hello World".contains("Hello"));
    }
    
    /**
     * Test assertFalse assertion
     */
    @Test
    public void testAssertFalse() {
        assertFalse("5 is not less than 3", 5 < 3);
        assertFalse("String does not contain 'xyz'", "Hello World".contains("xyz"));
    }
    
    /**
     * Test assertNull assertion
     */
    @Test
    public void testAssertNull() {
        String nullString = null;
        assertNull("String should be null", nullString);
    }
    
    /**
     * Test assertNotNull assertion
     */
    @Test
    public void testAssertNotNull() {
        Object obj = new Object();
        assertNotNull("Object should not be null", obj);
        
        String name = "John";
        assertNotNull("Name should not be null", name);
    }
    
    /**
     * Test assertSame assertion
     */
    @Test
    public void testAssertSame() {
        String str1 = "Java";
        String str2 = str1;
        assertSame("Both strings refer to the same object", str1, str2);
    }
    
    /**
     * Test assertNotSame assertion
     */
    @Test
    public void testAssertNotSame() {
        String str1 = "Java";
        String str2 = new String("Java");
        assertNotSame("Strings refer to different objects", str1, str2);
    }
    
    /**
     * Test assertArrayEquals assertion
     */
    @Test
    public void testAssertArrayEquals() {
        int[] expected = {1, 2, 3, 4, 5};
        int[] actual = {1, 2, 3, 4, 5};
        assertArrayEquals("Arrays should be equal", expected, actual);
    }
    
    /**
     * Test all assertions together
     */
    @Test
    public void testAllAssertions() {
        // Assert equals
        assertEquals("Test with message", 5, 2 + 3);
        
        // Assert true
        assertTrue("5 > 3", 5 > 3);
        
        // Assert false
        assertFalse("5 < 3", 5 < 3);
        
        // Assert null
        assertNull("null value", null);
        
        // Assert not null
        assertNotNull("new object", new Object());
        
        // Assert array equals
        assertArrayEquals("arrays", new int[]{1, 2}, new int[]{1, 2});
    }
}
