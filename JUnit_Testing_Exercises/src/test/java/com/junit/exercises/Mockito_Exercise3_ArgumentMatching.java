package com.junit.exercises;

import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

/**
 * Mockito Exercise 3: Argument Matching
 * 
 * Scenario:
 * You need to verify that a method is called with specific arguments.
 * 
 * Key Concepts:
 * - ArgumentMatchers: eq(), anyInt(), anyString(), any()
 * - verify() with ArgumentMatchers
 * - Flexible argument matching
 */
public class Mockito_Exercise3_ArgumentMatching {

  /**
   * Test that a method is called with a specific argument using eq()
   */
  @Test
  public void testArgumentMatchingWithEq() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    when(mockApi.getDataById(1)).thenReturn("User 1");

    UserRepository repository = new UserRepository(mockApi);

    // ACT
    repository.getUserById(1);

    // ASSERT - Verify that getDataById was called with argument 1
    verify(mockApi).getDataById(eq(1));
  }

  /**
   * Test that a method is called with any integer argument
   */
  @Test
  public void testArgumentMatchingWithAnyInt() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    when(mockApi.getDataById(anyInt())).thenReturn("Some User Data");

    UserRepository repository = new UserRepository(mockApi);

    // ACT
    repository.getUserById(5);

    // ASSERT - Verify that getDataById was called with any integer
    verify(mockApi).getDataById(anyInt());
  }

  /**
   * Test that a void method is called with specific string argument
   */
  @Test
  public void testVoidMethodWithArgumentMatching() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    UserRepository repository = new UserRepository(mockApi);

    // ACT
    repository.saveUser(1, "John Doe");

    // ASSERT - Verify that updateData was called with arguments 1 and "John Doe"
    verify(mockApi).updateData(eq(1), eq("John Doe"));
  }

  /**
   * Test with argument matcher for any string
   */
  @Test
  public void testArgumentMatchingWithAnyString() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    UserRepository repository = new UserRepository(mockApi);

    // ACT
    repository.saveUser(2, "Jane Smith");

    // ASSERT - Verify that updateData was called with id 2 and any string
    verify(mockApi).updateData(eq(2), anyString());
  }

  /**
   * Test with generic any() matcher
   */
  @Test
  public void testArgumentMatchingWithAny() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    UserRepository repository = new UserRepository(mockApi);

    // ACT
    repository.saveUser(3, "Test User");

    // ASSERT - Verify that updateData was called with any arguments
    verify(mockApi).updateData(anyInt(), anyString());
  }

  /**
   * Test verifying argument values for multiple calls
   */
  @Test
  public void testMultipleArgumentsMatching() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    when(mockApi.getDataById(1)).thenReturn("User 1");
    when(mockApi.getDataById(2)).thenReturn("User 2");

    UserRepository repository = new UserRepository(mockApi);

    // ACT
    repository.getUserById(1);
    repository.getUserById(2);

    // ASSERT - Verify both calls
    verify(mockApi).getDataById(1);
    verify(mockApi).getDataById(2);
  }
}
