package com.junit.exercises;

/**
 * Mockito Exercise 5: DataProcessor
 * 
 * A service that processes data from an external API
 */
public class DataProcessor {

  private ExternalApi externalApi;

  public DataProcessor(ExternalApi externalApi) {
    this.externalApi = externalApi;
  }

  /**
   * Processes data multiple times
   * 
   * @return an array of data from multiple API calls
   */
  public String[] processDataMultipleTimes() {
    String[] results = new String[3];
    results[0] = externalApi.getData();
    results[1] = externalApi.getData();
    results[2] = externalApi.getData();
    return results;
  }
}
