package blind;

import cards.Card;
import game.GameState;

/**
 * A special rule attached to a boss blind. Override only the hooks you need.
 */
public abstract class BossEffect {
	private final String name;
	private final String description;
	private double baseMultiplier = 1.0; // multiplier for the multiplier

	protected BossEffect(String name, String description) {
		this.name = name;
		this.description = description;
	}

	/** Debuffed cards score no chips and trigger no jokers. */
	public boolean debuffs(Card card) {
		return false;
	}

	// Called after hands/discards were reset and before the first draw, to be
	// overloaded
	public void onBlindStart(GameState run) {
	}

	public String getName() {
		return name;
	}

	/** Markup text, see jokers.Joker for the tag list. */
	public String getDescription() {
		return description;
	}

	/** Multiplier applied to the ante's base score requirement. */

	public void setBaseMultiplier(double multiplier) {
		baseMultiplier = multiplier;
	}

	public double getBaseMultiplier() {
		return baseMultiplier;
	}

}
