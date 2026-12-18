package com.example.sharingapp;

import com.google.gson.annotations.SerializedName;

/**
 * Represents a remote job listing fetched from remote job boards (Remotive API).
 */
public class RemoteJob {

    @SerializedName("id")
    private long id;

    @SerializedName("title")
    private String title;

    @SerializedName("company_name")
    private String companyName;

    @SerializedName("url")
    private String url;

    @SerializedName("publication_date")
    private String publicationDate;

    @SerializedName("job_type")
    private String jobType;

    @SerializedName("description")
    private String description;

    private int matchScore; // Calculated by AI Matcher agent
    private String aiSummary; // AI-generated rationale

    public RemoteJob(long id, String title, String companyName, String url, String publicationDate, String jobType, String description) {
        this.id = id;
        this.title = title;
        this.companyName = companyName;
        this.url = url;
        this.publicationDate = publicationDate;
        this.jobType = jobType;
        this.description = description;
        this.matchScore = 0;
        this.aiSummary = "";
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getUrl() {
        return url;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    public String getJobType() {
        return jobType;
    }

    public String getDescription() {
        return description;
    }

    public int getMatchScore() {
        return matchScore;
    }

    public void setMatchScore(int matchScore) {
        this.matchScore = matchScore;
    }

    public String getAiSummary() {
        return aiSummary;
    }

    public void setAiSummary(String aiSummary) {
        this.aiSummary = aiSummary;
    }
}
