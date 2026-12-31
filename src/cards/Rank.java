package cards;

/** Card ranks with their ordering value and the chips they score. */
public enum Rank {
	// @formatter:off
	TWO(2, "2", 2),
	THREE(3, "3", 3),
	FOUR(4, "4", 4),
	FIVE(5, "5", 5),
	SIX(6, "6", 6),
	SEVEN(7, "7", 7),
	EIGHT(8, "8", 8),
	NINE(9, "9", 9),
	TEN(10, "10", 10),
	JACK(11, "J", 10),
	QUEEN(12, "Q", 10),
	KING(13, "K", 10),
	ACE(14, "A", 11);
	// @formatter:on

	private final int order;
	private final String label;
	private final int chips;

	Rank(int order, String label, int chips) {
		this.order = order;
		this.label = label;
		this.chips = chips;
	}

	/** 2..14, used for sorting and straights. */
	public int getOrder() {
		return order;
	}

	public String getLabel() {
		return label;
	}

	/** Chips this rank adds when it scores. */
	public int getChips() {
		return chips;
	}

	public boolean isFace() {
		return this == JACK || this == QUEEN || this == KING;
	}

	public boolean isEven() {
		return order <= 10 && order % 2 == 0;
	}

	/** Aces count as odd (like the original game). */
	public boolean isOdd() {
		return this == ACE || (order <= 9 && order % 2 == 1);
	}
}
