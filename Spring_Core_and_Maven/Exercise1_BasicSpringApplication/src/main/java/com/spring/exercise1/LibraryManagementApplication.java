package com.spring.exercise1;

import com.spring.exercise1.model.Book;
import com.spring.exercise1.service.BookService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Exercise 1: Main Application Class
 * Demonstrates how to:
 * 1. Create an Application Context
 * 2. Load Spring configuration from XML
 * 3. Get beans from the Spring container
 * 4. Use the beans in the application
 */
public class LibraryManagementApplication {

  public static void main(String[] args) {
    System.out.println("========== Exercise 1: Configuring a Basic Spring Application ==========\n");

    // Step 1: Create Application Context from XML configuration
    System.out.println("Step 1: Initializing Spring Application Context...");
    ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
    System.out.println("Application Context initialized successfully!\n");

    // Step 2: Get the BookService bean from the Spring container
    System.out.println("Step 2: Getting BookService bean from Spring container...");
    BookService bookService = context.getBean("bookService", BookService.class);
    System.out.println("BookService bean obtained!\n");

    // Step 3: Use the service to perform operations
    System.out.println("Step 3: Performing operations using BookService...\n");

    // Display all books
    bookService.displayAllBooks();
    System.out.println();

    // Get a specific book
    Book book = bookService.getBookDetails(1);
    System.out.println("Retrieved book: " + book);
    System.out.println();

    // Create a new book
    Book newBook = new Book(4, "The Hobbit", "J.R.R. Tolkien", "978-0-547-92822-1");
    bookService.createBook(newBook);
    System.out.println();

    // Display all books again
    bookService.displayAllBooks();

    System.out.println("\n========== Exercise 1 Complete ==========");
  }
}
