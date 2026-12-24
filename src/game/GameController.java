
package game;

import java.util.ArrayList;
import java.util.List;

import cards.Card;

public class GameController {

	private GameState gameState;

	public GameController() {

		gameState = new GameState();

	}

	public void startRun() {

		gameState.startRun();

	}

	/**
	 * Plays selected cards and returns the resulting score.
	 */
	public long playCards(List<Card> cards) {

		if (!gameState.isRunStarted()) {
			throw new IllegalStateException("No active run.");
		}

		if (cards == null || cards.isEmpty() || cards.size() > 5) {
			throw new IllegalArgumentException("You must select between 1 and 5 cards.");
		}

		if (gameState.getHandsRemaining() <= 0) {
			throw new IllegalStateException("No hands remaining.");
		}

		// Check that every selected card belongs to the player's hand.
		List<Card> availableCards = new ArrayList<Card>(gameState.getHandManager().getHand());

		for (Card card : cards) {

			if (!availableCards.remove(card)) {
				throw new IllegalArgumentException("Selected card is not in your hand.");
			}

		}

		// Calculate the score before removing the cards.
		long score = ScoreCalculator.calculateScore(cards, gameState.getHandsRemaining() - 1,
				gameState.getDiscardsRemaining(), gameState.getMoney());

		// Remove played cards and draw replacements.
		gameState.getHandManager().playCards(cards);

		// Consume one hand.
		gameState.useHand();

		return score;

	}

	public void discardCards(List<Card> cards) {

	    if (!gameState.isRunStarted()) {
	        throw new IllegalStateException("No active run.");
	    }

	    if (cards == null || cards.isEmpty() || cards.size() > 5) {
	        throw new IllegalArgumentException("You must select between 1 and 5 cards.");
	    }

	    if (gameState.getDiscardsRemaining() <= 0) {
	        throw new IllegalStateException("No discards remaining.");
	    }

	    // Check that every selected card belongs to the player's hand.
	    List<Card> availableCards = new ArrayList<Card>(
	            gameState.getHandManager().getHand());

	    for (Card card : cards) {
	        if (!availableCards.remove(card)) {
	            throw new IllegalArgumentException("Selected card is not in your hand.");
	        }
	    }

	    // Remove discarded cards and draw replacements.
	    gameState.getHandManager().discardCards(cards);

	    // Consume one discard.
	    gameState.useDiscard();
	}
	
	
	public List<Card> getHand() {

		return gameState.getHandManager().getHand();

	}

	public String getGameStatus() {

		if (!gameState.isRunStarted()) {
			return "No active run.";
		}

		return "Ante: " + gameState.getAnte() + " | Money: $" + gameState.getMoney() + " | Hands: "
				+ gameState.getHandsRemaining() + " | Discards1: " + gameState.getDiscardsRemaining();

	}

}
