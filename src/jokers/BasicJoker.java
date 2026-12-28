package jokers;

import game.ScoreContext;

/**
 * The FIRST JOKER FINALLY,  adds 4 mult to every hand you play.
 */
public class BasicJoker extends Joker {

	public BasicJoker() {
		super("Joker", "Adds 4 mult", Rarity.COMMON, 2);
	}

	public void onHandScored(ScoreContext context) {
		context.addMult(4);
	}
}