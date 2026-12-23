
import game.GameController;

public class GameControllerTest {

    public static void main(String[] args) {

        GameController controller = new GameController();

        // Test 1: Initial status
        test("Initial status is correct",
                controller.getGameStatus().equals("No active run."));

        // Test 2: Start run
        controller.startRun();

        test("Run starts successfully",
                !controller.getGameStatus().equals("No active run."));

        test("Status displays correct ante",
                controller.getGameStatus().contains("Ante: 1"));

        test("Status displays correct money",
                controller.getGameStatus().contains("Money: $4"));

        test("Status displays correct hands",
                controller.getGameStatus().contains("Hands: 4"));

        test("Status displays correct discards",
                controller.getGameStatus().contains("Discards: 3"));

        System.out.println("\nGameController tests completed.");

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
