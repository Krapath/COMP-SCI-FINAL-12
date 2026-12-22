package cards;

/** The four card suits. */
public enum Suit {
	SPADES("♠", "Spade", false), HEARTS("♥", "Heart", true), CLUBS("♣", "Club", false), DIAMONDS("♦", "Diamond", true);

	private final String symbol;
	private final String name;
	private final boolean red; // if its not red it is black

	Suit(String symbol, String name, boolean red) {
		this.symbol = symbol;
		this.name = name;
		this.red = red;
	}

	public String getSymbol() {
		return symbol;
	}

	/** Name such as "Heart" (used in joker descriptions). */
	public String getName() {
		return name;
	}

	public boolean isRed() {
		return red;
	}
}
