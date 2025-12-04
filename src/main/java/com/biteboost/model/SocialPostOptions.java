package com.biteboost.model;

import java.util.ArrayList;
import java.util.List;

public class SocialPostOptions {
    private List<String> captionOptions = new ArrayList<>();
    private List<List<String>> hashtagSets = new ArrayList<>();
    private List<String> eventVersions = new ArrayList<>();
    private List<String> recommendedPlatforms = new ArrayList<>();

    public List<String> getCaptionOptions() {
        return captionOptions;
    }

    public void setCaptionOptions(List<String> captionOptions) {
        this.captionOptions = captionOptions;
    }

    public List<List<String>> getHashtagSets() {
        return hashtagSets;
    }

    public void setHashtagSets(List<List<String>> hashtagSets) {
        this.hashtagSets = hashtagSets;
    }

    public List<String> getEventVersions() {
        return eventVersions;
    }

    public void setEventVersions(List<String> eventVersions) {
        this.eventVersions = eventVersions;
    }

    public List<String> getRecommendedPlatforms() {
        return recommendedPlatforms;
    }

    public void setRecommendedPlatforms(List<String> recommendedPlatforms) {
        this.recommendedPlatforms = recommendedPlatforms;
    }
}
