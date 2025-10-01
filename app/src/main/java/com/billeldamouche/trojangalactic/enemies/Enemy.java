package com.billeldamouche.trojangalactic.enemies;

/**
 * Abstract base class for all enemies in the Trojan Galactic game.
 * Demonstrates encapsulation with private fields and protected methods,
 * and provides a foundation for inheritance and polymorphism.
 */
public abstract class Enemy {
    protected String name;
    protected String description;
    protected String briefDescription; // New field for compact cards
    protected int iconResource; // New field for enemy icons
    protected int threatLevel; // 1-5 scale
    protected boolean isActive;
    protected String[] weaknesses;
    protected String[] abilities;

    // Constructor with encapsulation
    protected Enemy(String name, String description, String briefDescription, int iconResource, int threatLevel) {
        this.name = name;
        this.description = description;
        this.briefDescription = briefDescription;
        this.iconResource = iconResource;
        this.threatLevel = Math.max(1, Math.min(5, threatLevel)); // Ensure valid range
        this.isActive = true;
    }

    // Getter methods (encapsulation)
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getBriefDescription() {
        return briefDescription;
    }

    public int getIconResource() {
        return iconResource;
    }

    public int getThreatLevel() {
        return threatLevel;
    }

    public boolean isActive() {
        return isActive;
    }

    public String[] getWeaknesses() {
        return weaknesses != null ? weaknesses.clone() : new String[0];
    }

    public String[] getAbilities() {
        return abilities != null ? abilities.clone() : new String[0];
    }

    // Abstract methods for polymorphism
    public abstract String getDetectionMethod();
    public abstract String getCounterStrategy();
    public abstract String getThreatLevelDescription();

    // Protected method for subclasses
    protected void setWeaknesses(String... weaknesses) {
        this.weaknesses = weaknesses.clone();
    }

    protected void setAbilities(String... abilities) {
        this.abilities = abilities.clone();
    }

    // Common behavior that can be overridden
    public void disable() {
        this.isActive = false;
    }

    public void activate() {
        this.isActive = true;
    }

    // Method demonstrating polymorphism
    public String getFullThreatAssessment() {
        StringBuilder assessment = new StringBuilder();
        assessment.append("THREAT: ").append(name).append("\n");
        assessment.append("Level: ").append(getThreatLevelDescription()).append("\n");
        assessment.append("Detection: ").append(getDetectionMethod()).append("\n");
        assessment.append("Counter: ").append(getCounterStrategy());
        return assessment.toString();
    }
}
