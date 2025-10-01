package com.billeldamouche.trojangalactic.enemies;

import com.billeldamouche.trojangalactic.R;

/**
 * Patrol Drone enemy - mobile aerial threat with scanning beams
 */
public class PatrolDrone extends Enemy {

    public PatrolDrone() {
        super("Drones",
              "Floating machines with red scanning beams. Move along patrol paths but may divert if they hear noise.",
              "They patrol, stay out of sight and use stealth.",
              R.drawable.drone_icon,
              3);

        setWeaknesses("EMP traps", "Careful timing", "Sound distractions");
        setAbilities("Aerial mobility", "Red scanning beams", "Audio detection", "Route deviation");
    }

    @Override
    public String getDetectionMethod() {
        return "Red scanning beams + audio sensors";
    }

    @Override
    public String getCounterStrategy() {
        return "Use EMP traps, time movements carefully, or create noise distractions";
    }

    @Override
    public String getThreatLevelDescription() {
        return "HIGH - Mobile and adaptive patrol patterns";
    }
}
