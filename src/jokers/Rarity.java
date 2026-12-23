package jokers;

/** Joker rarity. Weight is the chance to appear in the shop (legendary never does). */
public enum Rarity {
    COMMON("Common", 70),
    UNCOMMON("Uncommon", 25),
    RARE("Rare", 5),
    LEGENDARY("Legendary", 0);

    private final String displayName;
    private final int shopWeight;

    Rarity(String displayName, int shopWeight) {
        this.displayName = displayName;
        this.shopWeight = shopWeight;
    }

    public String getDisplayName() { return displayName; }

    public int getShopWeight() { return shopWeight; }
}
