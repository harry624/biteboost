package com.biteboost.model;

import java.util.ArrayList;
import java.util.List;

public class CompetitorAnalysisResult {
    private List<String> competitorKeywords = new ArrayList<>();
    private List<String> missingKeywords = new ArrayList<>();
    private List<String> recommendedAngles = new ArrayList<>();
    private List<String> landingPageIdeas = new ArrayList<>();

    public List<String> getCompetitorKeywords() {
        return competitorKeywords;
    }

    public void setCompetitorKeywords(List<String> competitorKeywords) {
        this.competitorKeywords = competitorKeywords;
    }

    public List<String> getMissingKeywords() {
        return missingKeywords;
    }

    public void setMissingKeywords(List<String> missingKeywords) {
        this.missingKeywords = missingKeywords;
    }

    public List<String> getRecommendedAngles() {
        return recommendedAngles;
    }

    public void setRecommendedAngles(List<String> recommendedAngles) {
        this.recommendedAngles = recommendedAngles;
    }

    public List<String> getLandingPageIdeas() {
        return landingPageIdeas;
    }

    public void setLandingPageIdeas(List<String> landingPageIdeas) {
        this.landingPageIdeas = landingPageIdeas;
    }
}
