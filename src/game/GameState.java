
package game;

import java.util.Random;

import cards.Deck;

/**
 * Heart of the entire game, holds basically the entire process of changing stuff
 */
public class GameState {

    private boolean runStarted;

    private int money;
    private int ante;
    private int handsRemaining;
    private int discardsRemaining;

    private Deck deck;
    private HandManager handManager;

    public GameState() {

        runStarted = false;

        money = 0;
        ante = 1;
        handsRemaining = 0;
        discardsRemaining = 0;

        deck = null;
        handManager = null;

    }

    public void startRun() {

        runStarted = true;

        money = 4;
        ante = 1;
        handsRemaining = 4;
        discardsRemaining = 3;

        // Create and shuffle a new deck
        deck = new Deck();
        deck.resetForBlind(new Random());

        // Create the player's hand
        handManager = new HandManager(deck);

        // Draw the initial 8 cards
        handManager.drawHand();

    }

    public boolean isRunStarted() {
        return runStarted;
    }

    public int getMoney() {
        return money;
    }

    public int getAnte() {
        return ante;
    }

    public int getHandsRemaining() {
        return handsRemaining;
    }

    public int getDiscardsRemaining() {
        return discardsRemaining;
    }

    public Deck getDeck() {
        return deck;
    }

    public HandManager getHandManager() {
        return handManager;
    }

}
