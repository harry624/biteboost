package com.biteboost.model;

import java.util.ArrayList;
import java.util.List;

public class GoogleBusinessAdvice {
    private String descriptionRewrite;
    private List<String> categoryUpdates = new ArrayList<>();
    private List<String> listingFixes = new ArrayList<>();
    private List<String> photoIdeas = new ArrayList<>();

    public String getDescriptionRewrite() {
        return descriptionRewrite;
    }

    public void setDescriptionRewrite(String descriptionRewrite) {
        this.descriptionRewrite = descriptionRewrite;
    }

    public List<String> getCategoryUpdates() {
        return categoryUpdates;
    }

    public void setCategoryUpdates(List<String> categoryUpdates) {
        this.categoryUpdates = categoryUpdates;
    }

    public List<String> getListingFixes() {
        return listingFixes;
    }

    public void setListingFixes(List<String> listingFixes) {
        this.listingFixes = listingFixes;
    }

    public List<String> getPhotoIdeas() {
        return photoIdeas;
    }

    public void setPhotoIdeas(List<String> photoIdeas) {
        this.photoIdeas = photoIdeas;
    }
}
