package com.example.sharingapp;

import java.util.Arrays;
import java.util.List;

/**
 * AI Agent matcher that evaluates remote jobs across Software/AI, Graphic Design, and Video Editing.
 */
public class JobAiMatcher {

    private static final List<String> TECH_AI_SKILLS = Arrays.asList(
            "android", "java", "kotlin", "mobile", "software", "engineer", "developer", "remote", "full stack",
            "ai", "analyst", "machine learning", "data", "artificial intelligence", "python", "sql"
    );

    private static final List<String> DESIGN_SKILLS = Arrays.asList(
            "graphic", "designer", "ui", "ux", "figma", "photoshop", "illustrator", "creative", "visual", "brand", "design"
    );

    private static final List<String> VIDEO_SKILLS = Arrays.asList(
            "video", "editor", "editing", "premiere", "after effects", "motion graphics", "videographer", "post-production", "media"
    );

    /**
     * Evaluates a job posting across multiple remote roles, computes a match score (0-100), and generates an AI rationale.
     */
    public static void evaluateJob(RemoteJob job) {
        String content = (job.getTitle() + " " + job.getDescription() + " " + job.getCompanyName()).toLowerCase();
        
        int techMatches = countMatches(content, TECH_AI_SKILLS);
        int designMatches = countMatches(content, DESIGN_SKILLS);
        int videoMatches = countMatches(content, VIDEO_SKILLS);

        int maxMatches = Math.max(techMatches, Math.max(designMatches, videoMatches));
        int score = 45 + Math.min(55, maxMatches * 15);
        job.setMatchScore(score);

        if (techMatches >= designMatches && techMatches >= videoMatches) {
            job.setAiSummary("AI Role: Software/AI Analyst. Strong keyword match with technical & data roles.");
        } else if (designMatches >= videoMatches) {
            job.setAiSummary("AI Role: Graphic Design. Matches visual, UI/UX, and branding requirements.");
        } else {
            job.setAiSummary("AI Role: Video Editing. Matches video production and post-production requirements.");
        }
    }

    private static int countMatches(String content, List<String> skills) {
        int count = 0;
        for (String skill : skills) {
            if (content.contains(skill)) {
                count++;
            }
        }
        return count;
    }
}
