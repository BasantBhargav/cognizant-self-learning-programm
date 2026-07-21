package com.junit.exercises;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Exercise 2: Writing Basic JUnit Tests
 * 
 * Scenario:
 * You need to write basic JUnit tests for a simple Java class.
 * 
 * This test class demonstrates:
 * - Basic test methods with @Test annotation
 * - Testing different methods of Calculator class
 * - Using assertEquals for comparing expected and actual values
 */
public class Exercise2_BasicJUnitTest {
    
    private Calculator calculator = new Calculator();
    
    /**
     * Test the add method
     */
    @Test
    public void testAddition() {
        int result = calculator.add(5, 3);
        assertEquals("5 + 3 should equal 8", 8, result);
    }
    
    /**
     * Test the subtract method
     */
    @Test
    public void testSubtraction() {
        int result = calculator.subtract(10, 4);
        assertEquals("10 - 4 should equal 6", 6, result);
    }
    
    /**
     * Test the multiply method
     */
    @Test
    public void testMultiplication() {
        int result = calculator.multiply(6, 7);
        assertEquals("6 * 7 should equal 42", 42, result);
    }
    
    /**
     * Test the divide method
     */
    @Test
    public void testDivision() {
        int result = calculator.divide(20, 4);
        assertEquals("20 / 4 should equal 5", 5, result);
    }
    
    /**
     * Test division by zero throws exception
     */
    @Test(expected = IllegalArgumentException.class)
    public void testDivisionByZero() {
        calculator.divide(10, 0);
    }
}
