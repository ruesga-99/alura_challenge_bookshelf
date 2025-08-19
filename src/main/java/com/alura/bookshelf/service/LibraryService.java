package com.alura.bookshelf.service;

import com.alura.bookshelf.dto.GutendexBookResponse;
import com.alura.bookshelf.dto.GutendexResult;
import com.alura.bookshelf.model.Author;
import com.alura.bookshelf.model.Book;
import com.alura.bookshelf.repository.AuthorRepository;
import com.alura.bookshelf.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LibraryService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final ApiGutendexService apiService;

    public LibraryService(BookRepository bookRepository, AuthorRepository authorRepository, ApiGutendexService apiService) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.apiService = apiService;
    }

    public void searchAndSaveBook(String title) {
        if (bookRepository.existsByTitleIgnoreCase(title)) {
            System.out.println("Book is already registered in the database.");
            return;
        }

        GutendexResult result = apiService.findBookByTitle(title);
        if (result == null || result.getResults().isEmpty()) {
            System.out.println("Book not found.");
            return;
        }

        GutendexBookResponse apiBook = result.getResults().get(0);

        GutendexBookResponse.AutorDto autorDto = apiBook.getAuthors().isEmpty() ? null : apiBook.getAuthors().get(0);
        Author author = new Author(
                autorDto != null ? autorDto.name : "Desconocido",
                autorDto != null ? autorDto.birth_year : null,
                autorDto != null ? autorDto.death_year : null
        );
        authorRepository.save(author);


        // Handle language data
        String language = apiBook.getLanguages().isEmpty() ? "N/A" : apiBook.getLanguages().get(0);
        Book book = new Book(apiBook.getTitle(), language, apiBook.getDownload_count(), author);
        bookRepository.save(book);

        System.out.println("Book saved: " + book.getTitle() + " (" + book.getLanguage() + ")");
    }

    public void listAllBooks() {
        bookRepository.findAll().forEach(book ->
                System.out.println(book.getTitle() + " | " + book.getAuthor().getName() + " | " +
                        book.getLanguage() + " | Downloads: " + book.getDownloads()));
    }

    public void listAllAuthors() {
        authorRepository.findAll().forEach(author ->
                System.out.println(author.getName() + " (" + author.getBirthYear() + " - " +
                        author.getDeathYear() + ")"));
    }

    public void listAuthorsAliveInYear(int year) {
        authorRepository.findAll().stream()
                .filter(author -> author.getBirthYear() != null && author.getBirthYear() <= year &&
                        (author.getDeathYear() == null || author.getDeathYear() >= year))
                .forEach(author -> System.out.println(author.getName()));
    }

    public void listBooksByLanguage(String language) {
        bookRepository.findByLanguageIgnoreCase(language)
                .forEach(book -> System.out.println(book.getTitle() + " | " + book.getAuthor().getName()));
    }
}