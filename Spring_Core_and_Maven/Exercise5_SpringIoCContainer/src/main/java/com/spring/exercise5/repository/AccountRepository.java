package com.spring.exercise5.repository;

/**
 * AccountRepository - demonstrates singleton scope
 */
public class AccountRepository {
  private static int instanceCount = 0;
  private int instanceId;

  public AccountRepository() {
    instanceCount++;
    instanceId = instanceCount;
    System.out.println("[AccountRepository] Instance #" + instanceId + " created");
  }

  public int getInstanceId() {
    return instanceId;
  }

  public int getInstanceCount() {
    return instanceCount;
  }

  public void findAccount(int accountId) {
    System.out.println("[AccountRepository] Finding account #" + accountId);
  }
}
