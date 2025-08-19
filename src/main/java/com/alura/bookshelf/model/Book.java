package com.alura.bookshelf.model;

import jakarta.persistence.*;

@Entity
@Table(name = "book") // Explicitly naming the table is a common practice
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title; // Changed from 'titulo'
    private String language; // Changed from 'idioma'
    private Integer downloads; // Changed from 'descargas'

    @ManyToOne
    @JoinColumn(name = "author_id") // Explicitly defines the foreign key column name
    private Author author;

    // Default constructor (required by JPA)
    public Book() {}

    // Parameterized constructor
    public Book(String title, String language, Integer downloads, Author author) {
        this.title = title;
        this.language = language;
        this.downloads = downloads;
        this.author = author;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getLanguage() {
        return language;
    }

    public Integer getDownloads() {
        return downloads;
    }

    public Author getAuthor() { // Method name now matches the field type 'Author'
        return author;
    }

}