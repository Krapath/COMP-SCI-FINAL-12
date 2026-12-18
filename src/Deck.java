

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/**
 * The run's deck. {@code fullDeck} is the permanent collection (consumables
 * can add or remove cards later); the draw and discard piles are rebuilt at
 * the start of every blind.
 */
public class Deck {
    private final List<Card> fullDeck = new ArrayList<Card>();
    private final Deque<Card> drawPile = new ArrayDeque<Card>();
    private final List<Card> discardPile = new ArrayList<Card>();

    /** Creates a standard 52 card deck. */
    public Deck() {
        for (Suit s : Suit.values()) {
            for (Rank r : Rank.values()) {
                fullDeck.add(new Card(r, s));
            }
        }
    }

    /** Shuffles every card back into the draw pile. */
    public void resetForBlind(Random rng) {
        List<Card> shuffled = new ArrayList<Card>(fullDeck);
        Collections.shuffle(shuffled, rng);
        drawPile.clear();
        drawPile.addAll(shuffled);
        discardPile.clear();
    }

    /** Draws the top card, or null when the pile is empty. */
    public Card draw() { return drawPile.poll(); }

    public void discard(Card card) { discardPile.add(card); }

    public int getDrawPileSize() { return drawPile.size(); }

    public int getFullDeckSize() { return fullDeck.size(); }

    public void addCard(Card card) { fullDeck.add(card); }

    public void removeCard(Card card) { fullDeck.remove(card); }
}
