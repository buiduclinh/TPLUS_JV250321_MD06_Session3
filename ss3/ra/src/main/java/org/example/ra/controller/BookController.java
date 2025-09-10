package org.example.ra.controller;

import org.example.ra.model.Book;
import org.example.ra.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping
    public ResponseEntity<Page<Book>> getAllBooks(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(bookService.getBooks(page,size));
    }

    @GetMapping("/searchByAuthor")
    public ResponseEntity<Page<Book>> getBooksByAuthor(@RequestParam String author,@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "10") int size, Sort sort) {
        return ResponseEntity.ok(bookService.getBooksByAuthor(author, page, size, Sort.by("author").ascending()));
    }

    @GetMapping("/searchByTitle")
    public ResponseEntity<Page<Book>> getBooksByTitle(@RequestParam String name, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size, Sort sort) {
        return ResponseEntity.ok(bookService.getBooksByTitle(name, page, size, Sort.by("title").ascending()));
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestParam Long authorId,@RequestBody Book book) {
        return ResponseEntity.ok(bookService.createBook(authorId,book));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id,@RequestParam Long authorId, @RequestBody Book book) {
        book.setId(id);
        return ResponseEntity.ok(bookService.updateBook(authorId,book));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Book> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok().build();
    }
}
