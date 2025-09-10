package org.example.ra.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.example.ra.model.Author;
import org.example.ra.model.Book;
import org.example.ra.repo.AuthorRepository;
import org.example.ra.repo.BookRepository;
import org.example.ra.service.AuthorService;
import org.example.ra.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private AuthorService authorService;

    public Page<Book> getBooks(int page, int size) {
        return bookRepository.findAll(PageRequest.of(page, size));
    }

    public Page<Book> getBooksByAuthor(String author, int page, int size, Sort sort) {
        return bookRepository.findAllByAuthorContainingIgnoreCase(author, PageRequest.of(page, size, sort));
    }

    public Page<Book> getBooksByTitle(String name, int page, int size, Sort sort) {
        return bookRepository.findAllBooksByTitleContainingIgnoreCase(name, PageRequest.of(page, size,sort));
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Book with id " + id + " not found"));
    }

    public Book createBook(Long authorId, Book book) {
        Author author1 = authorService.getById(authorId);
        book.setAuthor(author1);
        return bookRepository.save(book);
    }

    public Book updateBook(Long authorId, Book book) {
        Book book1 = getBookById(book.getId());
        Author author1;
        try {
            if(authorId != null) {
                author1 = authorService.getById(authorId);
            }else {
                throw new EntityNotFoundException("Author with id " + authorId + " not found");
            }
        }catch (EntityNotFoundException e) {
            throw new EntityNotFoundException("Author with id " + authorId + " not found");
        }

        book1.setTitle(book.getTitle());
        book1.setAuthor(author1);
        book1.setQuantity(book.getQuantity());
        return bookRepository.save(book1);
    }

    public void deleteBook(Long id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
        }
    }
}
