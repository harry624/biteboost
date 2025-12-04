package com.biteboost;

import com.biteboost.model.CompetitorAnalysisRequest;
import com.biteboost.model.CompetitorAnalysisResult;
import com.biteboost.model.CompetitorProfile;
import com.biteboost.model.RestaurantProfile;
import com.biteboost.service.CompetitorAnalysisService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

class CompetitorAnalysisServiceTest {

    private final CompetitorAnalysisService service = new CompetitorAnalysisService();

    @Test
    void suggestsMissingKeywords() {
        RestaurantProfile profile = new RestaurantProfile();
        profile.setName("Spice Garden");
        profile.setCuisineType("Thai");
        profile.setCity("Middleton");
        profile.setMenuItems(List.of("Pad thai", "Green curry"));

        CompetitorProfile comp = new CompetitorProfile();
        comp.setName("Bangkok House");
        comp.setCity("Middleton");
        comp.setCuisineType("Thai");
        comp.setKeywords(List.of("late night thai", "pad see ew"));
        comp.setMenuItems(List.of("Pad see ew"));

        CompetitorAnalysisRequest request = new CompetitorAnalysisRequest();
        request.setRestaurant(profile);
        request.setCompetitors(List.of(comp));

        CompetitorAnalysisResult result = service.analyze(request);
        assertFalse(result.getMissingKeywords().isEmpty());
        assertFalse(result.getRecommendedAngles().isEmpty());
    }
}
