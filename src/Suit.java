

/** The four card suits. */
public enum Suit {
    SPADES("♠", "Spade", false),
    HEARTS("♥", "Heart", true),
    CLUBS("♣", "Club", false),
    DIAMONDS("♦", "Diamond", true);

    private final String symbol;
    private final String singularName;
    private final boolean red;

    Suit(String symbol, String singularName, boolean red) {
        this.symbol = symbol;
        this.singularName = singularName;
        this.red = red;
    }

    public String getSymbol() { return symbol; }

    /** Name such as "Heart" (used in joker descriptions). */
    public String getSingularName() { return singularName; }

    public boolean isRed() { return red; }
}
