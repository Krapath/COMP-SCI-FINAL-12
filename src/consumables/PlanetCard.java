package consumables;

import java.util.List;

import cards.Card;
import game.GameState;

public class PlanetCard extends Consumable {

	private final PlanetType type;

	public PlanetCard(PlanetType type) {
		// Planets need 0 selected cards and cost $3.
		super(type.getPlanetName(), type.getDescription(), 0, 3);
		this.type = type;
	}

	@Override
	public void use(GameState run, List<Card> targets) {
		run.levelUp(type.getHandType());
	}
}