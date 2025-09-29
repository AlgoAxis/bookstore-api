package com.example.bookstore.BookstoreApplication.repository;


import com.example.bookstore.BookstoreApplication.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AuthorRepository extends JpaRepository<Author, Long> {}