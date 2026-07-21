package com.junit.exercises;

import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Mockito Exercise 1: Mocking and Stubbing
 * 
 * Scenario:
 * You need to test a service that depends on an external API. Use Mockito to
 * mock the
 * external API and stub its methods.
 * 
 * Key Concepts:
 * - Mockito.mock(): Creates a mock object
 * - when().thenReturn(): Stubs a method to return a predefined value
 * - Mock vs Real Objects
 * - Stubbing methods
 */
public class Mockito_Exercise1_MockingAndStubbing {

  /**
   * Test that a service can fetch data using a mocked API
   */
  @Test
  public void testExternalApiMocking() {
    // ARRANGE - Create a mock object
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);

    // ARRANGE - Stub the method to return a predefined value
    when(mockApi.getData()).thenReturn("Mock Data");

    // ARRANGE - Create a service with the mock
    MyService service = new MyService(mockApi);

    // ACT - Call the method
    String result = service.fetchData();

    // ASSERT - Verify the result
    assertEquals("Mock Data", result);
  }

  /**
   * Test stubbing multiple methods
   */
  @Test
  public void testStubbingMultipleMethods() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);

    // Stub multiple methods
    when(mockApi.getData()).thenReturn("First Call Data");
    when(mockApi.getDataById(1)).thenReturn("User 1 Data");
    when(mockApi.getDataById(2)).thenReturn("User 2 Data");

    MyService service = new MyService(mockApi);

    // ACT & ASSERT
    assertEquals("First Call Data", service.fetchData());
    assertEquals("User 1 Data", service.fetchDataById(1));
    assertEquals("User 2 Data", service.fetchDataById(2));
  }

  /**
   * Test that the mock is isolated from the real API
   */
  @Test
  public void testMockIsolation() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    when(mockApi.getData()).thenReturn("Mocked Response");

    // If we didn't stub a method, it returns null (or default value)
    when(mockApi.getDataById(99)).thenReturn(null);

    MyService service = new MyService(mockApi);

    // ACT & ASSERT
    assertNotNull(service.fetchData());
    assertNull(service.fetchDataById(99));
  }
}
