package com.billeldamouche.trojangalactic.tips;

/**
 * Represents a single survival tip with category and content
 */
public class Tip {
    private final TipCategory category;
    private final String title;
    private final String content;
    private final int priority; // 1-5, higher means more important

    // Constructor
    public Tip(TipCategory category, String title, String content, int priority) {
        this.category = category;
        this.title = title;
        this.content = content;
        this.priority = Math.max(1, Math.min(5, priority)); // Ensure valid range
    }

    // Getters
    public TipCategory getCategory() {
        return category;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public int getPriority() {
        return priority;
    }

    public String getPriorityText() {
        // Convert numeric priority to text
        switch (priority) {
            case 5: return "CRITICAL";
            case 4: return "HIGH";
            case 3: return "MEDIUM";
            case 2: return "LOW";
            case 1: return "BASIC";
            default: return "UNKNOWN";
        }
    }
}
