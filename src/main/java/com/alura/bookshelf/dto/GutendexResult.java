package com.alura.bookshelf.dto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
@JsonIgnoreProperties(ignoreUnknown = true)
public class GutendexResult {
    private List<GutendexBookResponse> results;

    public List<GutendexBookResponse> getResults() {
        return results;
    }
}
