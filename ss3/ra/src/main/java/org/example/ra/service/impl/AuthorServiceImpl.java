package org.example.ra.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.example.ra.model.Author;
import org.example.ra.repo.AuthorRepository;
import org.example.ra.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class AuthorServiceImpl implements AuthorService {
    @Autowired
    private AuthorRepository authorRepository;

    public Page<Author> getAll(int page, int size) {
        return authorRepository.findAll(PageRequest.of(page, size));
    }

    public Page<Author> getAuthorByLastName(String name, int page, int size, Sort sort) {
        return authorRepository.findByLastNameContainingIgnoreCase(name, PageRequest.of(page, size, sort));
    }

    public Author getById(Long id) {
        return authorRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Author not found"));
    }

    public Author create(Author author) {
        return authorRepository.save(author);
    }

    public Author update(Author author) {
        Author author1 = getById(author.getId());
        author1.setFirstName(author.getFirstName());
        author1.setLastName(author.getLastName());
        author1.setCountry(author.getCountry());
        return authorRepository.save(author1);
    }

    public void delete(Long id) {
        if (authorRepository.existsById(id)) {
            authorRepository.deleteById(id);
        }
    }
}
