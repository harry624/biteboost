package com.biteboost.model;

import java.util.ArrayList;
import java.util.List;

public class LocalSeoPlan {
    private String optimizedDescription;
    private List<String> recommendedCategories = new ArrayList<>();
    private List<String> menuKeywordSuggestions = new ArrayList<>();
    private List<WeeklyKeyword> weeklyKeywords = new ArrayList<>();
    private GoogleBusinessAdvice googleBusinessAdvice;
    private List<String> quickWins = new ArrayList<>();

    public String getOptimizedDescription() {
        return optimizedDescription;
    }

    public void setOptimizedDescription(String optimizedDescription) {
        this.optimizedDescription = optimizedDescription;
    }

    public List<String> getRecommendedCategories() {
        return recommendedCategories;
    }

    public void setRecommendedCategories(List<String> recommendedCategories) {
        this.recommendedCategories = recommendedCategories;
    }

    public List<String> getMenuKeywordSuggestions() {
        return menuKeywordSuggestions;
    }

    public void setMenuKeywordSuggestions(List<String> menuKeywordSuggestions) {
        this.menuKeywordSuggestions = menuKeywordSuggestions;
    }

    public List<WeeklyKeyword> getWeeklyKeywords() {
        return weeklyKeywords;
    }

    public void setWeeklyKeywords(List<WeeklyKeyword> weeklyKeywords) {
        this.weeklyKeywords = weeklyKeywords;
    }

    public GoogleBusinessAdvice getGoogleBusinessAdvice() {
        return googleBusinessAdvice;
    }

    public void setGoogleBusinessAdvice(GoogleBusinessAdvice googleBusinessAdvice) {
        this.googleBusinessAdvice = googleBusinessAdvice;
    }

    public List<String> getQuickWins() {
        return quickWins;
    }

    public void setQuickWins(List<String> quickWins) {
        this.quickWins = quickWins;
    }
}
