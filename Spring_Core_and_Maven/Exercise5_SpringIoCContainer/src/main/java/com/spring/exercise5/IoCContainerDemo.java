package com.spring.exercise5;

import com.spring.exercise5.repository.AccountRepository;
import com.spring.exercise5.service.PaymentService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Exercise 5: Spring IoC Container Configuration
 * 
 * Demonstrates:
 * 1. Bean scopes (Singleton vs Prototype)
 * 2. Bean lifecycle (init and destroy methods)
 * 3. Getting beans from the container
 * 4. Container lifecycle
 */
public class IoCContainerDemo {

  public static void main(String[] args) {
    System.out.println("\n========== Exercise 5: Spring IoC Container Configuration ==========\n");

    System.out.println("Step 1: Loading Spring Container from XML configuration\n");
    ApplicationContext context = new ClassPathXmlApplicationContext("container-config.xml");

    System.out.println("\nStep 2: Demonstrating Singleton Scope\n");
    System.out.println("Getting AccountRepository twice (should be same instance):");

    AccountRepository repo1 = context.getBean("accountRepository", AccountRepository.class);
    System.out.println("repo1 instance ID: " + repo1.getInstanceId());

    AccountRepository repo2 = context.getBean("accountRepository", AccountRepository.class);
    System.out.println("repo2 instance ID: " + repo2.getInstanceId());

    System.out.println("Are they the same instance? " + (repo1 == repo2));

    System.out.println("\nStep 3: Demonstrating Prototype Scope\n");
    System.out.println("Getting PaymentService twice (should be different instances):");

    PaymentService service1 = context.getBean("paymentService", PaymentService.class);
    System.out.println("service1 created");

    PaymentService service2 = context.getBean("paymentService", PaymentService.class);
    System.out.println("service2 created");

    System.out.println("Are they the same instance? " + (service1 == service2));

    System.out.println("\nStep 4: Using beans from the container\n");
    repo1.findAccount(123);
    service1.processPayment(99.99);

    System.out.println("\nStep 5: Container Lifecycle\n");
    System.out.println("Closing container...");
    ((ClassPathXmlApplicationContext) context).close();
    System.out.println("Container closed - destroy-method called for singleton beans");

    System.out.println("\n========== Exercise 5 Complete ==========\n");
  }
}
