package com.biteboost.service;

import com.biteboost.model.RestaurantConfig;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RestaurantConfigServiceTest {

    @Test
    void defaultConfigIsPresent() {
        RestaurantConfigService service = new RestaurantConfigService();
        service.initDefaults();
        RestaurantConfig cfg = service.getConfig("default");
        assertNotNull(cfg.getContent());
        assertNotNull(cfg.getMenu());
        assertNotNull(cfg.getTheme());
        assertEquals("Happy Wok Kitchen", cfg.getContent().getName());
    }
}
