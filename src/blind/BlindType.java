package blind;

/**
 * Three blinds for every ante.
 */
public enum BlindType {
	SMALL("Small Blind", 1.0, 3), BIG("Big Blind", 1.5, 4), BOSS("Boss Blind", 2.0, 5);

	private final String displayName;
	private final double targetMultiplier;
	private final int reward;

	BlindType(String displayName, double targetMultiplier, int reward) {
		this.displayName = displayName;
		this.targetMultiplier = targetMultiplier;
		this.reward = reward;
	}

	public String getDisplayName() {
		return displayName;
	}

	/**
	 * Multiplies the ante's base score requirement.
	 */
	public double getTargetMultiplier() {
		return targetMultiplier;
	}

	/**
	 * Dollars paid for beating this blind.
	 */
	public int getReward() {
		return reward;
	}
}
