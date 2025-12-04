package com.biteboost;

import com.biteboost.model.RestaurantProfile;
import com.biteboost.model.SocialPostOptions;
import com.biteboost.model.SocialPostPublishRequest;
import com.biteboost.model.SocialPostPublishResult;
import com.biteboost.model.SocialPostRequest;
import com.biteboost.service.SocialPostingService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class SocialPostingServiceTest {

    private final SocialPostingService service = new SocialPostingService();

    @Test
    void generatesCaptionsHashtagsAndEvents() {
        RestaurantProfile restaurant = new RestaurantProfile();
        restaurant.setName("Golden Wok");
        restaurant.setCuisineType("Chinese");
        restaurant.setCity("Middleton");
        restaurant.setNeighborhood("Downtown");
        restaurant.setMenuItems(List.of("Shanghai wonton"));

        SocialPostRequest request = new SocialPostRequest();
        request.setRestaurant(restaurant);
        request.setBaseText("New lunch special");
        request.setEventType("Lunar New Year");

        SocialPostOptions options = service.generateOptions(request);
        assertEquals(3, options.getCaptionOptions().size());
        assertEquals(3, options.getHashtagSets().size());
        assertFalse(options.getEventVersions().isEmpty());
        assertFalse(options.getRecommendedPlatforms().isEmpty());
    }

    @Test
    void publishQueuesAcrossPlatforms() {
        RestaurantProfile restaurant = new RestaurantProfile();
        restaurant.setName("Golden Wok");
        restaurant.setCuisineType("Chinese");
        restaurant.setCity("Middleton");

        SocialPostPublishRequest publishRequest = new SocialPostPublishRequest();
        publishRequest.setRestaurant(restaurant);
        publishRequest.setCaption("Caption");
        publishRequest.setHashtags(List.of("#food"));
        publishRequest.setPlatforms(List.of("Instagram", "Facebook"));

        SocialPostPublishResult result = service.publish(publishRequest);
        assertEquals(2, result.getPostedPlatforms().size());
        assertEquals("queued", result.getStatus());
    }
}
