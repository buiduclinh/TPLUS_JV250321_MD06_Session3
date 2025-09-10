package org.example.ra.repo;

import org.example.ra.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {
    Page<Book> findAllByAuthorContainingIgnoreCase(String author, Pageable pageable);

    Page<Book> findAllBooksByTitleContainingIgnoreCase(String name, Pageable pageable);
}
