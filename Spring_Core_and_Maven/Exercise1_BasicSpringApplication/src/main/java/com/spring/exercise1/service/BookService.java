package com.spring.exercise1.service;

import com.spring.exercise1.model.Book;
import com.spring.exercise1.repository.BookRepository;

/**
 * BookService - handles business logic
 * Responsibility: Manage book operations and business rules
 */
public class BookService {
  private BookRepository bookRepository;

  public BookService(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
    System.out.println("BookService created with BookRepository dependency");
  }

  public void createBook(Book book) {
    System.out.println("Creating book: " + book.getTitle());
    bookRepository.addBook(book);
  }

  public Book getBookDetails(int id) {
    System.out.println("Fetching book with id: " + id);
    return bookRepository.findById(id);
  }

  public void displayAllBooks() {
    System.out.println("========== All Books ==========");
    bookRepository.getAllBooks().forEach(book -> {
      System.out.println("- " + book.getTitle() + " by " + book.getAuthor());
    });
    System.out.println("==============================");
  }

  public void removeBook(int id) {
    System.out.println("Removing book with id: " + id);
    bookRepository.deleteBook(id);
  }
}
