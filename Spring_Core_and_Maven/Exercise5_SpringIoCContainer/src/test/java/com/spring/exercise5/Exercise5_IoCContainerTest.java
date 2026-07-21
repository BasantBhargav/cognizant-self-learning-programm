package com.spring.exercise5;

import com.spring.exercise5.repository.AccountRepository;
import com.spring.exercise5.service.PaymentService;
import org.junit.Test;
import org.junit.Before;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import static org.junit.Assert.*;

/**
 * Test for Exercise 5: Spring IoC Container
 */
public class Exercise5_IoCContainerTest {

  private ApplicationContext context;

  @Before
  public void setUp() {
    context = new ClassPathXmlApplicationContext("container-config.xml");
  }

  @Test
  public void testSingletonBeanScope() {
    AccountRepository repo1 = context.getBean("accountRepository", AccountRepository.class);
    AccountRepository repo2 = context.getBean("accountRepository", AccountRepository.class);

    assertSame("Singleton beans should be the same instance", repo1, repo2);
    System.out.println("✓ Singleton scope works correctly");
  }

  @Test
  public void testPrototypeBeanScope() {
    PaymentService service1 = context.getBean("paymentService", PaymentService.class);
    PaymentService service2 = context.getBean("paymentService", PaymentService.class);

    assertNotSame("Prototype beans should be different instances", service1, service2);
    System.out.println("✓ Prototype scope works correctly");
  }

  @Test
  public void testBeanInitialization() {
    PaymentService service = context.getBean("paymentService", PaymentService.class);

    assertTrue("Bean should be initialized after creation", service.isInitialized());
    System.out.println("✓ Bean initialization works correctly");
  }

  @Test
  public void testPropertyInjection() {
    PaymentService service = context.getBean("paymentService", PaymentService.class);

    assertNotNull("Property should be injected", service.getServiceId());
    assertEquals("Service ID should be set correctly", "PAY-SERVICE-001", service.getServiceId());
    System.out.println("✓ Property injection works correctly");
  }
}
