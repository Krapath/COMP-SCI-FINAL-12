package core;

/**
 * All the random bunch of number in the game here so balance changes can be easily changed
 * 
 */
public final class Constants {
    private Constants() { }

    /** Working title, change it in one place. */
    public static final String TITLE = "JOKER POKER";

    /** The game always draws in this virtual size and is scaled to fit the window. */
    public static final int VIRTUAL_W = 1280;
    public static final int VIRTUAL_H = 720;

    public static final int MAX_ANTE = 8;
    public static final int BLINDS_PER_ANTE = 3;

    public static final int HAND_SIZE = 8;
    public static final int HANDS_PER_BLIND = 4;
    public static final int DISCARDS_PER_BLIND = 3;
    public static final int MAX_SELECTED = 5;

    public static final int JOKER_SLOTS = 5;
    public static final int START_MONEY = 4;

    public static final int SHOP_JOKER_SLOTS = 2;
    public static final int REROLL_BASE_COST = 5;

    /** Interest: $1 per INTEREST_STEP dollars held, capped at INTEREST_CAP. */
    public static final int INTEREST_STEP = 5;
    public static final int INTEREST_CAP = 5;
}
