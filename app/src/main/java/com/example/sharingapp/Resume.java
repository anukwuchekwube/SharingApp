package com.example.sharingapp;

/**
 * Represents user resume data for ATS generation and optimization.
 */
public class Resume {
    private String fullName;
    private String email;
    private String phone;
    private String targetRole; // e.g. Software Engineer, AI Analyst, Graphic Designer, Video Editor
    private String skills;
    private String experience;

    public Resume(String fullName, String email, String phone, String targetRole, String skills, String experience) {
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.targetRole = targetRole;
        this.skills = skills;
        this.experience = experience;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getTargetRole() {
        return targetRole;
    }

    public void setTargetRole(String targetRole) {
        this.targetRole = targetRole;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }
}
