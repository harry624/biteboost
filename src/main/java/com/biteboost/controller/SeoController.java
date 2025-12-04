package com.biteboost.controller;

import com.biteboost.model.LocalSeoPlan;
import com.biteboost.model.SeoBoostRequest;
import com.biteboost.service.SeoPlanService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/seo", produces = MediaType.APPLICATION_JSON_VALUE)
public class SeoController {

    private final SeoPlanService seoPlanService;

    public SeoController(SeoPlanService seoPlanService) {
        this.seoPlanService = seoPlanService;
    }

    @PostMapping(path = "/boost", consumes = MediaType.APPLICATION_JSON_VALUE)
    public LocalSeoPlan boost(@Valid @RequestBody SeoBoostRequest request) {
        return seoPlanService.buildPlan(request.getRestaurant());
    }
}
