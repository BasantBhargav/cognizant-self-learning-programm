package com.spring.exercise5.service;

/**
 * PaymentService - demonstrates bean lifecycle
 */
public class PaymentService {
  private String serviceId;
  private boolean initialized;

  public PaymentService() {
    System.out.println("[PaymentService] Constructor called");
  }

  public void setServiceId(String serviceId) {
    System.out.println("[PaymentService] Setter: serviceId = " + serviceId);
    this.serviceId = serviceId;
  }

  public void init() {
    System.out.println("[PaymentService] init-method called - initialization logic");
    this.initialized = true;
  }

  public void destroy() {
    System.out.println("[PaymentService] destroy-method called - cleanup logic");
    this.initialized = false;
  }

  public void processPayment(double amount) {
    System.out.println("[PaymentService] Processing payment of $" + amount);
  }

  public boolean isInitialized() {
    return initialized;
  }

  public String getServiceId() {
    return serviceId;
  }
}
