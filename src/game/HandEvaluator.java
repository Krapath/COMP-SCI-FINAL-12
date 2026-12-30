
package game;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cards.Card;
import cards.Rank;
/**
 * Examines cards and determines the poker hand. 
 * UTILITY CLASS LIKE MATH.RANDOM
 */
public class HandEvaluator {

	// prevent instantiation.
	private HandEvaluator() {
	}

	public static HandResult evaluate(List<Card> cards) {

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
		boolean fullHouse = isFullHouse(rankCounts);

		// Five of a Kind
		if (hasRankCount(rankCounts, 5) && flush) {
			return new HandResult(HandType.FLUSH_FIVE, getCardsWithCount(cards, rankCounts, 5));
		}

		// Flush House
		if (fullHouse && flush) {
			return new HandResult(HandType.FLUSH_HOUSE, cards);
		}

		// Five of a Kind
		if (hasRankCount(rankCounts, 5)) {
			return new HandResult(HandType.FIVE_OF_A_KIND, getCardsWithCount(cards, rankCounts, 5));
		}

		// Straight Flush

		if (flush && straight) {
			return new HandResult(HandType.STRAIGHT_FLUSH, cards);
		}

		// Four of a Kind
		if (hasRankCount(rankCounts, 4)) {
			return new HandResult(HandType.FOUR_OF_A_KIND, getCardsWithCount(cards, rankCounts, 4));
		}

		// Full House
		if (fullHouse) {
			return new HandResult(HandType.FULL_HOUSE, cards);
		}

		// Flush
		if (flush) {
			return new HandResult(HandType.FLUSH, cards);
		}

		// Straight
		if (straight) {
			return new HandResult(HandType.STRAIGHT, cards);
		}

		// Three of a Kind
		if (hasRankCount(rankCounts, 3)) {
			return new HandResult(HandType.THREE_OF_A_KIND, getCardsWithCount(cards, rankCounts, 3));
		}

		// Two Pair
		if (countPairs(rankCounts) >= 2) {
			return new HandResult(HandType.TWO_PAIR, getCardsWithCount(cards, rankCounts, 2));
		}

		// Pair
		if (countPairs(rankCounts) == 1) {
			return new HandResult(HandType.PAIR, getCardsWithCount(cards, rankCounts, 2));
		}

		// High Card
		return new HandResult(HandType.HIGH_CARD, getHighestCard(cards));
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

	/**
	 * 
	 * @param cards  the played cards, ordered from left to right
	 * @param counts map from each rank to how many times it appears in cards
	 * @param amount the exact rank frequency to match
	 * @return a new list of matching cards in the left to right order for scoring, etc
	 */
	private static List<Card> getCardsWithCount(List<Card> cards, Map<Rank, Integer> counts, int amount) {

		List<Card> result = new ArrayList<Card>();

		for (Card card : cards) {
			if (counts.get(card.getRank()) == amount) {
				result.add(card);
			}
		}

		return result;
	}

	/**
	 * 
	 * @param cards finds the highest rank card, important for high card priority
	 * @return
	 */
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

	/**
	 * 
	 * @param rankCounts checks the number a rank count appears, using helper method
	 * @return
	 */
	private static boolean isFullHouse(Map<Rank, Integer> rankCounts) {
		return hasRankCount(rankCounts, 3) && hasRankCount(rankCounts, 2);
	}

	/**
	 * checks whether the played cards form 5 cards all sharing the same suit).
	 * @param cards
	 * @return
	 */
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

			// duplicate ranks will never form a Straight.
			if (values[value]) {
				return false;
			}

			values[value] = true;
		}

		// normal straights 2-6 through 10-ace.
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

		// special case for ace-low Straight (A-2-3-4-5).
		return values[14] && values[2] && values[3] && values[4] && values[5];
	}

	
	public static boolean containsFlush(List<Card> cards) {
	    return isFlush(cards);
	}

	public static boolean containsStraight(List<Card> cards) {
	    return isStraight(cards);
	}

	public static boolean containsPair(List<Card> cards) {
	    return countRanksWithAtLeast(cards, 2) >= 1;
	}

	public static boolean containsTwoPair(List<Card> cards) {
	    return countRanksWithAtLeast(cards, 2) >= 2;
	}

	public static boolean containsThreeOfAKind(List<Card> cards) {
	    return countRanksWithAtLeast(cards, 3) >= 1;
	}

	private static int countRanksWithAtLeast(List<Card> cards, int amount) {
	    int total = 0;

	    for (int count : getRankCounts(cards).values()) {
	        if (count >= amount) {
	            total = total + 1;
	        }
	    }

	    return total;
	}

}
