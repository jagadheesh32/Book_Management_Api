package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Book;
import com.example.demo.repository.Book_Repository;

@Service
public class Book_Service_Impl implements Book_Service {

    private final Book_Repository repo;

    public Book_Service_Impl(Book_Repository repo) {
        this.repo = repo;
    }

    @Override
    public Book saveBook(Book book) {
        return repo.save(book);
    }

    @Override
    public Book updateBook(Long id, Book book) {
        Book existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        existing.setBookname(book.getBookname());
        existing.setAuthor(book.getAuthor());

        return repo.save(existing);
    }

    @Override
    public Book getBookById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    @Override
    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    @Override
    public void deleteBookById(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Book not found with id: " + id);
        }
        repo.deleteById(id);
    }
}