package com.biteboost.model;

import java.util.ArrayList;
import java.util.List;

public class CompetitorAnalysisRequest {
    private RestaurantProfile restaurant;
    private List<CompetitorProfile> competitors = new ArrayList<>();

    public RestaurantProfile getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(RestaurantProfile restaurant) {
        this.restaurant = restaurant;
    }

    public List<CompetitorProfile> getCompetitors() {
        return competitors;
    }

    public void setCompetitors(List<CompetitorProfile> competitors) {
        this.competitors = competitors;
    }
}
