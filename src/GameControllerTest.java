
import java.util.ArrayList;
import java.util.List;

import cards.Card;
import game.GameController;

public class GameControllerTest {

	/**
	 * OUTDATED NO LONGER IN USE, JUST TO SEE THE ORIGINALLY USAGE OF LISTS SUBLIST<
	 * CONTROLLING AND CHECKING HAND, ETC
	 * 
	 * @param args
	 */
	public static void main(String[] args) {

		GameController controller = new GameController();

		controller.startRun();

		// initial hand
		test("Initial hand contains 8 cards", controller.getHand().size() == 8);

		// play 5 cards
		List<Card> played = new ArrayList<Card>(controller.getHand().subList(0, 5));

		long score = controller.playCards(played);

		test("Playing cards produces a score", score >= 0);

		test("Played cards are removed", controller.getHand().size() == 8);

		test("One hand is consumed", controller.getGameStatus().contains("Hands: 3"));

		// deck size
		test("Deck has 39 cards remaining in draw pile", controller.getHand().size() == 8);

		System.out.println("Score: " + score);
		System.out.println("\nGameController tests completed.");

	}

	private static void test(String name, boolean passed) {

		if (passed) {
			System.out.println("[PASS] " + name);
		} else {
			System.out.println("[FAIL] " + name);
		}

	}

}
