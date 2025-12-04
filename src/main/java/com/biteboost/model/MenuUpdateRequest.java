package com.biteboost.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

public class MenuUpdateRequest {
    @Valid
    @NotNull
    private List<MenuCategory> categories = new ArrayList<>();

    public List<MenuCategory> getCategories() {
        return categories;
    }

    public void setCategories(List<MenuCategory> categories) {
        this.categories = categories;
    }
}
