package com.biteboost.model;

import java.util.ArrayList;
import java.util.List;

public class SocialPostRequest {
    private RestaurantProfile restaurant;
    private String baseText;
    private String photoUrl;
    private String eventType; // e.g., holiday, local event
    private List<String> platforms = new ArrayList<>();

    public RestaurantProfile getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(RestaurantProfile restaurant) {
        this.restaurant = restaurant;
    }

    public String getBaseText() {
        return baseText;
    }

    public void setBaseText(String baseText) {
        this.baseText = baseText;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public List<String> getPlatforms() {
        return platforms;
    }

    public void setPlatforms(List<String> platforms) {
        this.platforms = platforms;
    }
}
