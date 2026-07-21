package com.spring.exercise3;

import com.spring.exercise3.service.BookService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Exercise 3: Implementing Logging with Spring AOP
 * 
 * Demonstrates how to:
 * 1. Create an Aspect with @Aspect annotation
 * 2. Define different types of Advice (Before, After, Around, etc.)
 * 3. Enable AspectJ Support in XML configuration
 * 4. Use AOP to implement cross-cutting concerns like logging
 */
public class AOPLoggingDemo {

  public static void main(String[] args) throws Exception {
    System.out.println("\n========== Exercise 3: Spring AOP Logging ==========\n");

    // Load the Spring context with AOP enabled
    ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

    // Get the BookService bean
    BookService bookService = context.getBean("bookService", BookService.class);

    System.out.println("\n--- Calling BookService methods (AOP will log these) ---\n");

    // Call methods - AOP will intercept and log them
    try {
      String result1 = bookService.searchBook("Spring in Action");
      System.out.println("Result: " + result1);

      System.out.println();

      String result2 = bookService.addBook("Design Patterns", "Gang of Four");
      System.out.println("Result: " + result2);

      System.out.println();

      String result3 = bookService.deleteBook(1);
      System.out.println("Result: " + result3);

      System.out.println();

      bookService.quickOperation();
    } catch (InterruptedException e) {
      e.printStackTrace();
    }

    System.out.println("\n========== Exercise 3 Complete ==========\n");
  }
}
