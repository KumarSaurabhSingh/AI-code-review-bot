package com.saurabh.aibot.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AIReviewService {

    @Value("${openrouter.api.key}")
    private String apiKey;

    public String reviewCode(String code) {
        try {
            String body = """
            {
                "model": "openai/gpt-4",
                "messages": [
                    {
                        "role": "system",
                        "content": "You are an expert senior software engineer AI. Provide a detailed, insightful, and constructive pull request review. \\
                                Highlight strengths, potential bugs, code smells, performance issues, security vulnerabilities, and suggestions for improvement. \\
                                Be precise, professional, and actionable. Use clear markdown formatting."
                    },
                    {
                        "role": "user",
                        "content": "Please review the following code thoroughly and provide detailed, actionable feedback with bullet points and examples:\n\n%s"
                    }
                ],
                "temperature": 0.3
            }
            """.formatted(code.replace("\"", "\\\""));

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI("https://openrouter.ai/api/v1/chat/completions"))
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Parse JSON to extract AI's message
            ObjectMapper mapper = new ObjectMapper();
            JsonNode json = mapper.readTree(response.body());
            return json.path("choices").get(0).path("message").path("content").asText();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error reviewing code";
        }
    }
}
