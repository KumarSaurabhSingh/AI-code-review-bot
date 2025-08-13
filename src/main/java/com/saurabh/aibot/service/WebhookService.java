package com.saurabh.aibot.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saurabh.aibot.model.Review;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class WebhookService {

    private final List<Review> reviews = new ArrayList<>();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public boolean processWebhook(String signature, String payload) {
        try {
            JsonNode root = objectMapper.readTree(payload);

            // Example: extract PR review info from GitHub webhook payload
            String prTitle = root.path("pull_request").path("title").asText();
            String repoName = root.path("repository").path("full_name").asText();
            String reviewText = root.path("review").path("body").asText();
            String createdAt = root.path("review").path("submitted_at").asText();

            // Store review
            reviews.add(new Review(prTitle, repoName, reviewText, createdAt));
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Review> getReviews() {
        return reviews;
    }
}
