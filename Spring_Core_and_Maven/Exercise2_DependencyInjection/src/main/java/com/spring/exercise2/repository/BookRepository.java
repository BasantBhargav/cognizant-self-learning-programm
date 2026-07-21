package com.spring.exercise2.repository;

import com.spring.exercise2.model.Book;
import java.util.*;

/**
 * BookRepository - Data access layer
 * Demonstrates the repository pattern
 */
public class BookRepository {
  private List<Book> books = new ArrayList<>();

  public BookRepository() {
    System.out.println("[BookRepository] Constructor called - Repository initialized");
    initializeBooks();
  }

  private void initializeBooks() {
    books.add(new Book(1, "Effective Java", "Joshua Bloch"));
    books.add(new Book(2, "Clean Code", "Robert Martin"));
    books.add(new Book(3, "Design Patterns", "Gang of Four"));
  }

  public void addBook(Book book) {
    books.add(book);
  }

  public Book findById(int id) {
    return books.stream()
        .filter(b -> b.getId() == id)
        .findFirst()
        .orElse(null);
  }

  public List<Book> getAllBooks() {
    return new ArrayList<>(books);
  }

  public int getTotalBooks() {
    return books.size();
  }
}
