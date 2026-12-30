package game;

/**
 * holds the money earned for beating a blind, split into the blind reward, the
 * bonus for unused hands and the interest. GameState will deal with final
 * results allowing them to be separate lets a screen show them one.
 */
public class Payout {

	public final int blindReward;
	public final int handsBonus;
	public final int interest;

	public Payout(int blindReward, int handsBonus, int interest) {
		this.blindReward = blindReward;
		this.handsBonus = handsBonus;
		this.interest = interest;
	}

	public int total() {
		return blindReward + handsBonus + interest;
	}
}