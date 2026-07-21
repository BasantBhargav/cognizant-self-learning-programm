package com.junit.exercises;

/**
 * Mockito Exercise 7: ExceptionService
 * 
 * A service that handles exceptions
 */
public class ExceptionService {

  private ExternalApi externalApi;

  public ExceptionService(ExternalApi externalApi) {
    this.externalApi = externalApi;
  }

  /**
   * Processes data, which may throw exceptions
   * 
   * @return the processed data or error message
   */
  public String processDataWithException() {
    try {
      externalApi.saveData("critical_data");
      return "Data processed successfully";
    } catch (RuntimeException e) {
      return "Error: " + e.getMessage();
    }
  }
}
