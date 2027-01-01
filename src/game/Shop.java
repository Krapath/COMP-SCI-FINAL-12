package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import consumables.*;
import jokers.CommonJoker;
import jokers.Joker;
import jokers.JokerType;

/**
 * The shop between blinds: a few joker offers and a reroll. Pure logic, no
 * window code.
 */
public class Shop {

	private static final int JOKER_SLOTS = 2;
	private static final int REROLL_BASE_COST = 5;

	private final GameState gameState;
	private final Random random = new Random();
	private final List<Joker> offers = new ArrayList<Joker>();
	private int rerollCost = REROLL_BASE_COST;

	// null once it has been bought.
	private BoosterPack pack;

	public Shop(GameState gameState) {
		this.gameState = gameState;

		if (random.nextInt(2) == 0) {
			pack = new BoosterPack("Buffoon Pack", 4, 3, PackType.BUFFOON);
		} else {
			pack = new BoosterPack("Celestial Pack", 4, 3, PackType.CELESTIAL);
		}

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

	public BoosterPack getPack() {
		return pack;
	}

	/** Pays for the pack. False if it cannot be bought. */
	public boolean buyPack() {
		if (pack == null || (pack.isJokerPack() && gameState.getJokers().size() >= 5)) {
			return false;
		}

		if (!gameState.spend(pack.getCost())) {
			return false;
		}

		pack = null;
		return true;
	}
}