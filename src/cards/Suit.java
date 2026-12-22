package cards;

/** The four card suits. */
public enum Suit {
	SPADES("♠", "Spade"), HEARTS("♥", "Heart"), CLUBS("♣", "Club"), DIAMONDS("♦", "Diamond");

	private final String symbol;
	private final String name;

	Suit(String symbol, String name) {
		this.symbol = symbol;
		this.name = name;
	}

	public String getSymbol() {
		return symbol;
	}

	/** Name such as "heart" (used in joker descriptions). */
	public String getName() {
		return name;
	}

}
