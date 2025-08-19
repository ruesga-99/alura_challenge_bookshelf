package com.alura.bookshelf;

import com.alura.bookshelf.controller.Console;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BookshelfApp {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(BookshelfApp.class, args);

        Console console = context.getBean(Console.class);
        console.displayMenu();
    }
}