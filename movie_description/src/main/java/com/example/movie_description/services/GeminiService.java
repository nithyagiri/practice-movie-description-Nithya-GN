
package com.example.movie_description.services;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import jakarta.annotation.PostConstruct;
import org.apache.http.HttpException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class GeminiService {

    private final String geminiApiKey;

    public GeminiService(@Value("${gemini.api.key}") String geminiApiKey) {
        this.geminiApiKey = geminiApiKey;
    }

    public String generateMovieDescription(String title) throws HttpException, IOException {
        try {
            Client client = Client.builder().apiKey(geminiApiKey).build();
            GenerateContentResponse response = client.models.generateContent(
                    "gemini-2.0-flash-001",
                    "Generate a detailed description of the movie with the provided title: " + title + ". Ensure the description is no more than 255 characters.",
                    null
            );
            return response.text();
        }catch (Exception e) {
            System.err.println("Gemini description failed: " + e.getMessage());
            return "Description not available";
        }
    }

    /*public double generateGeminiRating(String title) throws HttpException, IOException {
        Client client = Client.builder().apiKey(geminiApiKey).build();
        GenerateContentResponse response = client.models.generateContent(
                "gemini-2.0-flash-001",
                "Look at IMDB and ONLY respond with the numerical value of the rating for the movie, " + title + ". Do not return anything else. Ensure the number provided is between 1 and 10",
                null
        );
        try {
            return Double.parseDouble(response.text());
        } catch (NumberFormatException e) {
            return 0.0; // fallback if Gemini returns unexpected text
        }
    }
    @PostConstruct
    public void checkApiKey() {
        System.out.println("GEMINI_API_KEY = " + geminiApiKey);
    }*/
}
