package com.spring.exercise2.service;

import com.spring.exercise2.repository.BookRepository;

/**
 * UserService - Another service that uses BookRepository
 * Demonstrates setter injection
 */
public class UserService {
  private BookRepository bookRepository;
  private String userName;

  public UserService() {
    System.out.println("[UserService] Constructor called (no-arg constructor)");
  }

  /**
   * Setter Injection
   * The dependency is injected through a setter method
   */
  public void setBookRepository(BookRepository bookRepository) {
    System.out.println("[UserService] setBookRepository called - Repository injected via setter");
    this.bookRepository = bookRepository;
  }

  public void setUserName(String userName) {
    System.out.println("[UserService] setUserName called - UserName set to: " + userName);
    this.userName = userName;
  }

  public void displayUserInfo() {
    System.out.println("[UserService] User: " + userName);
    System.out.println("[UserService] Total books available: " + bookRepository.getTotalBooks());
  }

  public BookRepository getBookRepository() {
    return bookRepository;
  }

  public String getUserName() {
    return userName;
  }
}
