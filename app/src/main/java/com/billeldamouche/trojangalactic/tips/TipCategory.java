package com.billeldamouche.trojangalactic.tips;

/**
 * Enumeration of different tip categories for the survival tips system
 */
public enum TipCategory {
    STEALTH("Stealth", "Master the art of remaining undetected"),
    PUZZLE("Puzzle", "Solve complex challenges and bypass security"),
    MOVEMENT("Movement", "Navigate efficiently through dangerous areas"),
    TIMING("Timing", "Perfect your timing for critical moments"),
    OBSERVATION("Observation", "Learn to read your environment and threats");

    private final String displayName;
    private final String description;

    // Constructor
    TipCategory(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    // Getters
    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }
}
