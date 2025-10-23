package com.example.resumeRoast.config;

import com.google.genai.Client;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GenAiConfig {

    @Bean
    Client genAiClient(@Value("${google.api.key}") String apiKey) {
        // The Client auto-targets the Gemini Developer API when initialized with an API key.
        return new Client.Builder().apiKey(apiKey).build();
    }
}
