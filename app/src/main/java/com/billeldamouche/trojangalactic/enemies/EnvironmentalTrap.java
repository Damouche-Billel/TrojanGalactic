package com.billeldamouche.trojangalactic.enemies;

import com.billeldamouche.trojangalactic.R;

/**
 * Represents environmental traps in the game.
 * Includes laser grids, floor sensors, and collapsing panels.
 * Forces players to think ahead and stay calm under pressure.
 */
public class EnvironmentalTrap extends Enemy {
    // Constructor
    public EnvironmentalTrap() {
        super("Traps",
              "Laser grids, floor sensors, and collapsing panels. Force the player to think ahead and stay calm under pressure.",
              "Disable or find another route to bypass.",
              R.drawable.trap_icon,
              3);

        setWeaknesses("Careful observation", "Timing", "Alternative routes");
        setAbilities("Pressure activation", "Laser detection", "Environmental damage", "Area blocking");
    }

    //Overrides - (Inheritance & Polymorphism)
    @Override
    public String getDetectionMethod() {
        return "Pressure plates, laser grids, and proximity sensors";
    }

    @Override
    public String getCounterStrategy() {
        return "Observe patterns, time movements carefully, find alternative routes";
    }

    @Override
    public String getThreatLevelDescription() {
        return "HIGH - Requires patience and strategic thinking";
    }
}
