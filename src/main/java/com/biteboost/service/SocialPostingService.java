package com.biteboost.service;

import com.biteboost.model.RestaurantProfile;
import com.biteboost.model.SocialPostOptions;
import com.biteboost.model.SocialPostPublishRequest;
import com.biteboost.model.SocialPostPublishResult;
import com.biteboost.model.SocialPostRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class SocialPostingService {

    private static final List<String> DEFAULT_PLATFORMS = List.of(
            "Instagram", "Facebook", "TikTok", "Google Business Profile", "Yelp Galleries"
    );

    public SocialPostOptions generateOptions(SocialPostRequest request) {
        RestaurantProfile restaurant = request.getRestaurant();
        List<String> platforms = recommendedPlatforms(request);

        SocialPostOptions options = new SocialPostOptions();
        options.setCaptionOptions(buildCaptions(restaurant, request.getBaseText()));
        options.setHashtagSets(buildHashtags(restaurant));
        options.setEventVersions(buildEventVersions(restaurant, request.getEventType()));
        options.setRecommendedPlatforms(platforms);
        return options;
    }

    public SocialPostPublishResult publish(SocialPostPublishRequest request) {
        SocialPostPublishResult result = new SocialPostPublishResult();
        result.setCaption(request.getCaption());
        result.setHashtags(request.getHashtags());

        List<String> targets = request.getPlatforms().isEmpty() ? DEFAULT_PLATFORMS : request.getPlatforms();
        result.setPostedPlatforms(targets);
        result.setStatus("queued");
        return result;
    }

    private List<String> buildCaptions(RestaurantProfile restaurant, String baseText) {
        String name = restaurant.getName();
        String city = restaurant.getCity();
        String cuisine = humanize(restaurant.getCuisineType());
        String anchor = baseText == null || baseText.isBlank()
                ? "New this week"
                : baseText.trim();

        return List.of(
                anchor + " at " + name + " — " + cuisine + " crafted fresh in " + city + ".",
                "Locals say we're their go-to for " + cuisine.toLowerCase(Locale.ROOT) + ". Swing by " + city + " today!",
                "" + cuisine + " comfort, fast pickup, friendly faces. Order from " + name + " tonight."
        );
    }

    private List<List<String>> buildHashtags(RestaurantProfile restaurant) {
        String city = normalizeTag(restaurant.getCity());
        String cuisine = normalizeTag(restaurant.getCuisineType());
        String neighborhood = normalizeTag(restaurant.getNeighborhood());

        List<String> base = List.of("#foodie", "#foodstagram", "#nearme", "#smallbusiness");
        List<String> geo = neighborhood.isBlank()
                ? List.of("#" + city, "#" + city + "Eats", "#" + cuisine + city)
                : List.of("#" + neighborhood, "#" + city, "#" + cuisine + neighborhood);

        List<String> menuTags = restaurant.getMenuItems().stream()
                .limit(2)
                .map(this::normalizeTag)
                .filter(s -> !s.isBlank())
                .map(tag -> "#" + tag)
                .toList();

        List<String> discover = List.of("#takeout", "#delivery", "#supportlocal");

        return List.of(
                mergeUnique(base, geo),
                mergeUnique(geo, menuTags),
                mergeUnique(discover, geo, menuTags)
        );
    }

    private List<String> buildEventVersions(RestaurantProfile restaurant, String eventType) {
        String city = restaurant.getCity();
        String cuisine = humanize(restaurant.getCuisineType());
        String event = eventType == null || eventType.isBlank() ? "weekend" : eventType;

        return List.of(
                "" + event + " special: free drink with any " + cuisine + " entree. Book now, " + city + "!",
                "" + cuisine + " " + event + " drop — limited portions, DM to reserve."
        );
    }

    private List<String> recommendedPlatforms(SocialPostRequest request) {
        List<String> platforms = new ArrayList<>(request.getPlatforms());
        if (platforms.isEmpty()) {
            platforms.addAll(DEFAULT_PLATFORMS);
        }
        if (isChineseCuisine(request.getRestaurant().getCuisineType())) {
            platforms.add("WeChat Channels");
        }
        return platforms.stream().distinct().toList();
    }

    private boolean isChineseCuisine(String cuisine) {
        if (cuisine == null) {
            return false;
        }
        String normalized = cuisine.toLowerCase(Locale.ROOT);
        return normalized.contains("chinese") || normalized.contains("sichuan") || normalized.contains("cantonese");
    }

    private List<String> mergeUnique(List<String>... lists) {
        Set<String> merged = Arrays.stream(lists)
                .flatMap(List::stream)
                .collect(Collectors.toCollection(LinkedHashSet::new));
        return new ArrayList<>(merged);
    }

    private String normalizeTag(String value) {
        if (value == null) {
            return "";
        }
        return value.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "")
                .trim();
    }

    private String humanize(String value) {
        if (value == null || value.isBlank()) {
            return "Local";
        }
        String trimmed = value.trim();
        return trimmed.substring(0, 1).toUpperCase(Locale.ROOT) + trimmed.substring(1);
    }
}
