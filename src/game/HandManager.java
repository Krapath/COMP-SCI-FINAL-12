
package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import cards.Card;
import cards.Deck;

public class HandManager {

    private static final int HAND_SIZE = 8;

    private Deck deck;
    private List<Card> hand;

    public HandManager(Deck deck) {

        this.deck = deck;
        hand = new ArrayList<Card>();

    }

    /**
     * Draws cards until the player's hand reaches its maximum size.
     */
    public void drawHand() {

        while (hand.size() < HAND_SIZE) {

            Card card = deck.draw();

            if (card == null) {
                break;
            }

            hand.add(card);

        }

    }

    /**
     * Removes the specified cards and draws replacements.
     */
    public void discardCards(List<Card> cards) {

        for (Card card : cards) {

            if (hand.remove(card)) {
                deck.discard(card);
            }

        }

        drawHand();

    }

    /**
     * Removes played cards and moves them to the discard pile.
     */
    public void playCards(List<Card> cards) {

        for (Card card : cards) {

            if (hand.remove(card)) {
                deck.discard(card);
            }

        }

    }

    public List<Card> getHand() {

        return Collections.unmodifiableList(hand);

    }

    public int getHandSize() {

        return hand.size();

    }

    public boolean isEmpty() {

        return hand.isEmpty();

    }

}
