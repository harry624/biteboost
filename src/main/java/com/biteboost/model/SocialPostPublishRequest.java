package com.biteboost.model;

import java.util.ArrayList;
import java.util.List;

public class SocialPostPublishRequest {
    private RestaurantProfile restaurant;
    private String caption;
    private List<String> hashtags = new ArrayList<>();
    private List<String> platforms = new ArrayList<>();
    private String photoUrl;

    public RestaurantProfile getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(RestaurantProfile restaurant) {
        this.restaurant = restaurant;
    }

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

    public List<String> getPlatforms() {
        return platforms;
    }

    public void setPlatforms(List<String> platforms) {
        this.platforms = platforms;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }
}
