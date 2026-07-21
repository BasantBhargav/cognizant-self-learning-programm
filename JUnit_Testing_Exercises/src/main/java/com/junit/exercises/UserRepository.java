package com.junit.exercises;

/**
 * Mockito Exercise 3: UserRepository
 * 
 * A repository for managing users
 */
public class UserRepository {

  private ExternalApi externalApi;

  public UserRepository(ExternalApi externalApi) {
    this.externalApi = externalApi;
  }

  /**
   * Saves a user
   * 
   * @param userId   the user ID
   * @param userName the user name
   */
  public void saveUser(int userId, String userName) {
    externalApi.updateData(userId, userName);
  }

  /**
   * Gets a user by ID
   * 
   * @param userId the user ID
   * @return the user data
   */
  public String getUserById(int userId) {
    return externalApi.getDataById(userId);
  }
}
