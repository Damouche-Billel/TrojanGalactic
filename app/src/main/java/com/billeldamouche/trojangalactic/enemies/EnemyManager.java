package com.billeldamouche.trojangalactic.enemies;

import java.util.ArrayList;
import java.util.List;

/**
 * Manager class demonstrating polymorphism by handling all enemy types
 * through the common Enemy interface
 */
public class EnemyManager {
    private List<Enemy> enemies;

    public EnemyManager() {
        enemies = new ArrayList<>();
        initializeEnemies();
    }

    // Initialize all enemy types - demonstrates polymorphism
    private void initializeEnemies() {
        enemies.add(new SurveillanceCamera());
        enemies.add(new PatrolDrone());
        enemies.add(new SecurityGuard());
        enemies.add(new AutomatedTurret());
        enemies.add(new EnvironmentalTrap());
    }

    public List<Enemy> getAllEnemies() {
        return new ArrayList<>(enemies); // Return defensive copy
    }

    // Polymorphic behavior - each enemy type responds differently
    public List<String> getAllThreatAssessments() {
        List<String> assessments = new ArrayList<>();
        for (Enemy enemy : enemies) {
            assessments.add(enemy.getFullThreatAssessment());
        }
        return assessments;
    }

    public Enemy getEnemyByName(String name) {
        for (Enemy enemy : enemies) {
            if (enemy.getName().equals(name)) {
                return enemy;
            }
        }
        return null;
    }

    public List<Enemy> getEnemiesByThreatLevel(int threatLevel) {
        List<Enemy> filtered = new ArrayList<>();
        for (Enemy enemy : enemies) {
            if (enemy.getThreatLevel() == threatLevel) {
                filtered.add(enemy);
            }
        }
        return filtered;
    }
}
