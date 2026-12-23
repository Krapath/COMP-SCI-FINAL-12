package game;

/**
 * Poker hands in increasing strength. Each has base chips/mult and the amount
 * those grow per level (planet cards will level hands up later).
 */
public enum HandType {
	HIGH_CARD("High Card", 5, 1, 10, 1),
	PAIR("Pair", 10, 2, 15, 1),
	TWO_PAIR("Two Pair", 20, 2, 20, 1),
	THREE_OF_A_KIND("Three of a Kind", 30, 3, 20, 2),
	STRAIGHT("Straight", 30, 4, 30, 3),
	FLUSH("Flush", 35, 4, 15, 2),
	FULL_HOUSE("Full House", 40, 4, 25, 2),
	FOUR_OF_A_KIND("Four of a Kind", 60, 7, 30, 3),
	FIVE_OF_A_KIND("Five of a Kind", 120, 12, 35, 3),
	FLUSH_HOUSE("Flush House", 140, 14, 40, 4),
	STRAIGHT_FLUSH("Straight Flush", 100, 8, 40, 4),
	FLUSH_FIVE("Flush Five", 160, 16, 50, 3);

	private final String displayName;
	private final int baseChips;
	private final int baseMult;
	private final int levelChips;
	private final int levelMult;

	HandType(String displayName, int baseChips, int baseMult, int levelChips, int levelMult) {
		this.displayName = displayName;
		this.baseChips = baseChips;
		this.baseMult = baseMult;
		this.levelChips = levelChips;
		this.levelMult = levelMult;
	}

	public String getDisplayName() {
		return displayName;
	}

	public int getBaseChips() {
		return baseChips;
	}

	public int getBaseMult() {
		return baseMult;
	}

	public int getLevelChips() {
		return levelChips;
	}

	public int getLevelMult() {
		return levelMult;
	}
}
