package com.billeldamouche.trojangalactic.tips;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Manager class for organizing and providing survival tips by category
 */
public class TipManager {
    private final List<Tip> allTips;

    // Constructor
    public TipManager() {
        allTips = new ArrayList<>();
        initializeTips();
    }

    // Initialize all tips
    private void initializeTips() {
        // STEALTH Tips
        allTips.add(new Tip(TipCategory.STEALTH, "Shadow Movement",
            "Stay in shadows and avoid well-lit areas. Light sources reveal your position to cameras and guards.", 5));

        allTips.add(new Tip(TipCategory.STEALTH, "Sound Management",
            "Walk slowly to reduce footstep noise. Running will alert nearby patrol drones and guards.", 4));

        allTips.add(new Tip(TipCategory.STEALTH, "Line of Sight",
            "Always check enemy patrol patterns before moving. Wait for the right moment to advance.", 5));

        allTips.add(new Tip(TipCategory.STEALTH, "Cover Usage",
            "Use walls, crates, and equipment as cover. Never cross open spaces when enemies are watching.", 4));

        // PUZZLE Tips
        allTips.add(new Tip(TipCategory.PUZZLE, "Terminal Access",
            "Look for hidden terminals to disable security systems. They're often behind maintenance panels.", 4));

        allTips.add(new Tip(TipCategory.PUZZLE, "Power Management",
            "Cutting power to sections can disable cameras and lights, but may also alert security.", 3));

        allTips.add(new Tip(TipCategory.PUZZLE, "Environmental Clues",
            "Pay attention to wall markings, computer screens, and abandoned notes for puzzle solutions.", 3));

        allTips.add(new Tip(TipCategory.PUZZLE, "System Overrides",
            "Some security systems have manual overrides. Look for emergency switches and bypass panels.", 4));

        // MOVEMENT Tips
        allTips.add(new Tip(TipCategory.MOVEMENT, "Route Planning",
            "Always plan multiple escape routes before entering a new area. Memorize exit locations.", 5));

        allTips.add(new Tip(TipCategory.MOVEMENT, "Ventilation Systems",
            "Air vents and maintenance shafts provide alternative routes but may have their own dangers.", 3));

        allTips.add(new Tip(TipCategory.MOVEMENT, "Emergency Exits",
            "Emergency exits are usually less guarded but may trigger alarms when used.", 3));

        allTips.add(new Tip(TipCategory.MOVEMENT, "Patience is Key",
            "Don't rush. Hasty movement leads to detection. Wait for the perfect opportunity.", 5));

        // TIMING Tips
        allTips.add(new Tip(TipCategory.TIMING, "Patrol Patterns",
            "Study guard and drone patrol patterns. They follow predictable routes with timing gaps.", 4));

        allTips.add(new Tip(TipCategory.TIMING, "Camera Sweeps",
            "Security cameras sweep in predictable arcs. Time your movement between sweep cycles.", 4));

        allTips.add(new Tip(TipCategory.TIMING, "System Delays",
            "After disabling a system, you have limited time before backup systems activate.", 5));

        // OBSERVATION Tips
        allTips.add(new Tip(TipCategory.OBSERVATION, "Threat Assessment",
            "Learn to quickly identify different enemy types and their detection capabilities.", 4));

        allTips.add(new Tip(TipCategory.OBSERVATION, "Environmental Hazards",
            "Watch for laser grids, pressure plates, and other environmental traps marked by subtle visual cues.", 5));

        allTips.add(new Tip(TipCategory.OBSERVATION, "Escape Indicators",
            "Look for blinking lights, open doors, or other indicators that suggest safe passage routes.", 3));
    }

    // Getters
    public List<Tip> getAllTips() {
        return new ArrayList<>(allTips);
    }

    public List<Tip> getTipsByCategory(TipCategory category) {
        return allTips.stream()
                .filter(tip -> tip.getCategory() == category)
                .collect(Collectors.toList());
    }

    public List<TipCategory> getAllCategories() {
        return Arrays.asList(TipCategory.values());
    }

    public List<Tip> getHighPriorityTips() {
        return allTips.stream()
                .filter(tip -> tip.getPriority() >= 4)
                .collect(Collectors.toList());
    }
}
