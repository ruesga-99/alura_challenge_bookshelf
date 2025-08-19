package com.alura.bookshelf.repository;

import com.alura.bookshelf.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    boolean existsByTitleIgnoreCase(String titulo);
    List<Book> findByLanguageIgnoreCase(String idioma);
}
