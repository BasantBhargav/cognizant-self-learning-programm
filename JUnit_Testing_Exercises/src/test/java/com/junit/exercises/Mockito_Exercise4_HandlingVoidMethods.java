package com.junit.exercises;

import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

/**
 * Mockito Exercise 4: Handling Void Methods
 * 
 * Scenario:
 * You need to test a void method that performs some action.
 * 
 * Key Concepts:
 * - doNothing(): Explicitly do nothing (default for void methods)
 * - doThrow(): Make a void method throw an exception
 * - doAnswer(): Provide custom behavior for a void method
 * - Verifying void method calls
 */
public class Mockito_Exercise4_HandlingVoidMethods {

  /**
   * Test that a void method is called
   */
  @Test
  public void testVoidMethodCalled() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    NotificationService service = new NotificationService(mockApi);

    // ACT
    service.sendNotification("Test Notification");

    // ASSERT - Verify that saveData was called with the specific argument
    verify(mockApi).saveData("Test Notification");
  }

  /**
   * Test doNothing() on void method
   */
  @Test
  public void testDoNothing() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);

    // Explicitly specify that the void method should do nothing
    doNothing().when(mockApi).saveData(anyString());

    NotificationService service = new NotificationService(mockApi);

    // ACT - This won't throw any exception
    service.sendNotification("Important Data");

    // ASSERT
    verify(mockApi).saveData("Important Data");
  }

  /**
   * Test that void method is called with any argument
   */
  @Test
  public void testVoidMethodWithAnyArgument() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    NotificationService service = new NotificationService(mockApi);

    // ACT
    service.deleteNotification(1);
    service.deleteNotification(2);
    service.deleteNotification(3);

    // ASSERT - Verify deleteData was called with any integer
    verify(mockApi, times(3)).deleteData(anyInt());
  }

  /**
   * Test void method called with specific arguments
   */
  @Test
  public void testVoidMethodWithSpecificArguments() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    NotificationService service = new NotificationService(mockApi);

    // ACT
    service.deleteNotification(5);

    // ASSERT
    verify(mockApi).deleteData(5);
  }

  /**
   * Test that void method is never called
   */
  @Test
  public void testVoidMethodNeverCalled() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    NotificationService service = new NotificationService(mockApi);

    // ACT - We don't call any method on the service

    // ASSERT - Verify that saveData was never called
    verify(mockApi, never()).saveData(anyString());
  }

  /**
   * Test multiple void method calls in sequence
   */
  @Test
  public void testMultipleVoidMethodCalls() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    NotificationService service = new NotificationService(mockApi);

    // ACT
    service.sendNotification("First");
    service.sendNotification("Second");
    service.deleteNotification(1);

    // ASSERT
    verify(mockApi, times(2)).saveData(anyString());
    verify(mockApi).deleteData(1);
  }
}
