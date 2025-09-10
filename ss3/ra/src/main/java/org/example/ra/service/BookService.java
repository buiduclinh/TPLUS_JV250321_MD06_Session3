package org.example.ra.service;

import org.example.ra.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

public interface BookService {
    Page<Book> getBooks(int page, int size);
    Page<Book> getBooksByAuthor(String author, int page, int size, Sort sort);
    Page<Book> getBooksByTitle(String title, int page, int size, Sort sort);
    Book createBook(Long authorId, Book book);
    Book updateBook(Long authorId, Book book);
    void deleteBook(Long id);
    Book getBookById(Long id);
}
