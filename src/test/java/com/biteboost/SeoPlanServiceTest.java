package com.biteboost;

import com.biteboost.model.LocalSeoPlan;
import com.biteboost.model.RestaurantProfile;
import com.biteboost.service.SeoPlanService;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class SeoPlanServiceTest {

    private final SeoPlanService service = new SeoPlanService();

    @Test
    void generatesSeoPlanWithIdeas() {
        RestaurantProfile profile = new RestaurantProfile();
        profile.setName("Lantern Ramen");
        profile.setCuisineType("Japanese");
        profile.setCity("Middleton");
        profile.setNeighborhood("Downtown");
        profile.setDescription("Broth-focused ramen shop with small plates.");
        profile.setMenuItems(List.of("Tonkotsu ramen", "Spicy miso ramen", "Crispy gyoza"));
        profile.setCategories(List.of("Noodle house"));
        profile.setHours(Map.of("Mon", "11-9"));

        LocalSeoPlan plan = service.buildPlan(profile);

        assertNotNull(plan.getOptimizedDescription());
        assertFalse(plan.getRecommendedCategories().isEmpty());
        assertFalse(plan.getMenuKeywordSuggestions().isEmpty());
        assertNotNull(plan.getGoogleBusinessAdvice());
        assertFalse(plan.getWeeklyKeywords().isEmpty());
    }
}
