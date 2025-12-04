package com.biteboost.service;

import com.biteboost.model.CompetitorAnalysisRequest;
import com.biteboost.model.CompetitorAnalysisResult;
import com.biteboost.model.CompetitorProfile;
import com.biteboost.model.RestaurantProfile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class CompetitorAnalysisService {

    public CompetitorAnalysisResult analyze(CompetitorAnalysisRequest request) {
        RestaurantProfile restaurant = request.getRestaurant();
        Set<String> restaurantKeywords = extractKeywords(restaurant);

        Set<String> competitorKeywords = request.getCompetitors().stream()
                .flatMap(comp -> extractKeywords(comp).stream())
                .collect(Collectors.toCollection(LinkedHashSet::new));

        Set<String> missing = new LinkedHashSet<>(competitorKeywords);
        missing.removeAll(restaurantKeywords);

        CompetitorAnalysisResult result = new CompetitorAnalysisResult();
        result.setCompetitorKeywords(new ArrayList<>(competitorKeywords));
        result.setMissingKeywords(new ArrayList<>(missing));
        result.setRecommendedAngles(buildAngles(restaurant, missing));
        result.setLandingPageIdeas(buildLandingPageIdeas(restaurant, missing));
        return result;
    }

    private Set<String> extractKeywords(RestaurantProfile restaurant) {
        Set<String> keywords = new LinkedHashSet<>();
        keywords.add(normalize(restaurant.getCuisineType()));
        keywords.add(normalize(restaurant.getCity()));
        if (restaurant.getNeighborhood() != null) {
            keywords.add(normalize(restaurant.getNeighborhood()));
        }
        restaurant.getCategories().forEach(cat -> keywords.add(normalize(cat)));
        restaurant.getMenuItems().forEach(item -> keywords.addAll(split(item)));
        return keywords;
    }

    private Set<String> extractKeywords(CompetitorProfile competitor) {
        Set<String> keywords = new LinkedHashSet<>();
        keywords.add(normalize(competitor.getCuisineType()));
        keywords.add(normalize(competitor.getCity()));
        competitor.getKeywords().forEach(k -> keywords.add(normalize(k)));
        competitor.getMenuItems().forEach(item -> keywords.addAll(split(item)));
        return keywords;
    }

    private List<String> buildAngles(RestaurantProfile restaurant, Set<String> missing) {
        String cuisine = restaurant.getCuisineType();
        String city = restaurant.getCity();
        String standoutDish = restaurant.getMenuItems().stream().findFirst().orElse("signature dish");

        List<String> angles = new ArrayList<>();
        angles.add("Own 'best " + cuisine + " in " + city + "' with 2 weekly GBP posts.");
        angles.add("Publish a 'Why " + standoutDish + "' story page using " + missingKeyword(missing) + ".");
        angles.add("Collect 3 reviews mentioning speed and " + standoutDish + " to outrank takeout competitors.");
        return angles;
    }

    private List<String> buildLandingPageIdeas(RestaurantProfile restaurant, Set<String> missing) {
        String city = restaurant.getCity();
        String cuisine = restaurant.getCuisineType();
        String keyword = missingKeyword(missing);
        return List.of(
                cuisine + " catering in " + city,
                "Late night " + cuisine + " " + city,
                humanize(keyword) + " specials in " + city
        );
    }

    private String missingKeyword(Set<String> missing) {
        return missing.stream().findFirst().orElse("local favorite");
    }

    private String normalize(String value) {
        if (value == null) {
            return "";
        }
        return value.toLowerCase(Locale.ROOT).trim();
    }

    private Set<String> split(String value) {
        if (value == null) {
            return Set.of();
        }
        return Stream.of(value.split("[\\s,/]+"))
                .map(this::normalize)
                .filter(s -> !s.isBlank())
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    private String humanize(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return "Local favorite";
        }
        return keyword.substring(0, 1).toUpperCase(Locale.ROOT) + keyword.substring(1);
    }
}
