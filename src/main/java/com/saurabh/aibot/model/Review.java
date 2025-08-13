package com.saurabh.aibot.model;

public class Review {
    private String prTitle;
    private String repoName;
    private String reviewText;
    private String createdAt;

    public Review(String prTitle, String repoName, String reviewText, String createdAt) {
        this.prTitle = prTitle;
        this.repoName = repoName;
        this.reviewText = reviewText;
        this.createdAt = createdAt;
    }

    public String getPrTitle() { return prTitle; }
    public String getRepoName() { return repoName; }
    public String getReviewText() { return reviewText; }
    public String getCreatedAt() { return createdAt; }
}
