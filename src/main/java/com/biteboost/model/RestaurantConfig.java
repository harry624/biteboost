package com.biteboost.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

public class RestaurantConfig {
    @Valid
    @NotNull
    private RestaurantContent content;

    @Valid
    @NotNull
    private List<MenuCategory> menu = new ArrayList<>();

    @Valid
    @NotNull
    private ThemeTokens theme;

    public RestaurantContent getContent() {
        return content;
    }

    public void setContent(RestaurantContent content) {
        this.content = content;
    }

    public List<MenuCategory> getMenu() {
        return menu;
    }

    public void setMenu(List<MenuCategory> menu) {
        this.menu = menu;
    }

    public ThemeTokens getTheme() {
        return theme;
    }

    public void setTheme(ThemeTokens theme) {
        this.theme = theme;
    }
}
