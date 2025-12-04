package com.biteboost.controller;

import com.biteboost.model.CompetitorAnalysisRequest;
import com.biteboost.model.CompetitorAnalysisResult;
import com.biteboost.service.CompetitorAnalysisService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/competitors", produces = MediaType.APPLICATION_JSON_VALUE)
public class CompetitorController {

    private final CompetitorAnalysisService competitorAnalysisService;

    public CompetitorController(CompetitorAnalysisService competitorAnalysisService) {
        this.competitorAnalysisService = competitorAnalysisService;
    }

    @PostMapping(path = "/keywords", consumes = MediaType.APPLICATION_JSON_VALUE)
    public CompetitorAnalysisResult analyze(@Valid @RequestBody CompetitorAnalysisRequest request) {
        return competitorAnalysisService.analyze(request);
    }
}
