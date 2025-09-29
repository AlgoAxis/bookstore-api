package com.example.bookstore.BookstoreApplication.repository;


import com.example.bookstore.BookstoreApplication.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BookRepository extends JpaRepository<Book, Long> {}