package com.junit.exercises;

/**
 * String Utility class for Exercise 4: AAA Pattern tests
 */
public class StringUtility {
    
    private String testString;
    
    /**
     * Initialize the string utility with a test string
     * @param testString the string to work with
     */
    public void setTestString(String testString) {
        this.testString = testString;
    }
    
    /**
     * Get the current test string
     * @return the test string
     */
    public String getTestString() {
        return testString;
    }
    
    /**
     * Reverse the test string
     * @return reversed string
     */
    public String reverseString() {
        if (testString == null) {
            return null;
        }
        return new StringBuilder(testString).reverse().toString();
    }
    
    /**
     * Convert test string to uppercase
     * @return uppercase string
     */
    public String toUpperCase() {
        if (testString == null) {
            return null;
        }
        return testString.toUpperCase();
    }
    
    /**
     * Convert test string to lowercase
     * @return lowercase string
     */
    public String toLowerCase() {
        if (testString == null) {
            return null;
        }
        return testString.toLowerCase();
    }
    
    /**
     * Clear the test string
     */
    public void clear() {
        this.testString = null;
    }
}
