package consumables;

import game.HandType;

/** Every planet card and the poker hand it levels up. */
public enum PlanetType {
	//@formatter:off
	PLUTO("Pluto", HandType.HIGH_CARD),
	MERCURY("Mercury", HandType.PAIR),
	URANUS("Uranus", HandType.TWO_PAIR),
	VENUS("Venus", HandType.THREE_OF_A_KIND),
	SATURN("Saturn", HandType.STRAIGHT),
	JUPITER("Jupiter", HandType.FLUSH),
	EARTH("Earth", HandType.FULL_HOUSE),
	MARS("Mars", HandType.FOUR_OF_A_KIND),
	NEPTUNE("Neptune", HandType.STRAIGHT_FLUSH),
	PLANET_X("Planet X", HandType.FIVE_OF_A_KIND),
	CERES("Ceres", HandType.FLUSH_HOUSE),
	ERIS("Eris", HandType.FLUSH_FIVE);
	//@formatter:on

	private final String planetName;
	private final HandType handType;

	PlanetType(String planetName, HandType handType) {
		this.planetName = planetName;
		this.handType = handType;
	}

	public String getPlanetName() {
		return planetName;
	}

	public HandType getHandType() {
		return handType;
	}

	public String getDescription() {
		return "Level up " + handType.getDisplayName() + " (+" + handType.getLevelMult() + " Mult and +"
				+ handType.getLevelChips() + " Chips)";
	}
}