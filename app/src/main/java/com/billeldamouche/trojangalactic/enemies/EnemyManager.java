package com.billeldamouche.trojangalactic.enemies;

import java.util.ArrayList;
import java.util.List;

/**
 * Manager class demonstrating polymorphism by handling all enemy types
 * through the common Enemy interface
 */
public class EnemyManager {
    private final List<Enemy> enemies;

    // Constructor
    public EnemyManager() {
        enemies = new ArrayList<>();
        initializeEnemies();
    }

    // Initialize all enemy types - (polymorphism)
    private void initializeEnemies() {
        enemies.add(new SurveillanceCamera());
        enemies.add(new PatrolDrone());
        enemies.add(new SecurityGuard());
        enemies.add(new AutomatedTurret());
        enemies.add(new EnvironmentalTrap());
    }

    // Get all enemies
    public List<Enemy> getAllEnemies() {
        return new ArrayList<>(enemies);
    }

    // Each enemy type responds differently - (Polymorphism)
    public List<String> getAllThreatAssessments() {
        List<String> assessments = new ArrayList<>();
        for (Enemy enemy : enemies) {
            assessments.add(enemy.getFullThreatAssessment());
        }
        return assessments;
    }

    // Find enemy by name
    public Enemy getEnemyByName(String name) {
        for (Enemy enemy : enemies) {
            if (enemy.getName().equals(name)) {
                return enemy;
            }
        }
        return null;
    }

    // Filter enemies by threat level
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
