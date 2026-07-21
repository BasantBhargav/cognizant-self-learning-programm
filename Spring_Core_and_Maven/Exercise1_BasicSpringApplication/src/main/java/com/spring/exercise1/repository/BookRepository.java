package com.spring.exercise1.repository;

import com.spring.exercise1.model.Book;
import java.util.*;

/**
 * BookRepository - handles book data access
 * Responsibility: Store and retrieve book information
 */
public class BookRepository {
  private List<Book> books = new ArrayList<>();

  public BookRepository() {
    System.out.println("BookRepository created");
    // Initialize with sample data
    books.add(new Book(1, "The Great Gatsby", "F. Scott Fitzgerald", "978-0-7432-7356-5"));
    books.add(new Book(2, "To Kill a Mockingbird", "Harper Lee", "978-0-06-112008-4"));
    books.add(new Book(3, "1984", "George Orwell", "978-0-451-52494-2"));
  }

  public void addBook(Book book) {
    books.add(book);
    System.out.println("Book added: " + book.getTitle());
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

  public void deleteBook(int id) {
    books.removeIf(b -> b.getId() == id);
    System.out.println("Book deleted with id: " + id);
  }
}
