package game;

import java.util.List;

import cards.Card;

public final class ScoreCalculator {

	private ScoreCalculator() {
		throw new AssertionError("Utility class cannot be instantiated.");
	}

	public static long calculateScore(List<Card> played, int handsLeft, int discardsLeft, int money) {

		// Evaluate the played cards.
		HandResult result = HandEvaluator.evaluate(played);
		HandType type = result.getType();

		// Get the base scoring values.
		double chips = type.getBaseChips();
		double mult = type.getBaseMult();

		// Create the scoring context.
		ScoreContext context = new ScoreContext(result, played, chips, mult, handsLeft, discardsLeft, money);

		// Add the Chips from each scoring card.
		for (Card card : result.getScoringCards()) {
			context.addChips(card.getChipValue());
		}

		return context.finalScore();
	}
}