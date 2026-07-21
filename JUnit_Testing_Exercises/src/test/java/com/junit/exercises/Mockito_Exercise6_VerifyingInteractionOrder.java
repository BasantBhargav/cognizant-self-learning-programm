package com.junit.exercises;

import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.mockito.InOrder;

/**
 * Mockito Exercise 6: Verifying Interaction Order
 * 
 * Scenario:
 * You need to ensure that methods are called in a specific order.
 * 
 * Key Concepts:
 * - InOrder: Verify the order of interactions
 * - Mockito.inOrder(): Create an InOrder verifier
 * - verify() with InOrder
 * - Verifying call sequence
 */
public class Mockito_Exercise6_VerifyingInteractionOrder {

  /**
   * Test that methods are called in a specific order
   */
  @Test
  public void testInteractionOrder() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    when(mockApi.getData()).thenReturn("Data");

    WorkflowService service = new WorkflowService(mockApi);

    // ACT
    service.executeWorkflow();

    // ASSERT - Verify the order of method calls
    InOrder inOrder = Mockito.inOrder(mockApi);
    inOrder.verify(mockApi).getData();
    inOrder.verify(mockApi).saveData("workflow_data");
    inOrder.verify(mockApi).updateData(1, "updated_data");
  }

  /**
   * Test that specific calls happen in order
   */
  @Test
  public void testOrderedCallsWithMultipleMocks() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    when(mockApi.getData()).thenReturn("Data");

    WorkflowService service = new WorkflowService(mockApi);

    // ACT
    service.executeWorkflow();

    // ASSERT - All these calls happened in order
    InOrder inOrder = Mockito.inOrder(mockApi);
    inOrder.verify(mockApi).getData();
    inOrder.verify(mockApi).saveData("workflow_data");
    inOrder.verify(mockApi).updateData(1, "updated_data");
  }

  /**
   * Test that order verification catches incorrect order
   */
  @Test
  public void testOrderVerificationDetectsWrongOrder() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    when(mockApi.getData()).thenReturn("Data");

    // Manually make calls in a specific order
    mockApi.getData();
    mockApi.saveData("data1");
    mockApi.updateData(1, "updated");

    // ASSERT - Verify the correct order
    InOrder inOrder = Mockito.inOrder(mockApi);
    inOrder.verify(mockApi).getData();
    inOrder.verify(mockApi).saveData("data1");
    inOrder.verify(mockApi).updateData(1, "updated");
  }

  /**
   * Test interaction order with different methods
   */
  @Test
  public void testComplexInteractionOrder() {
    // ARRANGE
    ExternalApi mockApi = Mockito.mock(ExternalApi.class);
    when(mockApi.getData()).thenReturn("Data");
    when(mockApi.getDataById(1)).thenReturn("User 1");

    // ACT
    mockApi.getData();
    mockApi.getDataById(1);
    mockApi.saveData("New Data");
    mockApi.deleteData(1);

    // ASSERT - Verify all calls in order
    InOrder inOrder = Mockito.inOrder(mockApi);
    inOrder.verify(mockApi).getData();
    inOrder.verify(mockApi).getDataById(1);
    inOrder.verify(mockApi).saveData("New Data");
    inOrder.verify(mockApi).deleteData(1);
  }
}
