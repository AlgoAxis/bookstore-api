package com.example.bookstore.BookstoreApplication.service;


import com.example.bookstore.BookstoreApplication.model.Author;
import com.example.bookstore.BookstoreApplication.repository.AuthorRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;


@Service
public class AuthorService {


    private final AuthorRepository authorRepository;


    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }


    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }


    public Optional<Author> getAuthorById(Long id) {
        return authorRepository.findById(id);
    }


    public Author saveAuthor(Author author) {
        return authorRepository.save(author);
    }


    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }
}