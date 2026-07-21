package com.junit.exercises;

/**
 * Mockito Exercise 6: WorkflowService
 * 
 * A service that performs multiple operations in a specific order
 */
public class WorkflowService {

  private ExternalApi externalApi;

  public WorkflowService(ExternalApi externalApi) {
    this.externalApi = externalApi;
  }

  /**
   * Executes a workflow with multiple operations
   */
  public void executeWorkflow() {
    externalApi.getData();
    externalApi.saveData("workflow_data");
    externalApi.updateData(1, "updated_data");
  }
}
