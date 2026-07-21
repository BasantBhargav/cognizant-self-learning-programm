package com.junit.exercises;

/**
 * Mockito Exercise 4: NotificationService
 * 
 * A service that sends notifications
 */
public class NotificationService {

  private ExternalApi externalApi;

  public NotificationService(ExternalApi externalApi) {
    this.externalApi = externalApi;
  }

  /**
   * Sends a notification
   * 
   * @param message the message to send
   */
  public void sendNotification(String message) {
    externalApi.saveData(message);
  }

  /**
   * Deletes a notification
   * 
   * @param notificationId the notification ID
   */
  public void deleteNotification(int notificationId) {
    externalApi.deleteData(notificationId);
  }
}
