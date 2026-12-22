
import java.util.Arrays;
import java.util.List;

import cards.Card;
import cards.Rank;
import cards.Suit;

import game.HandEvaluation;
import game.HandEvaluator;
import game.HandType;
import game.ScoreCalculator;

public class HandEvaluatorTest {

	public static void main(String[] args) {



		testHand("Straight Flush", HandType.STRAIGHT_FLUSH, new Card(Rank.FIVE, Suit.SPADES),
				new Card(Rank.SIX, Suit.SPADES), new Card(Rank.SEVEN, Suit.SPADES), new Card(Rank.EIGHT, Suit.SPADES),
				new Card(Rank.NINE, Suit.SPADES));

		testHand("Four of a Kind", HandType.FOUR_OF_A_KIND, new Card(Rank.EIGHT, Suit.HEARTS),
				new Card(Rank.EIGHT, Suit.DIAMONDS), new Card(Rank.EIGHT, Suit.CLUBS),
				new Card(Rank.EIGHT, Suit.SPADES), new Card(Rank.KING, Suit.HEARTS));

		testHand("Full House", HandType.FULL_HOUSE, new Card(Rank.THREE, Suit.HEARTS),
				new Card(Rank.THREE, Suit.DIAMONDS), new Card(Rank.THREE, Suit.CLUBS), new Card(Rank.NINE, Suit.HEARTS),
				new Card(Rank.NINE, Suit.SPADES));

		testHand("Flush", HandType.FLUSH, new Card(Rank.TWO, Suit.HEARTS), new Card(Rank.FIVE, Suit.HEARTS),
				new Card(Rank.EIGHT, Suit.HEARTS), new Card(Rank.JACK, Suit.HEARTS), new Card(Rank.KING, Suit.HEARTS));

		testHand("Straight", HandType.STRAIGHT, new Card(Rank.FOUR, Suit.HEARTS), new Card(Rank.FIVE, Suit.SPADES),
				new Card(Rank.SIX, Suit.DIAMONDS), new Card(Rank.SEVEN, Suit.CLUBS), new Card(Rank.EIGHT, Suit.HEARTS));

		testHand("Three of a Kind", HandType.THREE_OF_A_KIND, new Card(Rank.SEVEN, Suit.HEARTS),
				new Card(Rank.SEVEN, Suit.DIAMONDS), new Card(Rank.SEVEN, Suit.CLUBS), new Card(Rank.KING, Suit.SPADES),
				new Card(Rank.TWO, Suit.HEARTS));

		testHand("Two Pair", HandType.TWO_PAIR, new Card(Rank.FOUR, Suit.HEARTS), new Card(Rank.FOUR, Suit.SPADES),
				new Card(Rank.JACK, Suit.HEARTS), new Card(Rank.JACK, Suit.CLUBS), new Card(Rank.EIGHT, Suit.DIAMONDS));

		testHand("Pair", HandType.PAIR, new Card(Rank.NINE, Suit.HEARTS), new Card(Rank.NINE, Suit.CLUBS),
				new Card(Rank.ACE, Suit.DIAMONDS), new Card(Rank.FIVE, Suit.SPADES), new Card(Rank.THREE, Suit.CLUBS));

		testHand("High Card", HandType.HIGH_CARD, new Card(Rank.ACE, Suit.SPADES), new Card(Rank.TEN, Suit.HEARTS),
				new Card(Rank.SEVEN, Suit.CLUBS), new Card(Rank.FOUR, Suit.DIAMONDS), new Card(Rank.TWO, Suit.HEARTS));

		// Special Straight test: Ace-low.
		testHand("Ace-low Straight", HandType.STRAIGHT, new Card(Rank.ACE, Suit.HEARTS), new Card(Rank.TWO, Suit.CLUBS),
				new Card(Rank.THREE, Suit.DIAMONDS), new Card(Rank.FOUR, Suit.SPADES),
				new Card(Rank.FIVE, Suit.HEARTS));

		testHand("Ace-High Straight", HandType.STRAIGHT, new Card(Rank.ACE, Suit.HEARTS),
				new Card(Rank.KING, Suit.CLUBS), new Card(Rank.QUEEN, Suit.DIAMONDS), new Card(Rank.JACK, Suit.SPADES),
				new Card(Rank.TEN, Suit.HEARTS));

		testHand("Ace-High Straight", HandType.STRAIGHT, new Card(Rank.TWO, Suit.HEARTS),
				new Card(Rank.KING, Suit.CLUBS), new Card(Rank.QUEEN, Suit.DIAMONDS), new Card(Rank.JACK, Suit.SPADES),
				new Card(Rank.TEN, Suit.HEARTS));

		testHand("Straight Flush", HandType.STRAIGHT_FLUSH, new Card(Rank.NINE, Suit.SPADES),
				new Card(Rank.EIGHT, Suit.SPADES), new Card(Rank.SEVEN, Suit.SPADES), new Card(Rank.SIX, Suit.SPADES),
				new Card(Rank.FIVE, Suit.SPADES));

	}

	private static void testHand(String name, HandType expected, Card... cards) {

	    List<Card> hand = Arrays.asList(cards);

	    HandEvaluation result = HandEvaluator.evaluate(hand);

	    if (result.getType() != expected) {
	        throw new IllegalStateException(
	                name + " failed! Expected " + expected
	                + " but received " + result.getType());
	    }

	    System.out.println(name + ": PASSED");
	    System.out.println("  Detected: " + result.getType());
	    System.out.println("  Scoring cards: " + result.getScoringCards());

	    // Automatically test score calculation.
	    int score = ScoreCalculator.calculateScore(hand);

	    System.out.println(" Score: " + score);
	    System.out.println();
	}
	
	private static void testScore(String name, int expectedMult,
	        int expectedChips, Card... cards) {

	    List<Card> hand = Arrays.asList(cards);

	    HandEvaluation result = HandEvaluator.evaluate(hand);

	    int expectedScore = (expectedChips + getScoringCardChips(result)) * expectedMult;

	    int actualScore = ScoreCalculator.calculateScore(hand);

	    if (actualScore != expectedScore) {
	        throw new IllegalStateException(
	                name + " score failed! Expected " + expectedScore
	                + " but received " + actualScore);
	    }

	    System.out.println(name + " Score: PASSED");
	    System.out.println("  Base Chips: " + expectedChips);
	    System.out.println("  Base Mult: " + expectedMult);
	    System.out.println("  Expected Score: " + expectedScore);
	    System.out.println("  Actual Score: " + actualScore);
	    System.out.println();
	}

	private static int getScoringCardChips(HandEvaluation result) {

	    int chips = 0;

	    for (Card card : result.getScoringCards()) {
	        chips += card.getChipValue();
	    }

	    return chips;
	}
}
