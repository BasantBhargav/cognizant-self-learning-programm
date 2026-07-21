package com.spring.exercise1;

import com.spring.exercise1.model.Book;
import com.spring.exercise1.service.BookService;
import org.junit.Test;
import org.junit.Before;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import static org.junit.Assert.*;

/**
 * Test for Exercise 1: Basic Spring Application Configuration
 * Tests that the Spring context is properly configured and beans are correctly
 * wired
 */
public class Exercise1_BasicSpringApplicationTest {

  private ApplicationContext context;
  private BookService bookService;

  @Before
  public void setUp() {
    // Load the Spring context from XML configuration
    context = new ClassPathXmlApplicationContext("applicationContext.xml");
    bookService = context.getBean("bookService", BookService.class);
  }

  /**
   * Test 1: Verify that Spring context loads successfully
   */
  @Test
  public void testApplicationContextLoads() {
    assertNotNull("Application context should be loaded", context);
    System.out.println("✓ Test 1 Passed: Application context loaded successfully");
  }

  /**
   * Test 2: Verify that BookService bean is created
   */
  @Test
  public void testBookServiceBeanCreation() {
    BookService service = context.getBean("bookService", BookService.class);
    assertNotNull("BookService bean should be created", service);
    System.out.println("✓ Test 2 Passed: BookService bean created successfully");
  }

  /**
   * Test 3: Verify dependency injection
   */
  @Test
  public void testDependencyInjection() {
    assertNotNull("BookService should have BookRepository injected", bookService);

    // Try to use the service (which internally uses BookRepository)
    Book book = bookService.getBookDetails(1);
    assertNotNull("BookRepository should be injected and working", book);
    System.out.println("✓ Test 3 Passed: Dependency injection working correctly");
  }

  /**
   * Test 4: Verify BookService functionality
   */
  @Test
  public void testBookServiceFunctionality() {
    // Test getting a book
    Book book = bookService.getBookDetails(1);
    assertNotNull("Should find book with id 1", book);
    assertEquals("Book title should match", "The Great Gatsby", book.getTitle());
    System.out.println("✓ Test 4 Passed: BookService functionality works correctly");
  }

  /**
   * Test 5: Verify that repositories exist in the application context
   */
  @Test
  public void testBeansInApplicationContext() {
    assertTrue("bookRepository bean should exist", context.containsBean("bookRepository"));
    assertTrue("bookService bean should exist", context.containsBean("bookService"));
    System.out.println("✓ Test 5 Passed: All required beans exist in Spring context");
  }
}
