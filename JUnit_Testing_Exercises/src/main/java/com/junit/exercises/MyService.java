package com.junit.exercises;

/**
 * Mockito Exercise 1 & 2: MyService
 * 
 * A service that depends on an ExternalApi
 */
public class MyService {

  private ExternalApi externalApi;

  public MyService(ExternalApi externalApi) {
    this.externalApi = externalApi;
  }

  /**
   * Fetches data from the external API
   * 
   * @return the fetched data
   */
  public String fetchData() {
    return externalApi.getData();
  }

  /**
   * Fetches data by ID
   * 
   * @param id the ID to fetch
   * @return the data for the given ID
   */
  public String fetchDataById(int id) {
    return externalApi.getDataById(id);
  }
}
