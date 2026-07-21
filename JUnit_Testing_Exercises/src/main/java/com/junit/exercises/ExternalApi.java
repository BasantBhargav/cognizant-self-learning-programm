package com.junit.exercises;

/**
 * Exercise 1, 2, 3, 4, 5, 6: External API Interface
 * 
 * This interface represents an external API that will be mocked.
 */
public interface ExternalApi {

  /**
   * Retrieves data from the external API
   * 
   * @return data as String
   */
  String getData();

  /**
   * Retrieves data by ID
   * 
   * @param id the ID to fetch data for
   * @return data for the given ID
   */
  String getDataById(int id);

  /**
   * Saves data to the external API
   * 
   * @param data the data to save
   */
  void saveData(String data);

  /**
   * Deletes data by ID
   * 
   * @param id the ID to delete
   */
  void deleteData(int id);

  /**
   * Updates data
   * 
   * @param id   the ID to update
   * @param data the new data
   */
  void updateData(int id, String data);
}
