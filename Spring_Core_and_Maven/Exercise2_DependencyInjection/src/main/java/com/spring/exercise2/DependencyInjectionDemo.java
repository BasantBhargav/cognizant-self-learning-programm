package com.spring.exercise2;

import com.spring.exercise2.model.Book;
import com.spring.exercise2.service.BookService;
import com.spring.exercise2.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Exercise 2: Implementing Dependency Injection
 * 
 * Demonstrates two types of dependency injection:
 * 1. Constructor Injection (BookService)
 * 2. Setter Injection (UserService)
 */
public class DependencyInjectionDemo {

  public static void main(String[] args) {
    System.out.println("\n========== Exercise 2: Implementing Dependency Injection ==========\n");

    // Load Spring context
    System.out.println("Loading Spring context from beans.xml...\n");
    ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

    // Demonstrate Constructor Injection
    System.out.println("\n--- Constructor Injection Demo ---");
    BookService bookService = context.getBean("bookService", BookService.class);
    System.out.println("BookService obtained from context");
    System.out.println("Total books: " + bookService.getTotalBooks());

    Book book = bookService.getBook(1);
    System.out.println("Retrieved book: " + book);

    // Demonstrate Setter Injection
    System.out.println("\n--- Setter Injection Demo ---");
    UserService userService = context.getBean("userService", UserService.class);
    System.out.println("UserService obtained from context");
    userService.displayUserInfo();

    // Add a new book
    System.out.println("\n--- Adding New Book ---");
    Book newBook = new Book(4, "Java Concurrency in Practice", "Brian Goetz");
    bookService.addBook(newBook);
    System.out.println("New total books: " + bookService.getTotalBooks());

    System.out.println("\n========== Exercise 2 Complete ==========\n");
  }
}
