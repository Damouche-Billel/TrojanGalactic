package com.billeldamouche.trojangalactic.enemies;

import com.billeldamouche.trojangalactic.R;

/**
 * Automated Turret - mounted defensive weapon system
 */
public class AutomatedTurret extends Enemy {

    public AutomatedTurret() {
        super("Turrets",
              "Mounted on walls/ceilings guarding key areas. Rapid-fire energy blasts once activated.",
              "Lethal weapons guarding key areas.",
              R.drawable.turret_icon,
              4);

        setWeaknesses("Stealth bypass", "Environmental puzzles", "Power disruption");
        setAbilities("Rapid-fire energy blasts", "Area denial", "Motion activation", "Strategic positioning");
    }

    @Override
    public String getDetectionMethod() {
        return "Motion sensors - instant activation on movement";
    }

    @Override
    public String getCounterStrategy() {
        return "Stealth bypass routes or solve environmental puzzles to disable";
    }

    @Override
    public String getThreatLevelDescription() {
        return "CRITICAL - Lethal firepower in key chokepoints";
    }
}
