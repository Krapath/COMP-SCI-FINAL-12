package jokers;

import cards.Card;
import game.ScoreContext;
import java.util.Random;
/**
 * Base class for every joker. A joker is a set of small hooks the score
 * calculator calls; override only the ones you need. To add a new joker, create
 * a subclass (or an anonymous subclass) and register it in the matching rarity
 * file, nothing else in the game needs to change.
 */
public abstract class Joker implements Buyable {
	private final String name;
	private final String description;
	private final Rarity rarity;
	private final int cost;

	protected Joker(String name, String description, Rarity rarity, int cost) {
		this.name = name;
		this.description = description;
		this.rarity = rarity;
		this.cost = cost;
	}

	/** 
	 * Called once for each scoring card, after the card's own chips were added. 
	 * */
	public void onCardScored(Card card, ScoreContext ctx) {
	}

	/** 
	 * Called once after every scoring card was processed. 
	 * */
	public void onHandScored(ScoreContext ctx) {
	}

	public String getName() {
		return name;
	}

	public String getDescription() {
		return description;
	}

	public Rarity getRarity() {
		return rarity;
	}

	public int getCost() {
		return cost;
	}

	/** Half the buy price, at least $1. */
	public int getSellValue() {
		return Math.max(1, cost / 2);
	}
	
	public boolean isDestroyed(Random random) {
	    return false;
	}
}
