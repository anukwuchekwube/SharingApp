package com.example.sharingapp;

/**
 * Represents social media account statistics for growth and engagement boosting.
 */
public class SocialAccount {
    private String platform; // e.g. Instagram, TikTok, YouTube, LinkedIn
    private String handle;
    private int followers;
    private int likes;
    private int reach;

    public SocialAccount(String platform, String handle, int followers, int likes, int reach) {
        this.platform = platform;
        this.handle = handle;
        this.followers = followers;
        this.likes = likes;
        this.reach = reach;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getHandle() {
        return handle;
    }

    public void setHandle(String handle) {
        this.handle = handle;
    }

    public int getFollowers() {
        return followers;
    }

    public void setFollowers(int followers) {
        this.followers = followers;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public int getReach() {
        return reach;
    }

    public void setReach(int reach) {
        this.reach = reach;
    }
}
