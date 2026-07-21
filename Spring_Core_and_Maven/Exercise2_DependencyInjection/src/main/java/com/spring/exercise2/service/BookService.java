package com.spring.exercise2.service;

import com.spring.exercise2.model.Book;
import com.spring.exercise2.repository.BookRepository;

/**
 * BookService - Business logic layer
 * Demonstrates constructor injection
 */
public class BookService {
  private BookRepository bookRepository;

  /**
   * Constructor Injection
   * The dependency is injected through the constructor
   */
  public BookService(BookRepository bookRepository) {
    System.out.println("[BookService] Constructor called - Repository injected via constructor");
    this.bookRepository = bookRepository;
  }

  public Book getBook(int id) {
    System.out.println("[BookService] Fetching book with ID: " + id);
    return bookRepository.findById(id);
  }

  public List<Book> getAllBooks() {
    System.out.println("[BookService] Fetching all books");
    return bookRepository.getAllBooks();
  }

  public int getTotalBooks() {
    System.out.println("[BookService] Getting total book count");
    return bookRepository.getTotalBooks();
  }

  public void addBook(Book book) {
    System.out.println("[BookService] Adding book: " + book.getTitle());
    bookRepository.addBook(book);
  }
}
