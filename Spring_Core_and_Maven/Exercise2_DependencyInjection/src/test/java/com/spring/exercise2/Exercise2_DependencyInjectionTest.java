package com.spring.exercise2;

import com.spring.exercise2.model.Book;
import com.spring.exercise2.service.BookService;
import com.spring.exercise2.service.UserService;
import org.junit.Test;
import org.junit.Before;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import static org.junit.Assert.*;

/**
 * Test for Exercise 2: Dependency Injection
 * Tests constructor and setter injection
 */
public class Exercise2_DependencyInjectionTest {

  private ApplicationContext context;

  @Before
  public void setUp() {
    context = new ClassPathXmlApplicationContext("beans.xml");
  }

  @Test
  public void testConstructorInjection() {
    BookService bookService = context.getBean("bookService", BookService.class);
    assertNotNull("BookService should be created with constructor injection", bookService);
    assertEquals("Should have 3 initial books", 3, bookService.getTotalBooks());
    System.out.println("✓ Constructor Injection Test Passed");
  }

  @Test
  public void testSetterInjection() {
    UserService userService = context.getBean("userService", UserService.class);
    assertNotNull("UserService should be created with setter injection", userService);
    assertNotNull("BookRepository should be injected", userService.getBookRepository());
    assertEquals("User name should be injected", "John Doe", userService.getUserName());
    System.out.println("✓ Setter Injection Test Passed");
  }

  @Test
  public void testDependencyResolution() {
    BookService bookService = context.getBean("bookService", BookService.class);
    Book book = bookService.getBook(1);
    assertNotNull("Should find book with ID 1", book);
    assertEquals("Book title should match", "Effective Java", book.getTitle());
    System.out.println("✓ Dependency Resolution Test Passed");
  }

  @Test
  public void testAddBook() {
    BookService bookService = context.getBean("bookService", BookService.class);
    int initialCount = bookService.getTotalBooks();

    Book newBook = new Book(4, "Spring in Action", "Craig Walls");
    bookService.addBook(newBook);

    assertEquals("Should have one more book", initialCount + 1, bookService.getTotalBooks());
    System.out.println("✓ Add Book Test Passed");
  }

  @Test
  public void testUserServiceDependencies() {
    UserService userService = context.getBean("userService", UserService.class);
    int totalBooks = userService.getBookRepository().getTotalBooks();
    assertEquals("UserService should access BookRepository via setter injection", 3, totalBooks);
    System.out.println("✓ UserService Dependencies Test Passed");
  }
}
