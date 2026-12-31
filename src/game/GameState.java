package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import blind.Blind;
import blind.BlindMaker;
import blind.BlindType;
import cards.Card;
import cards.Deck;
import jokers.*;
import consumables.*;

public class GameState {

	// Run information
	private final long seed;
	private final Random rng;

	private Deck deck;
	private HandManager handManager;

	//TODO:MAPS THE HAND TYPE TO A SPECIFIC LEVEL
	private final Map<HandType, Integer> handLevels = new EnumMap<HandType, Integer>(HandType.class);

	// The jokers the player owns.
	private final List<Joker> jokers = new ArrayList<Joker>();

	// There are three blinds in each ante.
	private final Blind[] anteBlinds = new Blind[3];

	private boolean runStarted;

	private int money;
	private int ante;
	private int blindIndex;

	private int handsRemaining;
	private int discardsRemaining;

	private long score;

	private Blind currentBlind;

	public GameState() {
		this(System.currentTimeMillis());
	}

	public GameState(long seed) {

		this.seed = seed;
		this.rng = new Random(seed);

		this.deck = new Deck();
		this.handManager = new HandManager(deck);

		this.runStarted = false;
		this.money = 0;
		this.ante = 1;
		this.blindIndex = 0;

		this.handsRemaining = 0;
		this.discardsRemaining = 0;

		this.score = 0;
		this.currentBlind = null;

		for (HandType type : HandType.values()) {
			handLevels.put(type, 1);
		}

		buildAnteBlinds();
	}

	// making blinds

	private void buildAnteBlinds() {

		anteBlinds[0] = BlindMaker.create(ante, BlindType.SMALL, rng);

		anteBlinds[1] = BlindMaker.create(ante, BlindType.BIG, rng);

		anteBlinds[2] = BlindMaker.create(ante, BlindType.BOSS, rng);
	}

	// Run and blind management

	public void startRun() {

		runStarted = true;

		money = 4; // Starting money
		ante = 1;
		blindIndex = 0;

		jokers.clear(); // make sure no jokers

		buildAnteBlinds();
		startBlind();
	}

	public void startBlind() {

		currentBlind = anteBlinds[blindIndex];

		handsRemaining = 4;
		discardsRemaining = 3;

		score = 0;

		deck.resetForBlind(rng);

		// make a new hand manager for the new blind.
		handManager = new HandManager(deck);

		// apply the boss effect, if it is a boss blind.
		if (currentBlind.getEffect() != null) {
			currentBlind.getEffect().onBlindStart(this);
		}

		drawToFullHand();
	}

	public void drawToFullHand() {

		handManager.drawHand();
	}

	public boolean isBlindCleared() {

		if (currentBlind == null) {
			return false;
		}

		return score >= currentBlind.getTarget();
	}

	public boolean isRoundLost() {

		return handsRemaining <= 0 && !isBlindCleared();
	}

	public Payout finishBlind() {

		Random random = new Random();
		for (int i = jokers.size() - 1; i >= 0; i = i - 1) {
			if (jokers.get(i).isDestroyed(random)) {
				jokers.remove(i);
			}
		}

		int interest = Math.min(5, money / 5);

		Payout payout = new Payout(currentBlind.getReward(), handsRemaining, interest);

		money += payout.total();

		return payout;
	}

	// Each time 3 blinds (small, big, and boss, are played, ante progresses)
	public boolean advance() {

	    // stop progression once ante  15 is done
	    if (ante >= 15 && blindIndex >= 2) {
	        System.out.println("MAX BLIND AND ANTE REACHED, CANNOT PROGRESS.");
	        return false;
	    }

	    blindIndex++;

	    if (blindIndex > 2) {

	        blindIndex = 0;
	        ante++;

	        buildAnteBlinds();
	    }

	    // The player has beaten the standard final ante.
	    if (ante > 8) {
	        return true;
	    }

	    return false;
	}

	// playing cards, discarding, checking valid selection, etc

	public long playHand(List<Card> selected) {

		if (handsRemaining <= 0) {
			throw new IllegalStateException("No hands left.");
		}

		validateSelection(selected);

		long handScore = ScoreCalculator.calculateScore(selected, handsRemaining - 1, discardsRemaining, money, currentBlind, jokers, this);

		handsRemaining--;

		score += handScore;

		handManager.playCards(selected);

		return handScore;
	}

	public void discard(List<Card> selected) {

		if (discardsRemaining <= 0) {
			throw new IllegalStateException("No discards left.");
		}

		validateSelection(selected);

		discardsRemaining--;

		handManager.discardCards(selected);
	}

	private void validateSelection(List<Card> selected) {

		if (selected == null || selected.isEmpty() || selected.size() > 5) {

			throw new IllegalArgumentException("You must select between 1 and 5 cards.");
		}

		List<Card> availableCards = new ArrayList<Card>(handManager.getHand());

		for (Card card : selected) {

			if (!availableCards.remove(card)) {
				throw new IllegalArgumentException("Selected card is not in your hand.");
			}
		}
	}

	// money stuff

	public void addMoney(int amount) {

		money += amount;
	}

	public boolean spend(int amount) {

		if (amount < 0 || money < amount) {
			return false;
		}

		money -= amount;

		return true;
	}

	public boolean buyJoker(Joker joker) {
	    if (jokers.size() >= 5) {
	        return false;
	    }
	    if (!spend(joker.getCost())) {
	        return false;
	    }
	    jokers.add(joker);
	    return true;
	}

	public List<Joker> getJokers() {
	    return jokers;
	}

	//TODO: Hand levels for planet cards in the future 

	public int getHandLevel(HandType type) {

		return handLevels.get(type);
	}

	public void levelUp(HandType type) {

		handLevels.put(type, handLevels.get(type) + 1);
	}

	public int chipsFor(HandType type) {

		return type.getBaseChips() + (getHandLevel(type) - 1) * type.getLevelChips();
	}

	public int multFor(HandType type) {

		return type.getBaseMult() + (getHandLevel(type) - 1) * type.getLevelMult();
	}

	/*
	 * for future reference when seed is added public long getSeed() { return seed;
	 * }
	 * Get the random number generator that uses the seed(not sure if thats how works)
	 * public Random getRng() { return rng; }
	 */

	public Deck getDeck() {
		return deck;
	}

	public HandManager getHandManager() {
		return handManager;
	}

	public List<Card> getHand() {
		return handManager.getHand();
	}

	public int getAnte() {
		return ante;
	}

	public int getBlindIndex() {
		return blindIndex;
	}

	public Blind getBlindAt(int index) {
		return anteBlinds[index];
	}

	public Blind getCurrentBlind() {
		return currentBlind;
	}

	public int getMoney() {
		return money;
	}

	public int getHandsRemaining() {
		return handsRemaining;
	}

	public void setHandsLeft(int amount) {
		handsRemaining = amount;
	}

	public int getDiscardsRemaining() {
		return discardsRemaining;
	}

	public void setDiscardsLeft(int amount) {
		discardsRemaining = amount;
	}

	public long getScore() {
		return score;
	}

	public boolean isRunStarted() {
		return runStarted;
	}
	
	private final List<Consumable> consumables = new ArrayList<Consumable>();

	public List<Consumable> getConsumables() {
	    return consumables;
	}

	public boolean addConsumable(Consumable card) {
	    if (consumables.size() >= 2) {
	        return false;
	    }
	    consumables.add(card);
	    return true;
	}

	public void useConsumable(int index, List<Card> targets) {
	    Consumable card = consumables.get(index);

	    if (card.canUse(this, targets)) {
	        card.use(this, targets);
	        consumables.remove(index);
	    }
	}

}