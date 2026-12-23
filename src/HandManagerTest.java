
import java.util.ArrayList;
import java.util.List;

import cards.Card;
import cards.Deck;
import game.HandManager;
import game.*;

public class HandManagerTest {

    public static void main(String[] args) {

        Deck deck = new Deck();
        deck.resetForBlind(new java.util.Random());

        HandManager manager = new HandManager(deck);

        // Test 1: Draw initial hand
        manager.drawHand();

        test("Initial hand contains 8 cards",
                manager.getHandSize() == 8);

        test("Deck contains 44 cards",
                deck.getDrawPileSize() == 44);

        // Test 2: Discard 3 cards and draw replacements
        List<Card> discarded = new ArrayList<Card>(
                manager.getHand().subList(0, 3));

        manager.discardCards(discarded);

        test("Hand returns to 8 cards after discarding",
                manager.getHandSize() == 8);

        test("Deck contains 41 cards after replacements",
                deck.getDrawPileSize() == 41);

        // Test 3: Discard entire hand
        List<Card> entireHand = new ArrayList<Card>(
                manager.getHand());

        manager.discardCards(entireHand);

        test("Hand returns to 8 cards after discarding entire hand",
                manager.getHandSize() == 8);

        test("Deck contains 33 cards",
                deck.getDrawPileSize() == 33);

        System.out.println("HandManager tests completed.");
        
        
        GameController controller = new GameController();

        controller.startRun();

        System.out.println(
            controller.getGameStatus()
        );

    }

    private static void test(String name, boolean passed) {

        if (passed) {

            System.out.println(name);

        } else {

            System.out.println(name);

            throw new AssertionError(name);

        }

    }

}
