package com.junit.exercises;

import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Mockito Exercise 7: Handling Void Methods with Exceptions
 * 
 * Scenario:
 * You need to test a void method that throws an exception.
 * 
 * Key Concepts:
 * - doThrow(): Make a void method throw an exception
 * - assertThrows(): Verify that an exception is thrown
 * - Testing exception handling in services
 * - doCallRealMethod() vs doThrow()
 */
public class Mockito_Exercise7_VoidMethodsWithExceptions {

  /**
   * Test that a void method throws an exception
   */
  @Test
  public void testVoidMethodThrowsException() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);

    // Configure the mock to throw an exception when saveData is called
    doThrow(new RuntimeException("Connection Error"))
        .when(mockApi)
        .saveData(anyString());

    ExceptionService service = new ExceptionService(mockApi);

    // ACT & ASSERT
    String result = service.processDataWithException();

    // Verify the exception was handled
    assertTrue(result.contains("Error"));
  }

  /**
   * Test that deleteData throws an exception
   */
  @Test
  public void testVoidMethodThrowsExceptionForDelete() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);

    // Configure deleteData to throw an exception
    doThrow(new IllegalArgumentException("Invalid ID"))
        .when(mockApi)
        .deleteData(anyInt());

    // ACT & ASSERT
    assertThrows(IllegalArgumentException.class, () -> {
      mockApi.deleteData(1);
    });
  }

  /**
   * Test exception throwing with specific argument
   */
  @Test
  public void testVoidMethodThrowsExceptionWithSpecificArgument() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);

    // Only throw exception for specific argument
    doThrow(new RuntimeException("Failed"))
        .when(mockApi)
        .saveData("critical_data");

    // This should not throw for other arguments
    doNothing().when(mockApi).saveData("safe_data");

    ExceptionService service = new ExceptionService(mockApi);

    // ACT
    String result = service.processDataWithException();

    // ASSERT
    assertTrue(result.contains("Error"));
  }

  /**
   * Test multiple exceptions for different calls
   */
  @Test
  public void testMultipleExceptionsForDifferentCalls() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);

    // Different exceptions for different methods
    doThrow(new RuntimeException("Save failed"))
        .when(mockApi)
        .saveData(anyString());

    doThrow(new IllegalArgumentException("Delete failed"))
        .when(mockApi)
        .deleteData(anyInt());

    // ACT & ASSERT
    assertThrows(RuntimeException.class, () -> mockApi.saveData("test"));
    assertThrows(IllegalArgumentException.class, () -> mockApi.deleteData(1));
  }

  /**
   * Test exception handling with different exception types
   */
  @Test
  public void testDifferentExceptionTypes() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);

    // Set up different exception types
    doThrow(new IllegalStateException("Invalid state"))
        .when(mockApi)
        .getData();

    doThrow(new IllegalArgumentException("Invalid argument"))
        .when(mockApi)
        .getDataById(anyInt());

    // ACT & ASSERT
    assertThrows(IllegalStateException.class, () -> mockApi.getData());
    assertThrows(IllegalArgumentException.class, () -> mockApi.getDataById(1));
  }

  /**
   * Test exception thrown with verification
   */
  @Test
  public void testExceptionWithVerification() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);

    doThrow(new RuntimeException("API Error"))
        .when(mockApi)
        .updateData(anyInt(), anyString());

    // ACT & ASSERT
    assertThrows(RuntimeException.class, () -> {
      mockApi.updateData(1, "new data");
    });

    // Verify that updateData was called even though it threw an exception
    verify(mockApi).updateData(1, "new data");
  }
}
