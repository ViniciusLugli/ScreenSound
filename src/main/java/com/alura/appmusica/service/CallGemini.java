package com.alura.appmusica.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import io.github.cdimascio.dotenv.Dotenv;

public class CallGemini {
    private static final String MODEL = "gemini-2.0-flash-lite";
    private static final Dotenv dotenv = Dotenv.load();
    private static final String API_KEY = dotenv.get("API_KEY");

    public static String getArtistInfo(String artist) {
        Client cliente = Client.builder()
                .apiKey(API_KEY)
                .build();

        String prompt = "Eu vou te passar um nome de um artista, procure sobre ele e crie um breve resumo sobre ele. \nArtista: " + artist;

        GenerateContentConfig config = GenerateContentConfig.builder()
                .temperature(0.5F)
                .maxOutputTokens(1024)
                .topP(0.8F)
                .candidateCount(1)
                .build();

        GenerateContentResponse response = cliente.models.generateContent(MODEL, prompt, config);

        return response.text();
    }
}
