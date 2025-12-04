package com.biteboost.service;

import com.biteboost.model.PlatformListing;
import com.biteboost.model.PlatformWarning;
import com.biteboost.model.PresenceScanRequest;
import com.biteboost.model.PresenceScanResult;
import com.biteboost.model.RestaurantProfile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
public class PresenceScanService {

    private static final Set<String> MUST_HAVE_PLATFORMS = Set.of("google", "yelp", "apple maps");

    public PresenceScanResult scan(PresenceScanRequest request) {
        PresenceScanResult result = new PresenceScanResult();
        RestaurantProfile profile = request.getRestaurant();
        List<PlatformListing> listings = request.getListings();
        Set<String> presentPlatforms = new HashSet<>();

        listings.forEach(listing -> {
            String platformKey = normalize(listing.getPlatform());
            presentPlatforms.add(platformKey);

            if (!listing.isHasHours() || !listing.isHasPhone() || !listing.isHasAddress()) {
                result.getWarnings().add(new PlatformWarning(
                        listing.getPlatform(),
                        "critical",
                        "Missing hours/phone/address. Listings drop in rank when basics are empty."
                ));
            }
            if (!listing.isHasMenu()) {
                result.getWarnings().add(new PlatformWarning(
                        listing.getPlatform(),
                        "warning",
                        "Add menu link so 'menu' queries convert."));
            }
            if (!listing.isHasPhotos()) {
                result.getWarnings().add(new PlatformWarning(
                        listing.getPlatform(),
                        "warning",
                        "Upload 5-8 recent photos. Recency boosts click-through."));
            }
            if (!listing.isVerified()) {
                result.getWarnings().add(new PlatformWarning(
                        listing.getPlatform(),
                        "info",
                        "Verify ownership to unlock posts and insights."));
            }
        });

        MUST_HAVE_PLATFORMS.forEach(platform -> {
            if (!presentPlatforms.contains(platform)) {
                result.getBlockingIssues().add("Claim your " + platform + " listing.");
            }
        });

        if (profile.getPhone() == null || profile.getPhone().isBlank()) {
            result.getBlockingIssues().add("Add a consistent phone number across listings.");
        }
        if (profile.getAddress() == null || profile.getAddress().isBlank()) {
            result.getBlockingIssues().add("Add street address to all profiles so maps can rank you locally.");
        }
        if (profile.getHours() == null || profile.getHours().isEmpty()) {
            result.getSuggestedFixes().add("Publish hours; empty hours hide you on 'open now' searches.");
        }

        result.getSuggestedFixes().add("Match hours exactly on Google, Yelp, and Apple Maps.");
        result.getSuggestedFixes().add("Add ordering links (UberEats/DoorDash/Toast) to every platform.");
        result.getSuggestedFixes().add("Post a weekly update on Google Business Profile to stay 'recent'.");
        return result;
    }

    private String normalize(String value) {
        if (value == null) {
            return "";
        }
        return value.toLowerCase(Locale.ROOT).trim();
    }
}
