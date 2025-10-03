package com.billeldamouche.trojangalactic.enemies;

import com.billeldamouche.trojangalactic.R;

/**
 * Represents a surveillance camera enemy in the game.
 * Fixed in corners or corridors, sweeping back and forth.
 * Trigger alarms if the player is caught in their cone of vision.
 */
public class SurveillanceCamera extends Enemy {
    // Constructor
    public SurveillanceCamera() {
        super("Cameras",
              "Fixed in corners or corridors, sweeping back and forth. Trigger alarms if the player is caught in their cone of vision.",
              "Avoid detection by staying in shadows.",
              R.drawable.camera_icon,
              2);

        setWeaknesses("Hidden terminals", "Power disruption", "Blind spots");
        setAbilities("Motion detection", "Alarm triggering", "180° sweep pattern");
    }

    // Overrides - (Inheritance & Polymorphism)
    @Override
    public String getDetectionMethod() {
        return "Cone of vision sweeps - predictable pattern";
    }

    @Override
    public String getCounterStrategy() {
        return "Time movements between sweeps, disable via terminals, or cut power";
    }

    @Override
    public String getThreatLevelDescription() {
        return "MODERATE - Stationary but alarm-triggering";
    }
}
