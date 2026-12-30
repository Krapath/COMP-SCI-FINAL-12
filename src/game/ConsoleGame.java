package game;

/**
 * Creating the game from just the console MAYBE MOVE TO MAIN
 */
import java.util.Scanner;
import blind.*;
import cards.*;
import java.util.*;

public class ConsoleGame {

	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);

	System.out.println("Joker Poker");

	boolean playing = true;

	while(playing)
	{

		boolean menu = true;

		while (menu) {

			System.out.println("What would you like to do?");
			System.out.println();
			System.out.println("1. Play");
			System.out.println("2. Quit");

			String menuPrompt = sc.next();

			if (menuPrompt.equals("1")) {

				menu = false;

				System.out.println("Starting game");

				GameController controller = new GameController();
				controller.startRun();

				boolean gameRunning = true;

				while (gameRunning) {

					System.out.println();
					System.out.println("Your hand:");
					System.out.println();

					int cardNumber = 1;

					for (Card c : controller.getHand()) {
						System.out.println(cardNumber + ". " + c);
						cardNumber++;
					}

					System.out.println();
					System.out.println(controller.getGameStatus());
					System.out.println("Current blind: " + controller.getCurrentBlind().getName() + " | Score needed: "
							+ controller.getCurrentBlind().getTarget());

					System.out.println();
					System.out.println("Enter the numbers of the cards you want to play or discard (1-8):");

					String selection = sc.next();
					
					// selected cards are seperated by comma
					String[] selections = selection.split(",");

					List<Card> selectedCards = new ArrayList<Card>();

					boolean validSelection = true;

					for (String s : selections) {
						
						// try catch if not a valid number 

						try {

							int number = Integer.parseInt(s.trim());

							if (number >= 1 && number <= controller.getHand().size()) {

								Card selectedCard = controller.getHand().get(number - 1);

								if (!selectedCards.contains(selectedCard)) {
									selectedCards.add(selectedCard);
								} else {
									validSelection = false;
									System.out.println("You selected the same card twice.");
								}

							} else {
								validSelection = false;
								System.out.println("Invalid card number: " + number);
							}

						} catch (NumberFormatException e) {

							validSelection = false;
							System.out.println("Please enter valid card numbers.");

						}
					}

					if (selectedCards.size() > 5) {
						validSelection = false;
						System.out.println("You can only play up to 5 cards.");
					}

					if (validSelection && !selectedCards.isEmpty()) {
						boolean selected = true;

						while (selected) {

						    System.out.println();
						    System.out.println("What would you like to do?");
						    System.out.println("1. Play");
						    System.out.println("2. Discard");
						    System.out.println("3. Deselect");

						    String playOrDiscard = sc.next();

						    if (playOrDiscard.equals("1")) {

						    	HandResult result = HandEvaluator.evaluate(selectedCards);
						    	System.out.println("You played: " + result.getType().getDisplayName());
						    	
						        long score = controller.playCards(selectedCards);

						        System.out.println("You scored: " + score);

						        selected = false;

						    } else if (playOrDiscard.equals("2")) {

						        if (controller.getDiscardsRemaining() > 0) {
						            controller.discardCards(selectedCards);
						            System.out.println("Cards discarded.");
						        } else {
						            System.out.println("You have no discards left.");
						        }

						        selected = false;

						    } else if (playOrDiscard.equals("3")) {

						        System.out.println("Selection cancelled.");

						        selected = false;

						    } else {

						        System.out.println("Invalid option. Please enter 1, 2, or 3.");

						    }
						}

		

					}

					// Check if the blind was beaten or the run is over.
					if (controller.isBlindCleared()) {

						controller.finishBlind();
						System.out.println("Blind beaten! You now have $" + controller.getMoney());

						boolean wonGame = controller.advance();

						if (wonGame) {
							System.out.println("You beat ante 8. You win!");
							gameRunning = false;
						} else {
							controller.startBlind();
						}

					} else if (controller.isRoundLost()) {

						System.out.println("Out of hands. Game over.");
						gameRunning = false;
					}
				}

			} else if (menuPrompt.equals("2")) {

				menu = false;
				playing = false;

				System.out.println("Closing game");

			} else {

				System.out.println("Invalid. Please enter 1 or 2.");

			}
		}
	}

	sc.close();
}}
