package com.biteboost.model;

import jakarta.validation.constraints.NotBlank;

public class Highlight {
    @NotBlank
    private String label;
    @NotBlank
    private String icon;

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
}
