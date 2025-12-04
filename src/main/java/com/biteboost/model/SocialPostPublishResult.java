package com.biteboost.model;

import java.util.ArrayList;
import java.util.List;

public class SocialPostPublishResult {
    private String caption;
    private List<String> hashtags = new ArrayList<>();
    private List<String> postedPlatforms = new ArrayList<>();
    private String status;

    public String getCaption() {
        return caption;
    }

    public void setCaption(String caption) {
        this.caption = caption;
    }

    public List<String> getHashtags() {
        return hashtags;
    }

    public void setHashtags(List<String> hashtags) {
        this.hashtags = hashtags;
    }

    public List<String> getPostedPlatforms() {
        return postedPlatforms;
    }

    public void setPostedPlatforms(List<String> postedPlatforms) {
        this.postedPlatforms = postedPlatforms;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
