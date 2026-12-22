
import cards.*;

public class DeckTest {

	public static void main(String[] args) {

		Deck deck = new Deck();

		deck.resetForBlind(new java.util.Random());

		System.out.println("Starting deck: " + deck.getDrawPileSize());

		for (int i = 0; i < 8; i++) {

			Card card = deck.draw();

			System.out.println("Drawn: " + card);

		}

		System.out.println("Remaining cards: " + deck.getDrawPileSize());

	}

}
