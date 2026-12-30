package game;

import cards.Card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * stores the information and scoring values for one played hand. 
 * basically place for for Jokers and other effects to modify the score.
 */
public class ScoreContext {

	// the initial stuff provided for scoring should NEVER change
	// TODO: UNLESS WE add enhancements that can change stuff
	private final List<Card> played;
	private final HandResult hand;

	private final int handsLeft;
	private final int discardsLeft;
	private final int money;
	private int jokerCount;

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
	
	public void setJokerCount(int jokerCount) {
	    this.jokerCount = jokerCount;
	}

	public int getJokerCount() {
	    return jokerCount;
	}
}