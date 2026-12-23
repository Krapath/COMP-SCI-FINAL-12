
import java.util.Arrays;
import java.util.List;

import cards.Card;
import cards.Rank;
import cards.Suit;

import game.HandResult;
import game.HandEvaluator;
import game.HandType;
import game.ScoreCalculator;

public class HandEvaluatorTest {

    public static void main(String[] args) {

        // Standard poker hands.
        testHand("High Card", HandType.HIGH_CARD,
                new Card(Rank.ACE, Suit.SPADES),
                new Card(Rank.TEN, Suit.HEARTS),
                new Card(Rank.SEVEN, Suit.CLUBS),
                new Card(Rank.FOUR, Suit.DIAMONDS),
                new Card(Rank.TWO, Suit.HEARTS));

        testHand("Pair", HandType.PAIR,
                new Card(Rank.NINE, Suit.HEARTS),
                new Card(Rank.NINE, Suit.CLUBS),
                new Card(Rank.ACE, Suit.DIAMONDS),
                new Card(Rank.FIVE, Suit.SPADES),
                new Card(Rank.THREE, Suit.CLUBS));

        testHand("Two Pair", HandType.TWO_PAIR,
                new Card(Rank.FOUR, Suit.HEARTS),
                new Card(Rank.FOUR, Suit.SPADES),
                new Card(Rank.JACK, Suit.HEARTS),
                new Card(Rank.JACK, Suit.CLUBS),
                new Card(Rank.EIGHT, Suit.DIAMONDS));

        testHand("Three of a Kind", HandType.THREE_OF_A_KIND,
                new Card(Rank.SEVEN, Suit.HEARTS),
                new Card(Rank.SEVEN, Suit.DIAMONDS),
                new Card(Rank.SEVEN, Suit.CLUBS),
                new Card(Rank.KING, Suit.SPADES),
                new Card(Rank.TWO, Suit.HEARTS));

        testHand("Straight", HandType.STRAIGHT,
                new Card(Rank.FOUR, Suit.HEARTS),
                new Card(Rank.FIVE, Suit.SPADES),
                new Card(Rank.SIX, Suit.DIAMONDS),
                new Card(Rank.SEVEN, Suit.CLUBS),
                new Card(Rank.EIGHT, Suit.HEARTS));

        testHand("Flush", HandType.FLUSH,
                new Card(Rank.TWO, Suit.HEARTS),
                new Card(Rank.FIVE, Suit.HEARTS),
                new Card(Rank.EIGHT, Suit.HEARTS),
                new Card(Rank.JACK, Suit.HEARTS),
                new Card(Rank.KING, Suit.HEARTS));

        testHand("Full House", HandType.FULL_HOUSE,
                new Card(Rank.THREE, Suit.HEARTS),
                new Card(Rank.THREE, Suit.DIAMONDS),
                new Card(Rank.THREE, Suit.CLUBS),
                new Card(Rank.NINE, Suit.HEARTS),
                new Card(Rank.NINE, Suit.SPADES));

        testHand("Four of a Kind", HandType.FOUR_OF_A_KIND,
                new Card(Rank.EIGHT, Suit.HEARTS),
                new Card(Rank.EIGHT, Suit.DIAMONDS),
                new Card(Rank.EIGHT, Suit.CLUBS),
                new Card(Rank.EIGHT, Suit.SPADES),
                new Card(Rank.KING, Suit.HEARTS));

        // Special poker hands.
        testHand("Five of a Kind", HandType.FIVE_OF_A_KIND,
                new Card(Rank.SEVEN, Suit.SPADES),
                new Card(Rank.SEVEN, Suit.HEARTS),
                new Card(Rank.SEVEN, Suit.DIAMONDS),
                new Card(Rank.SEVEN, Suit.CLUBS),
                new Card(Rank.SEVEN, Suit.SPADES));

        testHand("Flush House", HandType.FLUSH_HOUSE,
                new Card(Rank.NINE, Suit.SPADES),
                new Card(Rank.NINE, Suit.SPADES),
                new Card(Rank.SEVEN, Suit.SPADES),
                new Card(Rank.SEVEN, Suit.SPADES),
                new Card(Rank.SEVEN, Suit.SPADES));

        testHand("Straight Flush", HandType.STRAIGHT_FLUSH,
                new Card(Rank.NINE, Suit.SPADES),
                new Card(Rank.EIGHT, Suit.SPADES),
                new Card(Rank.SEVEN, Suit.SPADES),
                new Card(Rank.SIX, Suit.SPADES),
                new Card(Rank.FIVE, Suit.SPADES));

        testHand("Royal Flush", HandType.STRAIGHT_FLUSH,
                new Card(Rank.TEN, Suit.HEARTS),
                new Card(Rank.JACK, Suit.HEARTS),
                new Card(Rank.QUEEN, Suit.HEARTS),
                new Card(Rank.KING, Suit.HEARTS),
                new Card(Rank.ACE, Suit.HEARTS));

        testHand("Flush Five", HandType.FLUSH_FIVE,
                new Card(Rank.SEVEN, Suit.SPADES),
                new Card(Rank.SEVEN, Suit.SPADES),
                new Card(Rank.SEVEN, Suit.SPADES),
                new Card(Rank.SEVEN, Suit.SPADES),
                new Card(Rank.SEVEN, Suit.SPADES));

        // Ace-low and Ace-high straights.
        testHand("Ace-low Straight", HandType.STRAIGHT,
                new Card(Rank.ACE, Suit.HEARTS),
                new Card(Rank.TWO, Suit.CLUBS),
                new Card(Rank.THREE, Suit.DIAMONDS),
                new Card(Rank.FOUR, Suit.SPADES),
                new Card(Rank.FIVE, Suit.HEARTS));

        testHand("Ace-high Straight", HandType.STRAIGHT,
                new Card(Rank.ACE, Suit.HEARTS),
                new Card(Rank.KING, Suit.CLUBS),
                new Card(Rank.QUEEN, Suit.DIAMONDS),
                new Card(Rank.JACK, Suit.SPADES),
                new Card(Rank.TEN, Suit.HEARTS));

    }

    private static void testHand(String name, HandType expected, Card... cards) {

        List<Card> hand = Arrays.asList(cards);

        HandResult result = HandEvaluator.evaluate(hand);

        if (result.getType() != expected) {
            throw new IllegalStateException(
                    name + " failed! Expected " + expected
                    + " but received " + result.getType());
        }

        System.out.println(name + ": PASSED");
        System.out.println("  Detected: " + result.getType());
        System.out.println("  Scoring cards: " + result.getScoringCards());

        long score = ScoreCalculator.calculateScore(hand, 4, 3, 0);

        System.out.println("  Score: " + score);
        System.out.println();
    }
}
