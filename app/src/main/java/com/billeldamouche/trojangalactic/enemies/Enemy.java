package com.billeldamouche.trojangalactic.enemies;

/**
 * Abstract base class for all enemy types in the game.
 * Implements encapsulation and polymorphism principles.
 */
public abstract class Enemy {
    protected String name;
    protected String description;
    protected String briefDescription;
    protected int iconResource;
    protected int threatLevel;
    protected boolean isActive;
    protected String[] weaknesses;
    protected String[] abilities;

    protected Enemy(String name, String description, String briefDescription, int iconResource, int threatLevel) {
        this.name = name;
        this.description = description;
        this.briefDescription = briefDescription;
        this.iconResource = iconResource;
        this.threatLevel = Math.max(1, Math.min(5, threatLevel));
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

    // Abstract methods for (polymorphism)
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

    // Method demonstrating (polymorphism)
    public String getFullThreatAssessment() {
        return "THREAT: " + name + "\n" +
                "Level: " + getThreatLevelDescription() + "\n" +
                "Detection: " + getDetectionMethod() + "\n" +
                "Counter: " + getCounterStrategy();
    }
}
