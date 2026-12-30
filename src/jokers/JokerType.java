package jokers;

public enum JokerType {

	/* 
	 * Common Jokers
	 * */
    JOKER("Joker", "+ 4 mult", 2),
    HALF_JOKER("Half Joker", "+ 20 mult if you play 3 or fewer cards", 5),
    MYSTIC_SUMMIT("Mystic Summit", "+ 15 mult when you have no discards left", 5),
  
    BANNER("Banner","+30 chips for each discard left",5),
    ABSTRACT_JOKER("Abstract Joker","+3 mult for each joker you own",5),
	GROS_MICHEL("Gros Michel", "+ 15 mult, 1/6 chance to be destroyed at the end of round", 5),
    // Mult Jokers
    JOLLY_JOKER("Jolly Joker", "+8 Mult if played hand contains a Pair", 3),
    ZANY_JOKER("Zany Joker", "+12 Mult if played hand contains a Three of a Kind", 4),
    MAD_JOKER("Mad Joker", "+10 Mult if played hand contains a Two Pair", 4),
    CRAZY_JOKER("Crazy Joker", "+12 Mult if played hand contains a Straight", 4),
    DROLL_JOKER("Droll Joker", "+10 Mult if played hand contains a Flush", 4),

    // Chips Jokers
    SLY_JOKER("Sly Joker", "+50 Chips if played hand contains a Pair", 3),
    WILY_JOKER("Wily Joker", "+100 Chips if played hand contains a Three of a Kind", 4),
    CLEVER_JOKER("Clever Joker", "+80 Chips if played hand contains a Two Pair", 4),
    DEVIOUS_JOKER("Devious Joker", "+100 Chips if played hand contains a Straight", 4),
    CRAFTY_JOKER("Crafty Joker", "+80 Chips if played hand contains a Flush", 4),

	
    // Suit Jokers
    GREEDY_JOKER("Greedy Joker", "Played cards with Diamond suit give +3 Mult when scored", 5),
    LUSTY_JOKER("Lusty Joker", "Played cards with Heart suit give +3 Mult when scored", 5),
    WRATHFUL_JOKER("Wrathful Joker", "Played cards with Spade suit give +3 Mult when scored", 5),
    GLUTTONOUS_JOKER("Gluttonous Joker", "Played cards with Club suit give +3 Mult when scored", 5),

    // Rank / Face Jokers
    SCARY_FACE("Scary Face", "Played face cards give +30 Chips when scored", 4),
    SMILEY_FACE("Smiley Face", "Played face cards give +5 Mult when scored", 4),
    EVEN_STEVEN("Even Steven", "Played cards with even rank give +4 Mult when scored", 4),
    ODD_TODD("Odd Todd", "Played cards with odd rank give +31 Chips when scored", 4),
    SCHOLAR("Scholar", "Played Aces give +20 Chips and +4 Mult when scored", 4);

	private String name;
    private String description;
    private int cost;

    JokerType(String name, String description, int cost) {
        this.name = name;
        this.description = description;
        this.cost = cost;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getCost() {
        return cost;
    }
}