package com.alura.bookshelf.controller;

import com.alura.bookshelf.service.LibraryService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class Console {
    private final LibraryService libraryService;
    private final Scanner scanner = new Scanner(System.in);

    public Console(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    public void displayMenu() {
        int option;
        do {
            System.out.println("-------------------------------------------");
            System.out.println("Alura Bookshelf");
            System.out.println("1. Search book by title");
            System.out.println("2. List all registered books");
            System.out.println("3. List all registered authors");
            System.out.println("4. List authors alive in a specific year");
            System.out.println("5. List books by language");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");

            option = Integer.parseInt(scanner.nextLine());

            switch (option) {
                case 1 -> {
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    libraryService.searchAndSaveBook(title);
                }
                case 2 -> libraryService.listAllBooks();
                case 3 -> libraryService.listAllAuthors();
                case 4 -> {
                    System.out.print("Enter year: ");
                    int year = Integer.parseInt(scanner.nextLine());
                    libraryService.listAuthorsAliveInYear(year);
                }
                case 5 -> {
                    System.out.print("Enter language code (es, en, fr, pt): ");
                    String language = scanner.nextLine();
                    libraryService.listBooksByLanguage(language);
                }
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid option");
            }
        } while (option != 0);
    }
}