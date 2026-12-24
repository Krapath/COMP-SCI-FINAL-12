package blind;

import cards.Card;

/**
 * Blind a score to reach, a reward, and (for bosses) rules.
 */
public class Blind {
	private final String name;
	private final BlindType type;
	private final long target; // may change to big int
	private final BossEffect effect;

	public Blind(String name, BlindType type, long target, BossEffect effect) {
		this.name = name;
		this.type = type;
		this.target = target;
		this.effect = effect;
	}

	public String getName() {
		return name;
	}

	public BlindType getType() {
		return type;
	}

	/** 
	 * Round score needed to beat the blind. 
	 * */
	public long getTarget() {
		return target;
	}

	// money amount
	public int getReward() {
		return type.getReward();
	}

	/** 
	 * Boss rule or null. 
	 * */
	public BossEffect getEffect() {
		return effect;
	}

	public boolean isDebuffed(Card card) {
		return effect != null && effect.debuffs(card);
	}
}
