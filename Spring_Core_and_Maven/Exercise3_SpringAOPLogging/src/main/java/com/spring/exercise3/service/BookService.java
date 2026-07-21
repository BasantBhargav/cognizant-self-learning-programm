package com.spring.exercise3.service;

/**
 * BookService with methods to be monitored by AOP
 */
public class BookService {

  public String searchBook(String title) throws InterruptedException {
    System.out.println("[BookService] Searching for book: " + title);
    Thread.sleep(100); // Simulate database query
    return "Found: " + title;
  }

  public String addBook(String title, String author) throws InterruptedException {
    System.out.println("[BookService] Adding book: " + title);
    Thread.sleep(50); // Simulate database insert
    return "Book added: " + title + " by " + author;
  }

  public String deleteBook(int id) throws InterruptedException {
    System.out.println("[BookService] Deleting book with ID: " + id);
    Thread.sleep(75); // Simulate database delete
    return "Book with ID " + id + " deleted";
  }

  public void quickOperation() {
    System.out.println("[BookService] Performing quick operation");
  }
}
