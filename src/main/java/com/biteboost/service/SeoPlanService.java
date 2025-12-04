package com.biteboost.service;

import com.biteboost.model.GoogleBusinessAdvice;
import com.biteboost.model.LocalSeoPlan;
import com.biteboost.model.RestaurantProfile;
import com.biteboost.model.WeeklyKeyword;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class SeoPlanService {

    public LocalSeoPlan buildPlan(RestaurantProfile restaurant) {
        LocalSeoPlan plan = new LocalSeoPlan();
        Set<String> keywordPool = buildKeywordPool(restaurant);

        plan.setOptimizedDescription(craftDescription(restaurant, keywordPool));
        plan.setRecommendedCategories(recommendCategories(restaurant));
        plan.setMenuKeywordSuggestions(suggestMenuKeywords(restaurant, keywordPool));
        plan.setWeeklyKeywords(buildWeeklyKeywords(restaurant));
        plan.setGoogleBusinessAdvice(buildGoogleAdvice(restaurant, keywordPool));
        plan.setQuickWins(buildQuickWins(restaurant));
        return plan;
    }

    private Set<String> buildKeywordPool(RestaurantProfile restaurant) {
        Set<String> keywords = new LinkedHashSet<>();
        keywords.add(restaurant.getCuisineType());
        keywords.add(restaurant.getCity());
        if (restaurant.getNeighborhood() != null) {
            keywords.add(restaurant.getNeighborhood());
        }
        restaurant.getMenuItems().forEach(item -> keywords.addAll(splitKeywords(item)));
        restaurant.getCategories().forEach(keywords::add);
        return keywords.stream()
                .filter(k -> k != null && !k.isBlank())
                .map(this::normalize)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    private String craftDescription(RestaurantProfile restaurant, Set<String> keywordPool) {
        String location = restaurant.getNeighborhood() != null && !restaurant.getNeighborhood().isBlank()
                ? restaurant.getNeighborhood() + ", " + restaurant.getCity()
                : restaurant.getCity();

        String topKeywords = keywordPool.stream()
                .limit(6)
                .map(this::humanize)
                .collect(Collectors.joining(", "));

        return String.format(
                "%s is a neighborhood %s spot in %s. Known for %s. Freshly prepped, quick takeout, and friendly service for locals searching 'best %s near me'.",
                restaurant.getName(),
                humanize(restaurant.getCuisineType()),
                location,
                topKeywords,
                humanize(restaurant.getCuisineType())
        );
    }

    private List<String> recommendCategories(RestaurantProfile restaurant) {
        List<String> defaults = new ArrayList<>(List.of("Restaurant", "Takeout Restaurant", "Delivery Restaurant"));
        Map<String, List<String>> cuisineToCategory = Map.of(
                "chinese", List.of("Chinese Restaurant", "Dumpling Restaurant", "Noodle Shop"),
                "japanese", List.of("Japanese Restaurant", "Ramen Restaurant", "Sushi Restaurant"),
                "italian", List.of("Italian Restaurant", "Pasta Shop", "Pizza Restaurant"),
                "mexican", List.of("Mexican Restaurant", "Taco Restaurant"),
                "indian", List.of("Indian Restaurant", "Curry House"),
                "thai", List.of("Thai Restaurant", "Noodle Shop"),
                "coffee", List.of("Coffee Shop", "Cafe")
        );

        String cuisineKey = normalize(restaurant.getCuisineType());
        cuisineToCategory.forEach((key, value) -> {
            if (cuisineKey.contains(key)) {
                defaults.addAll(value);
            }
        });

        restaurant.getCategories().forEach(cat -> defaults.add(humanize(cat)));
        return defaults.stream()
                .distinct()
                .limit(8)
                .toList();
    }

    private List<String> suggestMenuKeywords(RestaurantProfile restaurant, Set<String> keywordPool) {
        Set<String> menu = restaurant.getMenuItems().stream()
                .flatMap(item -> splitKeywords(item).stream())
                .map(this::humanize)
                .collect(Collectors.toCollection(LinkedHashSet::new));

        List<String> base = new ArrayList<>();
        base.add("best " + humanize(restaurant.getCuisineType()) + " in " + restaurant.getCity());
        base.addAll(menu);

        keywordPool.stream()
                .filter(k -> k.contains(restaurant.getCity().toLowerCase(Locale.ROOT)))
                .forEach(k -> base.add("" + humanize(k)));

        return base.stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .limit(10)
                .toList();
    }

    private List<WeeklyKeyword> buildWeeklyKeywords(RestaurantProfile restaurant) {
        String city = restaurant.getCity();
        String cuisine = humanize(restaurant.getCuisineType());
        String bestDish = restaurant.getMenuItems().stream().findFirst().orElse("signature dish");

        return List.of(
                new WeeklyKeyword(
                        cuisine + " lunch near me",
                        "Targets people searching midday within a 2-mile radius.",
                        "Post a 20-second kitchen clip of " + bestDish + " with a lunch combo price and pickup time.",
                        "Google / Instagram Reels"
                ),
                new WeeklyKeyword(
                        "" + city + " " + cuisine + " takeout",
                        "Own the local takeout intent for busy weekdays.",
                        "Carousel of 3 fastest takeout dishes with ready-in minutes + order link.",
                        "Instagram / Facebook"
                ),
                new WeeklyKeyword(
                        "" + cuisine + " date night " + city,
                        "Weekend diners looking for a cozy spot.",
                        "Photo set of your coziest seating and a shareable appetizer special.",
                        "Google Posts / Yelp Photo"
                ),
                new WeeklyKeyword(
                        humanize(bestDish) + " " + city,
                        "Win the signature dish searches that competitors already rank for.",
                        "Short story: why this dish is special + chef quote + review pull quote.",
                        "Instagram / Google Business Profile"
                )
        );
    }

    private GoogleBusinessAdvice buildGoogleAdvice(RestaurantProfile restaurant, Set<String> keywordPool) {
        GoogleBusinessAdvice advice = new GoogleBusinessAdvice();
        advice.setDescriptionRewrite(craftDescription(restaurant, keywordPool));

        List<String> categories = recommendCategories(restaurant).stream()
                .filter(cat -> !cat.equalsIgnoreCase("Restaurant"))
                .limit(5)
                .toList();
        advice.setCategoryUpdates(categories);

        advice.setListingFixes(List.of(
                "Add delivery/pickup attributes and mark busy hours for " + locationLabel(restaurant),
                "Pin top 5-star review mentioning " + humanize(restaurant.getCuisineType()) + ", photos, or speed.",
                "Publish a weekly Google Post using the weekly keywords to stay fresh."
        ));

        advice.setPhotoIdeas(List.of(
                "Front sign + door (helps Maps confidence)",
                "3 best-selling dishes in daylight",
                "Team member plating " + humanize(restaurant.getCuisineType()) + " signature",
                "Menu board with clear pricing"
        ));
        return advice;
    }

    private List<String> buildQuickWins(RestaurantProfile restaurant) {
        List<String> quickWins = new ArrayList<>();
        quickWins.add("Ensure hours are identical on Google, Yelp, and Apple Maps.");
        if (restaurant.getWebsite() == null || restaurant.getWebsite().isBlank()) {
            quickWins.add("Add a simple ordering link (Toast/UberEats/DoorDash) to all listings.");
        }
        String geoLabel = locationLabel(restaurant);
        quickWins.add("Use geo phrases like 'near " + geoLabel + "' in 3 new posts this week.");
        quickWins.add("Reply to the last 5 Google reviews with dish keywords.");
        return quickWins;
    }

    private String locationLabel(RestaurantProfile restaurant) {
        return restaurant.getNeighborhood() != null && !restaurant.getNeighborhood().isBlank()
                ? restaurant.getNeighborhood()
                : restaurant.getCity();
    }

    private List<String> splitKeywords(String raw) {
        if (raw == null) {
            return List.of();
        }
        return Arrays.stream(raw.split("[\\s,/]+"))
                .map(this::normalize)
                .filter(s -> !s.isBlank())
                .toList();
    }

    private String normalize(String input) {
        if (input == null) {
            return "";
        }
        String normalized = input.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9 ]", " ");
        return normalized.trim().replaceAll("\\s+", " ");
    }

    private String humanize(String keyword) {
        if (keyword == null) {
            return "";
        }
        String value = keyword.trim();
        if (value.isEmpty()) {
            return value;
        }
        if (value.length() == 1) {
            return value.toUpperCase(Locale.ROOT);
        }
        return value.substring(0, 1).toUpperCase(Locale.ROOT) + value.substring(1);
    }
}
