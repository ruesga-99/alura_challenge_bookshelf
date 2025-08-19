package com.alura.bookshelf.service;

import com.alura.bookshelf.dto.GutendexResult;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
public class ApiGutendexService {
    private final ObjectMapper mapper = new ObjectMapper();

    public GutendexResult findBookByTitle(String title) {
        try {
            // Properly encode the title for URL safety
            String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8.toString());
            String url = "https://gutendex.com/books?search=" + encodedTitle;

            return mapper.readValue(new URL(url), GutendexResult.class);
        } catch (IOException e) {
            System.err.println("Error querying the API: " + e.getMessage());
            return null;
        }
    }
}