package com.biteboost.model;

public class PlatformWarning {
    private String platform;
    private String severity; // info | warning | critical
    private String message;

    public PlatformWarning() {
    }

    public PlatformWarning(String platform, String severity, String message) {
        this.platform = platform;
        this.severity = severity;
        this.message = message;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
