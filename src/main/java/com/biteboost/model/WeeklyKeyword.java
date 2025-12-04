package com.biteboost.model;

public class WeeklyKeyword {
    private String keyword;
    private String whyItMatters;
    private String suggestedPost;
    private String recommendedChannel;

    public WeeklyKeyword() {
    }

    public WeeklyKeyword(String keyword, String whyItMatters, String suggestedPost, String recommendedChannel) {
        this.keyword = keyword;
        this.whyItMatters = whyItMatters;
        this.suggestedPost = suggestedPost;
        this.recommendedChannel = recommendedChannel;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getWhyItMatters() {
        return whyItMatters;
    }

    public void setWhyItMatters(String whyItMatters) {
        this.whyItMatters = whyItMatters;
    }

    public String getSuggestedPost() {
        return suggestedPost;
    }

    public void setSuggestedPost(String suggestedPost) {
        this.suggestedPost = suggestedPost;
    }

    public String getRecommendedChannel() {
        return recommendedChannel;
    }

    public void setRecommendedChannel(String recommendedChannel) {
        this.recommendedChannel = recommendedChannel;
    }
}
