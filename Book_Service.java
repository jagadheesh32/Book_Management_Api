package com.example.demo.service;

import java.util.List;
import com.example.demo.model.Book;

public interface Book_Service {

    Book saveBook(Book book);

    Book updateBook(Long id, Book book);

    Book getBookById(Long id);

    List<Book> getAllBooks();

    void deleteBookById(Long id);
}