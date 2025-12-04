package com.biteboost.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ThemeTokens {
    @NotBlank
    private String name;
    @NotBlank
    private String brand;
    @NotBlank
    private String accent;
    @NotBlank
    private String background;
    @NotBlank
    private String surface;
    @NotBlank
    private String surfaceMuted;
    @NotBlank
    private String text;
    @NotBlank
    private String muted;
    @NotNull
    private Integer radius;
    @NotBlank
    private String shadow;
    @NotBlank
    private String heroOverlay;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getAccent() {
        return accent;
    }

    public void setAccent(String accent) {
        this.accent = accent;
    }

    public String getBackground() {
        return background;
    }

    public void setBackground(String background) {
        this.background = background;
    }

    public String getSurface() {
        return surface;
    }

    public void setSurface(String surface) {
        this.surface = surface;
    }

    public String getSurfaceMuted() {
        return surfaceMuted;
    }

    public void setSurfaceMuted(String surfaceMuted) {
        this.surfaceMuted = surfaceMuted;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getMuted() {
        return muted;
    }

    public void setMuted(String muted) {
        this.muted = muted;
    }

    public Integer getRadius() {
        return radius;
    }

    public void setRadius(Integer radius) {
        this.radius = radius;
    }

    public String getShadow() {
        return shadow;
    }

    public void setShadow(String shadow) {
        this.shadow = shadow;
    }

    public String getHeroOverlay() {
        return heroOverlay;
    }

    public void setHeroOverlay(String heroOverlay) {
        this.heroOverlay = heroOverlay;
    }
}
