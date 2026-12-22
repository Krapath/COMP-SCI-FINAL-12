package cards;

import java.util.Comparator;

/**
 * An immutable playing card. Cards are compared by identity, so two separate
 * "Ace of Spades" objects (e.g. after a copy effect) are different cards.
 */
public final class Card {
	/** High rank first, ties broken by suit. */
	public static final Comparator<Card> BY_RANK = new Comparator<Card>() {

	    public int compare(Card a, Card b) {
	        int c = b.rank.getOrder() - a.rank.getOrder();

	        if (c != 0) {
	            return c;
	        } else {
	            return a.suit.compareTo(b.suit);
	        }
	    }
	};

	/** Grouped by suit, high rank first inside each suit. */
	public static final Comparator<Card> BY_SUIT = new Comparator<Card>() {

	    public int compare(Card a, Card b) {
	        int c = a.suit.compareTo(b.suit);

	        if (c != 0) {
	            return c;
	        } else {
	            return b.rank.getOrder() - a.rank.getOrder();
	        }
	    }
	};

	private final Rank rank;
	private final Suit suit;

	public Card(Rank rank, Suit suit) {
		this.rank = rank;
		this.suit = suit;
	}

	public Rank getRank() {
		return rank;
	}

	public Suit getSuit() {
		return suit;
	}

	/** Chips this card adds when it scores. */
	public int getChipValue() {
		return rank.getChips();
	}

	@Override
	public String toString() {
		return rank.getLabel() + suit.getSymbol();
	}
}
