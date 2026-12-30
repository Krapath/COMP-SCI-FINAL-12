
package game;

import java.util.List;

import cards.Card;
import blind.Blind;
import jokers.Joker;
public class GameController {

	private GameState gameState;

	public GameController() {
		gameState = new GameState();
	}

	// run management

	public void startRun() {

		gameState.startRun();
	}

	// playing cards

	public long playCards(List<Card> cards) {

		if (!gameState.isRunStarted()) {
			throw new IllegalStateException("No active run.");
		}

		return gameState.playHand(cards);
	}

	// discarding cards

	public void discardCards(List<Card> cards) {

		if (!gameState.isRunStarted()) {
			throw new IllegalStateException("No active run.");
		}

		gameState.discard(cards);
	}

	// blind progression

	public void startBlind() {

		if (!gameState.isRunStarted()) {
			throw new IllegalStateException("No active run.");
		}

		gameState.startBlind();
	}

	public boolean advance() {

		if (!gameState.isRunStarted()) {
			throw new IllegalStateException("No active run.");
		}

		return gameState.advance();
	}

	public boolean isBlindCleared() {

		return gameState.isBlindCleared();
	}

	public boolean isRoundLost() {

		return gameState.isRoundLost();
	}

	public Payout finishBlind() {
	    return gameState.finishBlind();
	}

	// player info, important

	public List<Card> getHand() {

		return gameState.getHand();
	}

	public String getGameStatus() {

		if (!gameState.isRunStarted()) {
			return "No active run.";
		}

		return "Ante: " + gameState.getAnte() + " | Blind: " + gameState.getBlindIndex() + " | Money: $"
				+ gameState.getMoney() + " | Hands: " + gameState.getHandsRemaining() + " | Discards: "
				+ gameState.getDiscardsRemaining() + " | Score: " + gameState.getScore();
	}

	public Blind getCurrentBlind() {

		return gameState.getCurrentBlind();
	}

	public int getMoney() {

		return gameState.getMoney();
	}

	public int getAnte() {

		return gameState.getAnte();
	}

	public int getHandsRemaining() {

		return gameState.getHandsRemaining();
	}

	public int getDiscardsRemaining() {

		return gameState.getDiscardsRemaining();
	}

	public long getScore() {

		return gameState.getScore();
	}

	public GameState getGameState() {

		return gameState;
	}
	
	public boolean buyJoker(Joker joker) {
	    return gameState.buyJoker(joker);
	}

	public List<Joker> getJokers() {
	    return gameState.getJokers();
	}
}
