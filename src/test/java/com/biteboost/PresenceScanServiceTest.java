package com.biteboost;

import com.biteboost.model.PlatformListing;
import com.biteboost.model.PresenceScanRequest;
import com.biteboost.model.PresenceScanResult;
import com.biteboost.model.RestaurantProfile;
import com.biteboost.service.PresenceScanService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

class PresenceScanServiceTest {

    private final PresenceScanService service = new PresenceScanService();

    @Test
    void flagsMissingListings() {
        RestaurantProfile restaurant = new RestaurantProfile();
        restaurant.setName("Golden Wok");
        restaurant.setCuisineType("Chinese");
        restaurant.setCity("Middleton");

        PlatformListing google = new PlatformListing();
        google.setPlatform("Google");
        google.setHasHours(false);
        google.setHasPhone(false);
        google.setHasAddress(false);
        google.setHasMenu(false);
        google.setHasPhotos(false);
        google.setVerified(false);

        PresenceScanRequest request = new PresenceScanRequest();
        request.setRestaurant(restaurant);
        request.setListings(List.of(google));

        PresenceScanResult result = service.scan(request);

        assertFalse(result.getWarnings().isEmpty());
        assertFalse(result.getBlockingIssues().isEmpty());
    }
}
