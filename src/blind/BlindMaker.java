package blind;

import cards.Card;
import cards.Suit;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Builds blinds with the ante scaling table and a pool of boss effects. */
public final class BlindMaker {
	/**
	 * Base score requirement of each ante (index 0 = ante 1). use long because big
	 * numbers
	 */
	private static final long[] ANTE_BASE = { 300L, // Ante 1
			800L, // Ante 2
			2000L, // Ante 3
			5000L, // Ante 4
			11000L, // Ante 5
			20000L, // Ante 6
			35000L, // Ante 7
			50000L, // Ante 8
			110_000L, // Ante 9
			560_000L, // Ante 10
			7_200_000L, // Ante 11
			300_000_000L, // Ante 12
			47_000_000_000L, // Ante 13
			29_000_000_000_000L, // Ante 14 (2.9e13)
			77_000_000_000_000_000L // Ante 15 (7.7e16)
	};

	private BlindMaker() {
	}
	/**
	 * creates  a blind based on the ante and blind type.
	 *
	 * @param ante the current ante number
	 * @param type the type of blind to create
	 * @param rng the random number generator used (TODO: maybe switch to seed) 
	 * @return the created blind
	 */
	public static Blind create(int ante, BlindType type, Random rng) {
		long target = (long) (ANTE_BASE[ante - 1] * type.getTargetMultiplier());
		if (type == BlindType.BOSS) {
			List<BossEffect> pool = bossPool();
			BossEffect effect = pool.get(rng.nextInt(pool.size()));
			// Some bosses (The Wall) make the target bigger.
			target = (long) (target * effect.getBaseMultiplier());
			return new Blind(effect.getName(), type, target, effect);
		}
		return new Blind(type.getDisplayName(), type, target, null);
	}

	private static List<BossEffect> bossPool() {

		/**
		 * since bosses are fairly simple, use anonymous classes rather than a bunch of
		 * separate classes
		 */
		List<BossEffect> pool = new ArrayList<BossEffect>();
		pool.add(suitBoss("The Club", Suit.CLUBS));
		pool.add(suitBoss("The Goad", Suit.SPADES));
		pool.add(suitBoss("The Window", Suit.DIAMONDS));
		pool.add(suitBoss("The Head", Suit.HEARTS));

		pool.add(new BossEffect("The Wall", "Extra large blind") {
			{
				setBaseMultiplier(2.0);
			}
		});
		/*
		 * pool.add(new BossEffect("The Needle", "Play only 1 hand") {
		 * 
		 * @Override public void onBlindStart(RunState run) { run.setHandsLeft(1); }
		 * 
		 * { setBaseMultiplier(0.5); } }); pool.add(new BossEffect("The Water",
		 * "Start with 0 discards") {
		 * 
		 * @Override public void onBlindStart(RunState run) { run.setDiscardsLeft(0); }
		 * });
		 */
		return pool;
	}

	private static BossEffect suitBoss(String name, final Suit suit) {
		return new BossEffect(name, "All " + suit.getName() + " cards are debuffed") {
			@Override 
			public boolean debuffs(Card card) {
				return card.getSuit() == suit;
			}
		};
	}
}
