package com.biteboost.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CompetitorProfile {
    private String name;
    private String city;
    private String cuisineType;
    private List<String> keywords = new ArrayList<>();
    private List<String> menuItems = new ArrayList<>();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public List<String> getKeywords() {
        return keywords == null ? Collections.emptyList() : keywords;
    }

    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
    }

    public List<String> getMenuItems() {
        return menuItems == null ? Collections.emptyList() : menuItems;
    }

    public void setMenuItems(List<String> menuItems) {
        this.menuItems = menuItems;
    }
}
