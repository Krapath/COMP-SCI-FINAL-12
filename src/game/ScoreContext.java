package game;

import cards.Card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Stores the information and scoring values for one played hand. Provides an
 * interface for Jokers and other effects to modify the score.
 */
public class ScoreContext {

	private final List<Card> played;
	private final HandResult hand;

	private final int handsLeft;
	private final int discardsLeft;
	private final int money;

	private double chips;
	private double mult;

	public ScoreContext(HandResult hand, List<Card> played, double baseChips, double baseMult, int handsLeft,
			int discardsLeft, int money) {

		this.hand = hand;
		this.played = new ArrayList<Card>(played);
		this.chips = baseChips;
		this.mult = baseMult;
		this.handsLeft = handsLeft;
		this.discardsLeft = discardsLeft;
		this.money = money;
	}

	public void addChips(double amount) {
		chips += amount;
	}

	public void addMult(double amount) {
		mult += amount;
	}

	public void multiplyMult(double factor) {
		mult *= factor;
	}

	public long finalScore() {
		return (long) Math.floor(chips * mult);
	}


	public HandResult getHand() {
	    return hand;
	}

	public List<Card> getPlayed() {
		return Collections.unmodifiableList(played);
	}

	public int getPlayedCount() {
		return played.size();
	}

	public int getHandsLeft() {
		return handsLeft;
	}

	public int getDiscardsLeft() {
		return discardsLeft;
	}

	public int getMoney() {
		return money;
	}

	public double getChips() {
		return chips;
	}

	public double getMult() {
		return mult;
	}
}