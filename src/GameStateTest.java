
import game.GameState;
import game.HandManager;

public class GameStateTest {

    public static void main(String[] args) {

        GameState gameState = new GameState();

        // Test 1: Initial state
        test("Run has not started",
                !gameState.isRunStarted());

        test("Initial money is 0",
                gameState.getMoney() == 0);

        test("Initial ante is 1",
                gameState.getAnte() == 1);

        // Test 2: Start run
        gameState.startRun();

        test("Run has started",
                gameState.isRunStarted());

        test("Starting money is 4",
                gameState.getMoney() == 4);

        test("Starting ante is 1",
                gameState.getAnte() == 1);

        test("Starting hands remaining is 4",
                gameState.getHandsRemaining() == 4);

        test("Starting discards remaining is 3",
                gameState.getDiscardsRemaining() == 3);

        // Test 3: Deck initialization
        test("Deck was created",
                gameState.getDeck() != null);

        test("Deck contains 44 cards after initial draw",
                gameState.getDeck().getDrawPileSize() == 44);

        // Test 4: Hand initialization
        HandManager handManager = gameState.getHandManager();

        test("HandManager was created",
                handManager != null);

        test("Initial hand contains 8 cards",
                handManager.getHandSize() == 8);

        System.out.println("\nGameState tests completed.");

    }

    private static void test(String name, boolean passed) {

        if (passed) {

            System.out.println("[PASS] " + name);

        } else {

            System.out.println("[FAIL] " + name);

            throw new AssertionError(name);

        }

    }

}
