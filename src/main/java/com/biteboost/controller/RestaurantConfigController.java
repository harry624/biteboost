package com.biteboost.controller;

import com.biteboost.model.ExtractedMenuDraft;
import com.biteboost.model.MenuUpdateRequest;
import com.biteboost.model.RestaurantConfig;
import com.biteboost.model.RestaurantContent;
import com.biteboost.model.ThemeTokens;
import com.biteboost.service.MenuUploadService;
import com.biteboost.service.RestaurantConfigService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value = "/api/restaurant/{restaurantId}", produces = MediaType.APPLICATION_JSON_VALUE)
public class RestaurantConfigController {

    private final RestaurantConfigService configService;
    private final MenuUploadService menuUploadService;

    public RestaurantConfigController(RestaurantConfigService configService, MenuUploadService menuUploadService) {
        this.configService = configService;
        this.menuUploadService = menuUploadService;
    }

    @GetMapping("/config")
    public RestaurantConfig getConfig(@PathVariable("restaurantId") String restaurantId) {
        return configService.getConfig(restaurantId);
    }

    @PutMapping(path = "/content", consumes = MediaType.APPLICATION_JSON_VALUE)
    public RestaurantConfig updateContent(@PathVariable("restaurantId") String restaurantId, @Valid @RequestBody RestaurantContent content) {
        return configService.updateContent(restaurantId, content);
    }

    @PutMapping(path = "/menu", consumes = MediaType.APPLICATION_JSON_VALUE)
    public RestaurantConfig updateMenu(@PathVariable("restaurantId") String restaurantId, @Valid @RequestBody MenuUpdateRequest menu) {
        return configService.updateMenu(restaurantId, menu.getCategories());
    }

    @PutMapping(path = "/theme", consumes = MediaType.APPLICATION_JSON_VALUE)
    public RestaurantConfig updateTheme(@PathVariable("restaurantId") String restaurantId, @Valid @RequestBody ThemeTokens theme) {
        return configService.updateTheme(restaurantId, theme);
    }

    @PutMapping(path = "/config", consumes = MediaType.APPLICATION_JSON_VALUE)
    public RestaurantConfig updateConfig(@PathVariable("restaurantId") String restaurantId, @Valid @RequestBody RestaurantConfig config) {
        return configService.updateConfig(restaurantId, config);
    }

    @PostMapping(path = "/menu/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ExtractedMenuDraft uploadMenu(@PathVariable("restaurantId") String restaurantId, @RequestPart("file") MultipartFile file) throws Exception {
        return menuUploadService.upload(restaurantId, file);
    }

    @GetMapping(path = "/menu/upload/{jobId}")
    public ExtractedMenuDraft getUploadDraft(@PathVariable("restaurantId") String restaurantId, @PathVariable("jobId") String jobId) {
        return menuUploadService.getDraft(restaurantId, jobId);
    }
}
