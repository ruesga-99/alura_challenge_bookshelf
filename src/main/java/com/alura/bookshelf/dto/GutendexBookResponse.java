package com.alura.bookshelf.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GutendexBookResponse {
    private String title;
    private List<AutorDto> authors;
    private List<String> languages;
    private Integer download_count;

    public String getTitle() { return title; }
    public List<AutorDto> getAuthors() { return authors; }
    public List<String> getLanguages() { return languages; }
    public Integer getDownload_count() { return download_count; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class AutorDto {
        public String name;
        public Integer birth_year;
        public Integer death_year;
    }
}
