package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import jokers.CommonJoker;
import jokers.Joker;
import jokers.JokerType;

/**
 * The shop between blinds: a few joker offers and a reroll. Pure logic, no
 * window code.
 */
public class Shop {

	public static final int PACK_COST = 4;

	private static final int JOKER_SLOTS = 2;
	private static final int PACK_SIZE = 3;
	private static final int REROLL_BASE_COST = 5;

	private final GameState gameState;
	private final Random random = new Random();
	private final List<Joker> offers = new ArrayList<Joker>();
	private int rerollCost = REROLL_BASE_COST;

	public Shop(GameState gameState) {
		this.gameState = gameState;
		restock();
	}

	// Fills the shop with jokers that you do not already own.
	private void restock() {
		offers.clear();
		offers.addAll(randomJokers(JOKER_SLOTS));
	}

	// Picks different jokers that you do not own.
	private List<Joker> randomJokers(int amount) {
		List<Joker> available = new ArrayList<Joker>();

		for (JokerType type : JokerType.values()) {
			Joker joker = new CommonJoker(type);

			if (!isOwned(joker)) {
				available.add(joker);
			}
		}

		List<Joker> picked = new ArrayList<Joker>();

		while (picked.size() < amount && available.size() > 0) {
			// Removing it from the list stops the same joker showing twice.
			int index = random.nextInt(available.size());
			picked.add(available.remove(index));
		}

		return picked;
	}

	/** Pays for a pack and returns its jokers. Empty if it cannot be bought. */
	public List<Joker> buyPack() {
		List<Joker> choices = randomJokers(PACK_SIZE);

		if (gameState.getJokers().size() >= 5 || choices.isEmpty() || !gameState.spend(PACK_COST)) {
			return new ArrayList<Joker>();
		}

		return choices;
	}

	/** Adds the joker chosen from a pack. It is free because the pack was paid for. */
	public void takeFromPack(Joker joker) {
		gameState.getJokers().add(joker);
	}

	private boolean isOwned(Joker joker) {
		for (Joker owned : gameState.getJokers()) {
			if (owned.getName().equals(joker.getName())) {
				return true;
			}
		}

		return false;
	}

	/**
	 * Pays the reroll cost (which then goes up by $1) and replaces the offers.
	 */
	public boolean reroll() {
		if (!gameState.spend(rerollCost)) {
			return false;
		}

		rerollCost = rerollCost + 1;
		restock();
		return true;
	}

	/**
	 * Buys the offer at the index if the player has money and a free slot.
	 */
	public boolean buy(int index) {
		if (index < 0 || index >= offers.size()) {
			return false;
		}

		if (!gameState.buyJoker(offers.get(index))) {
			return false;
		}

		offers.remove(index);
		return true;
	}

	public List<Joker> getOffers() {
		return Collections.unmodifiableList(offers);
	}

	public int getRerollCost() {
		return rerollCost;
	}
}