package jokers;

import game.HandEvaluator;
import game.ScoreContext;
import java.util.Random;
import cards.*;

public class CommonJoker extends Joker {

	private JokerType type;

	// CHANGED CODE TO HAVE THE JOKERS STORED ALL IN ONE CLASS BC GENERALLY PRETTY
	// EASY

	public CommonJoker(JokerType type) {
		super(type.getName(), type.getDescription(), Rarity.COMMON, type.getCost());
		this.type = type;
	}

	public void onHandScored(ScoreContext context) {
		switch (type) {
		case JOKER:
			context.addMult(4);
			break;
		case HALF_JOKER:
			if (context.getPlayedCount() <= 3) {
				context.addMult(20);
			}
			break;
		case MYSTIC_SUMMIT:
			if (context.getDiscardsLeft() == 0) {
				context.addMult(15);
			}
			break;
		case GROS_MICHEL:
			context.addMult(15);
			break;
		case ABSTRACT_JOKER:
			context.addMult(context.getJokerCount() * 3);
			break;
		case BANNER:
			context.addChips(30 * context.getDiscardsLeft());
			break;

		// Mult jokers
		case JOLLY_JOKER:
			if (HandEvaluator.containsPair(context.getPlayed())) {
				context.addMult(8);
			}
			break;
		case ZANY_JOKER:
			if (HandEvaluator.containsThreeOfAKind(context.getPlayed())) {
				context.addMult(12);
			}
			break;
		case MAD_JOKER:
			if (HandEvaluator.containsTwoPair(context.getPlayed())) {
				context.addMult(10);
			}
			break;
		case CRAZY_JOKER:
			if (HandEvaluator.containsStraight(context.getPlayed())) {
				context.addMult(12);
			}
			break;
		case DROLL_JOKER:
			if (HandEvaluator.containsFlush(context.getPlayed())) {
				context.addMult(10);
			}
			break;

		// Chips jokers
		case SLY_JOKER:
			if (HandEvaluator.containsPair(context.getPlayed())) {
				context.addChips(50);
			}
			break;
		case WILY_JOKER:
			if (HandEvaluator.containsThreeOfAKind(context.getPlayed())) {
				context.addChips(100);
			}
			break;
		case CLEVER_JOKER:
			if (HandEvaluator.containsTwoPair(context.getPlayed())) {
				context.addChips(80);
			}
			break;
		case DEVIOUS_JOKER:
			if (HandEvaluator.containsStraight(context.getPlayed())) {
				context.addChips(100);
			}
			break;
		case CRAFTY_JOKER:
			if (HandEvaluator.containsFlush(context.getPlayed())) {
				context.addChips(80);
			}
			break;
		default:
			break;
		}
	}

	public void onCardScored(Card card, ScoreContext context) {
		switch (type) {
		case GREEDY_JOKER:
			if (card.getSuit() == Suit.DIAMONDS) {
				context.addMult(3);
			}
			break;
		case LUSTY_JOKER:
			if (card.getSuit() == Suit.HEARTS) {
				context.addMult(3);
			}
			break;
		case WRATHFUL_JOKER:
			if (card.getSuit() == Suit.SPADES) {
				context.addMult(3);
			}
			break;
		case GLUTTONOUS_JOKER:
			if (card.getSuit() == Suit.CLUBS) {
				context.addMult(3);
			}
			break;
		case SCARY_FACE:
			if (card.getRank().isFace()) {
				context.addChips(30);
			}
			break;
		case SMILEY_FACE:
			if (card.getRank().isFace()) {
				context.addMult(5);
			}
			break;
		case EVEN_STEVEN:
			if (card.getRank().isEven()) {
				context.addMult(4);
			}
			break;
		case ODD_TODD:
			if (card.getRank().isOdd()) {
				context.addChips(31);
			}
			break;
		case SCHOLAR:
			if (card.getRank() == Rank.ACE) {
				context.addChips(20);
				context.addMult(4);
			}
			break;
		default:
			break;
		}
	}

	public boolean isDestroyed(Random random) {
		if (type == JokerType.GROS_MICHEL) {
			return random.nextInt(6) == 0; // 1 in 6 chance
		}
		return false;
	}
}