package consumables;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import jokers.CommonJoker;
import jokers.Joker;
import jokers.JokerType;

/** 
 * A pack shows a few items and you pick one. It holds jokers or planets or tarot. 
 * */
public class BoosterPack {

	private final String name;
	private final int cost;
	private final int choices;
	private final PackType type;
	
	public BoosterPack(String name, int cost, int choices, PackType type) {
		this.name = name;
		this.cost = cost;
		this.choices = choices;
		this.type = type;
	}

	public String getName() {
		return name;
	}

	public int getCost() {
		return cost;
	}

	public PackType getType() {
	    return type;
	}

	public boolean isJokerPack() {
	    return type == PackType.BUFFOON;
	}

	public List<Consumable> rollConsumables(Random rng) {
		// Only the first 9 planets. The last 3 are for secret hands.
		List<PlanetType> available = new ArrayList<PlanetType>();

		for (int i = 0; i < 9; i = i + 1) {
			available.add(PlanetType.values()[i]);
		}

		List<Consumable> result = new ArrayList<Consumable>();

		while (result.size() < choices) {
			result.add(new PlanetCard(available.remove(rng.nextInt(available.size()))));
		}

		return result;
	}

	public List<Joker> rollJokers(Random rng, List<Joker> owned) {
	    List<Joker> available = new ArrayList<Joker>();

	    for (JokerType type : JokerType.values()) {
	        Joker joker = new CommonJoker(type);
	        boolean alreadyOwned = false;

	        for (Joker mine : owned) {
	            if (mine.getName().equals(joker.getName())) {
	                alreadyOwned = true;
	            }
	        }

	        if (!alreadyOwned) {
	            available.add(joker);
	        }
	    }

	    List<Joker> result = new ArrayList<Joker>();

	    while (result.size() < choices && available.size() > 0) {
	        result.add(available.remove(rng.nextInt(available.size())));
	    }

	    return result;
	}
}