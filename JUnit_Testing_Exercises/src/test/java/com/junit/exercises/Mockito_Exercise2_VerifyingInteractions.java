package com.junit.exercises;

import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

/**
 * Mockito Exercise 2: Verifying Interactions
 * 
 * Scenario:
 * You need to ensure that a method is called with specific arguments.
 * 
 * Key Concepts:
 * - verify(): Verifies that a method was called on the mock
 * - verify() with times(): Verify call count
 * - never(): Verify a method was never called
 * - atLeastOnce(), atLeast(), atMost()
 */
public class Mockito_Exercise2_VerifyingInteractions {

  /**
   * Test that a method is called on the mock
   */
  @Test
  public void testVerifyInteraction() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    when(mockApi.getData()).thenReturn("Test Data");

    MyService service = new MyService(mockApi);

    // ACT
    service.fetchData();

    // ASSERT - Verify that getData() was called at least once
    verify(mockApi).getData();
  }

  /**
   * Test that a specific method is called a specific number of times
   */
  @Test
  public void testVerifyCallCount() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    when(mockApi.getData()).thenReturn("Test Data");

    MyService service = new MyService(mockApi);

    // ACT
    service.fetchData();
    service.fetchData();

    // ASSERT - Verify that getData() was called exactly 2 times
    verify(mockApi, times(2)).getData();
  }

  /**
   * Test that a method was never called
   */
  @Test
  public void testVerifyNeverCalled() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    when(mockApi.getData()).thenReturn("Test Data");

    MyService service = new MyService(mockApi);

    // ACT
    // We don't call any method

    // ASSERT - Verify that getDataById was never called
    verify(mockApi, never()).getDataById(1);
  }

  /**
   * Test that a method was called at least once
   */
  @Test
  public void testVerifyAtLeastOnce() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    when(mockApi.getData()).thenReturn("Test Data");

    MyService service = new MyService(mockApi);

    // ACT
    service.fetchData();
    service.fetchData();
    service.fetchData();

    // ASSERT - Verify that getData() was called at least once
    verify(mockApi, atLeastOnce()).getData();
  }

  /**
   * Test that a method was called at least n times
   */
  @Test
  public void testVerifyAtLeast() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    when(mockApi.getData()).thenReturn("Test Data");

    MyService service = new MyService(mockApi);

    // ACT
    service.fetchData();
    service.fetchData();

    // ASSERT - Verify that getData() was called at least 2 times
    verify(mockApi, atLeast(2)).getData();
  }

  /**
   * Test that a method was called at most n times
   */
  @Test
  public void testVerifyAtMost() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    when(mockApi.getData()).thenReturn("Test Data");

    MyService service = new MyService(mockApi);

    // ACT
    service.fetchData();

    // ASSERT - Verify that getData() was called at most 2 times
    verify(mockApi, atMost(2)).getData();
  }
}
