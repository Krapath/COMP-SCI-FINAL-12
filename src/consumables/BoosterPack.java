package consumables;

import consumables.Consumable;
import jokers.Joker;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Booster packs, a stretch goal that is NOT wired into the shop yet. Idea: a
 * pack offers a few items, the player picks one. Add a "Booster" slot to
 * game.Shop and a BoosterScreen in ui to finish it.
 */
public class BoosterPack {
	private final String name;
	private final int cost;
	private final int choices;

	public BoosterPack(String name, int cost, int choices) {
		this.name = name;
		this.cost = cost;
		this.choices = choices;
	}

	public String getName() {
		return name;
	}

	public int getCost() {
		return cost;
	}

	public int getChoices() {
		return choices;
	}

	/** TODO: roll the pack contents (consumables or jokers). */
	public List<Consumable> rollConsumables(Random rng) {
		return new ArrayList<Consumable>();
	}

	/** TODO: roll joker choices for a "Buffoon pack". */
	public List<Joker> rollJokers(Random rng) {
		return new ArrayList<Joker>();
	}
}
