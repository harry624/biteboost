package com.biteboost.controller;

import com.biteboost.model.SocialPostOptions;
import com.biteboost.model.SocialPostPublishRequest;
import com.biteboost.model.SocialPostPublishResult;
import com.biteboost.model.SocialPostRequest;
import com.biteboost.service.SocialPostingService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/social", produces = MediaType.APPLICATION_JSON_VALUE)
public class SocialController {

    private final SocialPostingService socialPostingService;

    public SocialController(SocialPostingService socialPostingService) {
        this.socialPostingService = socialPostingService;
    }

    @PostMapping(path = "/options", consumes = MediaType.APPLICATION_JSON_VALUE)
    public SocialPostOptions options(@Valid @RequestBody SocialPostRequest request) {
        return socialPostingService.generateOptions(request);
    }

    @PostMapping(path = "/publish", consumes = MediaType.APPLICATION_JSON_VALUE)
    public SocialPostPublishResult publish(@Valid @RequestBody SocialPostPublishRequest request) {
        return socialPostingService.publish(request);
    }
}
