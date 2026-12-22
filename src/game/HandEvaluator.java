
package game;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cards.Card;
import cards.Rank;

public final class HandEvaluator {

	// Prevent instantiation.
	private HandEvaluator() {
		throw new AssertionError("Utility class cannot be instantiated.");
	}

	public static HandEvaluation evaluate(List<Card> cards) {

		if (cards == null || cards.size() < 1 || cards.size() > 5) {
			throw new IllegalArgumentException("A hand must contain between 1 and 5 cards.");
		}

		for (Card card : cards) {
			if (card == null) {
				throw new IllegalArgumentException("A hand cannot contain null cards.");
			}
		}

		Map<Rank, Integer> rankCounts = getRankCounts(cards);

		boolean flush = isFlush(cards);
		boolean straight = isStraight(cards);

		// Royal Flush


		// Straight Flush
		if (flush && straight) {
			return new HandEvaluation(HandType.STRAIGHT_FLUSH, cards);
		}

		// Four of a Kind
		if (hasRankCount(rankCounts, 4)) {
			return new HandEvaluation(HandType.FOUR_OF_A_KIND, getCardsWithCount(cards, rankCounts, 4));
		}

		// Full House
		if (hasRankCount(rankCounts, 3) && hasRankCount(rankCounts, 2)) {
			return new HandEvaluation(HandType.FULL_HOUSE, cards);
		}

		// Flush
		if (flush) {
			return new HandEvaluation(HandType.FLUSH, cards);
		}

		// Straight
		if (straight) {
			return new HandEvaluation(HandType.STRAIGHT, cards);
		}

		// Three of a Kind
		if (hasRankCount(rankCounts, 3)) {
			return new HandEvaluation(HandType.THREE_OF_A_KIND, getCardsWithCount(cards, rankCounts, 3));
		}

		// Two Pair
		if (countPairs(rankCounts) >= 2) {
			return new HandEvaluation(HandType.TWO_PAIR, getCardsWithCount(cards, rankCounts, 2));
		}

		// Pair
		if (countPairs(rankCounts) == 1) {
			return new HandEvaluation(HandType.PAIR, getCardsWithCount(cards, rankCounts, 2));
		}

		// High Card
		return new HandEvaluation(HandType.HIGH_CARD, getHighestCard(cards));
	}

	private static Map<Rank, Integer> getRankCounts(List<Card> cards) {

		Map<Rank, Integer> counts = new HashMap<Rank, Integer>();

		for (Card card : cards) {
			Rank rank = card.getRank();

			if (counts.containsKey(rank)) {
				counts.put(rank, counts.get(rank) + 1);
			} else {
				counts.put(rank, 1);
			}
		}

		return counts;
	}

	private static boolean hasRankCount(Map<Rank, Integer> counts, int amount) {

		return counts.containsValue(amount);
	}

	private static int countPairs(Map<Rank, Integer> counts) {

		int pairs = 0;

		for (int count : counts.values()) {
			if (count == 2) {
				pairs++;
			}
		}

		return pairs;
	}

	private static List<Card> getCardsWithCount(List<Card> cards, Map<Rank, Integer> counts, int amount) {

		List<Card> result = new ArrayList<Card>();

		for (Card card : cards) {
			if (counts.get(card.getRank()) == amount) {
				result.add(card);
			}
		}

		return result;
	}

	private static List<Card> getHighestCard(List<Card> cards) {

		Card highest = cards.get(0);

		for (Card card : cards) {
			if (card.getRank().getOrder() > highest.getRank().getOrder()) {
				highest = card;
			}
		}

		List<Card> result = new ArrayList<Card>();
		result.add(highest);

		return result;
	}

	private static boolean isFlush(List<Card> cards) {

		if (cards.size() != 5) {
			return false;
		}

		for (int i = 1; i < cards.size(); i++) {
			if (cards.get(i).getSuit() != cards.get(0).getSuit()) {
				return false;
			}
		}

		return true;
	}

	private static boolean isStraight(List<Card> cards) {

		if (cards.size() != 5) {
			return false;
		}

		boolean[] values = new boolean[15];

		for (Card card : cards) {
			int value = card.getRank().getOrder();

			// Duplicate ranks cannot form a Straight.
			if (values[value]) {
				return false;
			}

			values[value] = true;
		}

		// Normal Straights: 2-6 through 10-Ace.
		for (int start = 2; start <= 10; start++) {

			boolean consecutive = true;

			for (int value = start; value < start + 5; value++) {
				if (!values[value]) {
					consecutive = false;
					break;
				}
			}

			if (consecutive) {
				return true;
			}
		}

		// Special case: Ace-low Straight (A-2-3-4-5).
		return values[14] && values[2] && values[3] && values[4] && values[5];
	}

	private static boolean isRoyalStraight(List<Card> cards) {

		if (cards.size() != 5) {
			return false;
		}

		boolean[] values = new boolean[15];

		for (Card card : cards) {
			int value = card.getRank().getOrder();

			if (value < 10 || value > 14) {
				return false;
			}

			values[value] = true;
		}

		return values[10] && values[11] && values[12] && values[13] && values[14];
	}
}
