package com.billeldamouche.trojangalactic.enemies;

import com.billeldamouche.trojangalactic.R;

/**
 * Represents a security guard enemy in the game.
 * Humanoid robotic enforcers – fast, precise, merciless.
 * React aggressively if the player is spotted.
 */
public class SecurityGuard extends Enemy {
    // Constructor
    public SecurityGuard() {
        super("Guards",
              "Humanoid robotic enforcers – fast, precise, merciless. React aggressively if the player is spotted.",
              "Fast android units, avoid at all costs.",
              R.drawable.guard_icon,
              4);

        setWeaknesses("Stealth approach", "Environmental hazards", "System overrides");
        setAbilities("Enhanced sensors", "Flashlight illumination", "Aggressive pursuit", "High mobility");
    }

    // Overrides - (Inheritance & Polymorphism)
    @Override
    public String getDetectionMethod() {
        return "Enhanced sensors + flashlight - makes hiding very difficult";
    }

    @Override
    public String getCounterStrategy() {
        return "Avoid at all costs, use environmental traps, or find system overrides";
    }

    @Override
    public String getThreatLevelDescription() {
        return "CRITICAL - Fast, aggressive, and hard to evade";
    }
}
