package se.iths.joel.labbgemini.controller;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GeminiController {

    private final Client client = new Client();

    @GetMapping("/ask")
    public String ask(@RequestParam String prompt) {

        GenerateContentResponse response = client.models.generateContent(
                "gemini-3.1-flash-lite-preview",
                prompt,
                null
        );

        return response.text();
    }
}