package com.biteboost.controller;

import com.biteboost.model.PresenceScanRequest;
import com.biteboost.model.PresenceScanResult;
import com.biteboost.service.PresenceScanService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/presence", produces = MediaType.APPLICATION_JSON_VALUE)
public class PresenceController {

    private final PresenceScanService presenceScanService;

    public PresenceController(PresenceScanService presenceScanService) {
        this.presenceScanService = presenceScanService;
    }

    @PostMapping(path = "/scan", consumes = MediaType.APPLICATION_JSON_VALUE)
    public PresenceScanResult scan(@Valid @RequestBody PresenceScanRequest request) {
        return presenceScanService.scan(request);
    }
}
