package game;

import java.util.List;

import blind.Blind;
import cards.Card;
import jokers.Joker;
import game.*;
public class ScoreCalculator {

	// utilty class
	private ScoreCalculator() {
	}

	public static long calculateScore(List<Card> played, int handsLeft, int discardsLeft, int money, Blind blind,List<Joker> jokers, GameState state) {

		// find the result of  the played cards.
		HandResult result = HandEvaluator.evaluate(played);
		HandType type = result.getType();

		// Get the base scoring values, including the hand's level.
		double chips = type.getBaseChips();
		double mult = type.getBaseMult();

		//TODO: Maybe change because of bad coupling?: but i cant check it
		if (state != null) {
		    chips = state.chipsFor(type);
		    mult = state.multFor(type);
		}

		// create the scoring context.
		ScoreContext context = new ScoreContext(result, played, chips, mult, handsLeft, discardsLeft, money);
	
		// for jokers that care about num jokers you have
		context.setJokerCount(jokers.size());
		// add the chips from each scoring card.
		for (Card card : result.getScoringCards()) {
			// cards debuffed by a boss blind give no chips.
			if (blind == null || !blind.isDebuffed(card)) {
				context.addChips(card.getChipValue());
			}
			for (Joker joker : jokers) {
				joker.onCardScored(card, context);
			}
		}
		
		for (Joker joker : jokers) {
			joker.onHandScored(context);
		}
		

		return context.finalScore();
	}
}