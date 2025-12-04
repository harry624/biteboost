package com.biteboost.model;

import java.util.ArrayList;
import java.util.List;

public class PresenceScanRequest {
    private RestaurantProfile restaurant;
    private List<PlatformListing> listings = new ArrayList<>();

    public RestaurantProfile getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(RestaurantProfile restaurant) {
        this.restaurant = restaurant;
    }

    public List<PlatformListing> getListings() {
        return listings;
    }

    public void setListings(List<PlatformListing> listings) {
        this.listings = listings;
    }
}
