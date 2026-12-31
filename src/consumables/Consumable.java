package consumables;

import cards.Card;
import game.*;

import java.util.List;

/**
 * Single-use items (planets, tarots...) extend this class.
 * TODO: Make a buyable interface for Jokers, Consumables, and Booster Packs?
 */
public abstract class Consumable {
    private final String name;
    private final String description;
    private final int targetCount;
    private final int cost;

    public Consumable(String name, String description, int targetCount, int cost) {
        this.name = name;
        this.description = description;
        this.targetCount = targetCount;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getTargetCount() {
        return targetCount;
    }

    public int getCost() {
        return cost;
    }

    /**
     * Checks if the player has selected the right number of cards to use this item.
     * Override in subclasses if a consumable has special rules (e.g., up to 2 cards).
     */
    public boolean canUse(GameState run, List<Card> targets) {
        return targetCount == 0 || (targets != null && targets.size() == targetCount);
    }

    /**
     * Executes the consumable's effect.
     */
    public abstract void use(GameState run, List<Card> targets);
}
