package com.junit.exercises;

import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Mockito Exercise 5: Mocking and Stubbing with Multiple Returns
 * 
 * Scenario:
 * You need to test a service that depends on an external API with multiple
 * return values.
 * 
 * Key Concepts:
 * - thenReturn() with multiple values
 * - thenReturnFirst().thenReturn(): Different values for consecutive calls
 * - Stubbing the same method for different return values
 */
public class Mockito_Exercise5_MultipleReturns {

  /**
   * Test that a method returns different values on consecutive calls
   */
  @Test
  public void testMultipleReturnValues() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);

    // Stub the method to return different values on consecutive calls
    when(mockApi.getData())
        .thenReturn("First Call")
        .thenReturn("Second Call")
        .thenReturn("Third Call");

    DataProcessor processor = new DataProcessor(mockApi);

    // ACT
    String[] results = processor.processDataMultipleTimes();

    // ASSERT
    assertEquals("First Call", results[0]);
    assertEquals("Second Call", results[1]);
    assertEquals("Third Call", results[2]);
  }

  /**
   * Test with multiple return values and repeated returns
   */
  @Test
  public void testMultipleReturnsWithRepeat() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);

    // First two calls return "A", third call returns "B"
    when(mockApi.getData())
        .thenReturn("Data A")
        .thenReturn("Data A")
        .thenReturn("Data B");

    // ACT
    String first = mockApi.getData();
    String second = mockApi.getData();
    String third = mockApi.getData();

    // ASSERT
    assertEquals("Data A", first);
    assertEquals("Data A", second);
    assertEquals("Data B", third);
  }

  /**
   * Test with stubbing different methods for different return values
   */
  @Test
  public void testDifferentMethodsWithDifferentReturns() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);

    when(mockApi.getData())
        .thenReturn("Data 1")
        .thenReturn("Data 2");

    when(mockApi.getDataById(1))
        .thenReturn("User 1");

    when(mockApi.getDataById(2))
        .thenReturn("User 2");

    // ACT
    String data1 = mockApi.getData();
    String data2 = mockApi.getData();
    String user1 = mockApi.getDataById(1);
    String user2 = mockApi.getDataById(2);

    // ASSERT
    assertEquals("Data 1", data1);
    assertEquals("Data 2", data2);
    assertEquals("User 1", user1);
    assertEquals("User 2", user2);
  }

  /**
   * Test repeated return value for consecutive calls
   */
  @Test
  public void testRepeatedReturnValue() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);

    // Same return value for all calls
    when(mockApi.getData()).thenReturn("Constant Data");

    // ACT
    String first = mockApi.getData();
    String second = mockApi.getData();
    String third = mockApi.getData();

    // ASSERT
    assertEquals("Constant Data", first);
    assertEquals("Constant Data", second);
    assertEquals("Constant Data", third);
  }
}
