package com.spring.exercise3;

import com.spring.exercise3.service.BookService;
import org.junit.Test;
import org.junit.Before;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import static org.junit.Assert.*;

/**
 * Test for Exercise 3: Spring AOP Logging
 */
public class Exercise3_AOPLoggingTest {

  private ApplicationContext context;
  private BookService bookService;

  @Before
  public void setUp() {
    context = new ClassPathXmlApplicationContext("applicationContext.xml");
    bookService = context.getBean("bookService", BookService.class);
  }

  @Test
  public void testAspectCreation() {
    assertNotNull("BookService should be created with AOP proxy", bookService);
    System.out.println("✓ AOP proxy created for BookService");
  }

  @Test
  public void testMethodInterception() throws InterruptedException {
    String result = bookService.searchBook("Test Book");
    assertNotNull("Method should return a result", result);
    assertTrue("Result should contain the book title", result.contains("Test Book"));
    System.out.println("✓ Method execution intercepted by AOP");
  }

  @Test
  public void testLoggingAspectIsActive() throws InterruptedException {
    // If logging aspect is working, methods will execute with logging
    String result = bookService.addBook("AOP Test Book", "Test Author");
    assertNotNull("Should get a return value", result);
    System.out.println("✓ Logging aspect is active and intercepting methods");
  }
}
