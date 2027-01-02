package game;

/** 
 * Anything that the shop is ableto sell is buyable 
 * */
public interface Buyable {
    String getName();

    String getDescription();

    int getCost();
}