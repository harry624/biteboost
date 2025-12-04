package com.biteboost.model;

import java.util.ArrayList;
import java.util.List;

public class PresenceScanResult {
    private List<PlatformWarning> warnings = new ArrayList<>();
    private List<String> blockingIssues = new ArrayList<>();
    private List<String> suggestedFixes = new ArrayList<>();

    public List<PlatformWarning> getWarnings() {
        return warnings;
    }

    public void setWarnings(List<PlatformWarning> warnings) {
        this.warnings = warnings;
    }

    public List<String> getBlockingIssues() {
        return blockingIssues;
    }

    public void setBlockingIssues(List<String> blockingIssues) {
        this.blockingIssues = blockingIssues;
    }

    public List<String> getSuggestedFixes() {
        return suggestedFixes;
    }

    public void setSuggestedFixes(List<String> suggestedFixes) {
        this.suggestedFixes = suggestedFixes;
    }
}
