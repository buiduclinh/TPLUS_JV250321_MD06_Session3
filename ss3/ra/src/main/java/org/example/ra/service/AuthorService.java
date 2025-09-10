package org.example.ra.service;

import org.example.ra.model.Author;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

public interface AuthorService {
    Page<Author> getAll (int page, int size);
    Page<Author> getAuthorByLastName(String name, int page, int size, Sort sort);
    Author getById(Long id);
    Author create(Author author);
    Author update(Author author);
    void delete(Long id);
}
