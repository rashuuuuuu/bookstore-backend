package com.bookstore.bookstore.repository;

import com.bookstore.bookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    boolean existsByBookCode(String bookCode);
    Optional<Book> findByBookCode(String bookCode);


    Optional<Book> getByBookCode(String bookCode);

    List<Book> findByCategory(String category);
}
