package game;

import java.util.List;

import blind.Blind;
import cards.Card;
import jokers.Joker;

public final class ScoreCalculator {

	// utilty class
	private ScoreCalculator() {
	}

	public static long calculateScore(List<Card> played, int handsLeft, int discardsLeft, int money, Blind blind,List<Joker> jokers) {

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
			// Cards debuffed by a boss blind give no chips.
			if (blind == null || !blind.isDebuffed(card)) {
				context.addChips(card.getChipValue());
			}
			for (Joker joker : jokers) {
				joker.onCardScored(card, context);
			}
		}

		return context.finalScore();
	}
}