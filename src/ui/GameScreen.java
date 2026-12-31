package ui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import cards.Card;
import game.GameController;
import jokers.Joker;
import assets.*;
import java.awt.*;
import game.*;
public class GameScreen extends JFrame implements ActionListener {

	private GameController controller = new GameController();
	//TODO: eventually change shop to be same window
	private Container gameView;

	private JLabel statusLabel = new JLabel("Welcome! Start a new run.", JLabel.CENTER);
	private JLabel jokerLabel = new JLabel("", JLabel.CENTER);
	private JLabel messageLabel = new JLabel("", JLabel.CENTER);
	private JPanel jokerPanel = new JPanel();
	private JPanel cardPanel = new JPanel(new GridBagLayout());	
	// toggle button for each card in your hand, in the same order.
	private List<JToggleButton> cardButtons = new ArrayList<JToggleButton>();

	// cards in the order they appear on screen.
	private List<Card> shownCards = new ArrayList<Card>();
	private boolean sortBySuit = false;

	private JButton rankButton = makeButton("Sort by Rank");
	private JButton suitButton = makeButton("Sort by Suit");
	private JButton startButton = makeButton("Start Run");
	private JButton playButton = makeButton("Play");
	private JButton discardButton = makeButton("Discard");

	public GameScreen() {
		setTitle("JOKER POKER");
		setSize(1600, 900);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		JPanel topPanel = new JPanel(new BorderLayout());
		topPanel.add(statusLabel, BorderLayout.NORTH);
		topPanel.add(jokerPanel, BorderLayout.CENTER);
		topPanel.add(messageLabel, BorderLayout.SOUTH);
		add(topPanel, BorderLayout.NORTH);

		add(cardPanel, BorderLayout.CENTER);

		JPanel buttonPanel = new JPanel();
		buttonPanel.add(startButton);
		buttonPanel.add(playButton);
		buttonPanel.add(discardButton);
		buttonPanel.add(rankButton);
		buttonPanel.add(suitButton);
		add(buttonPanel, BorderLayout.SOUTH);

		rankButton.addActionListener(this);
		suitButton.addActionListener(this);
		startButton.addActionListener(this);
		playButton.addActionListener(this);
		discardButton.addActionListener(this);

		playButton.setEnabled(false);
		discardButton.setEnabled(false);
	}

	// Runs whenever Start, Play or Discard is clicked.
	public void actionPerformed(ActionEvent event) {
		if (event.getSource() == startButton) {
			controller.startRun();
			startButton.setEnabled(false);
			playButton.setEnabled(true);
			discardButton.setEnabled(true);
			messageLabel.setText("Pick up to 5 cards.");
			updateScreen();

			return;
		}

		if (event.getSource() == rankButton || event.getSource() == suitButton) {
			sortBySuit = event.getSource() == suitButton;

			// Nothing to sort before a run has started.
			if (controller.getCurrentBlind() != null) {
				updateScreen();
			}
			return;
		}

		List<Card> selected = getSelectedCards();

		if (selected.size() < 1 || selected.size() > 5) {
			messageLabel.setText("Select between 1 and 5 cards.");
			return;
		}

		if (event.getSource() == playButton) {
			long score = controller.playCards(selected);
			messageLabel.setText("You scored: " + score);
			checkBlind();
		} else if (controller.getDiscardsRemaining() > 0) {
			controller.discardCards(selected);
			messageLabel.setText("Cards discarded.");
		} else {
			messageLabel.setText("You have no discards left.");
		}

		updateScreen();
	}

	private List<Card> getSelectedCards() {
		List<Card> selected = new ArrayList<Card>();

		for (int i = 0; i < cardButtons.size(); i = i + 1) {
			if (cardButtons.get(i).isSelected()) {
				selected.add(shownCards.get(i));
			}
		}

		return selected;
	}

	private void checkBlind() {
		if (controller.isBlindCleared()) {
			controller.finishBlind();
			Payout payout = controller.finishBlind();

			//@formatter:off
			int moneyBefore = controller.getMoney();

			String message = "Blind beaten!\n\n"
			        + "You had: $" + moneyBefore + "\n\n"
			        + "Blind reward: $" + payout.blindReward + "\n"
			        + "Unused hands: $" + payout.handsBonus + "\n"
			        + "Interest: $" + payout.interest + "\n"
			        + "Total earned: $" + payout.total() + "\n\n"
			        + "You now have $" + controller.getMoney();
			//@formatter:on

			JOptionPane.showMessageDialog(this, message);
			boolean wonGame = controller.advance();

			if (wonGame) {
				endRun("You beat ante 8. You win!");
			} else {
				openShop();
			}
		} else if (controller.isRoundLost()) {
			endRun("Out of hands. Game over.");
		}
	}

	private void endRun(String message) {
		JOptionPane.showMessageDialog(this, message);
		messageLabel.setText(message);
		startButton.setEnabled(true);
		playButton.setEnabled(false);
		discardButton.setEnabled(false);
	}

	private void updateScreen() {
		statusLabel.setText(controller.getGameStatus() + " | Needed: " + controller.getCurrentBlind().getTarget());

		// show jokers
		jokerPanel.removeAll();

		for (Joker joker : controller.getJokers()) {
		    JLabel label = new JLabel(joker.getName(), JLabel.CENTER);
		    label.setIcon(SpriteSheets.getJokerIcon(joker.getName()));
		    label.setVerticalTextPosition(JLabel.BOTTOM);
		    label.setHorizontalTextPosition(JLabel.CENTER);
		    label.setToolTipText(joker.getDescription());
		    jokerPanel.add(label);
		}

		jokerPanel.revalidate();
		jokerPanel.repaint();

		// Remove the old card buttons and make new ones.
		cardPanel.removeAll();
		cardButtons.clear();

		shownCards = new ArrayList<Card>(controller.getHand());
		sortCards(shownCards);

		for (Card card : shownCards) {
			
			JToggleButton button = new JToggleButton();
			button.setToolTipText(card.getRank().name() + " of " + card.getSuit().name());			
			
			
			// Use the picture if it loaded, otherwise show text.
			ImageIcon picture = SpriteSheets.getCardIcon(card);

			if (picture != null) {
			    button.setIcon(picture);
			} else {
			    button.setText(card.toString());
			    button.setFont(new Font("Dialog", Font.BOLD, 24));
			}

			cardButtons.add(button);

			GridBagConstraints spacing = new GridBagConstraints();
			spacing.insets = new Insets(0, 10, 0, 10);
			spacing.weighty = 1;
			spacing.anchor = GridBagConstraints.SOUTH;
			cardPanel.add(button, spacing);
		}
		
		

		cardPanel.revalidate();
		cardPanel.repaint();
		
		
	}

	// Goes through each position and swaps the card that belongs there into it.
	private void sortCards(List<Card> cards) {
		for (int i = 0; i < cards.size(); i = i + 1) {
			for (int j = i + 1; j < cards.size(); j = j + 1) {
				if (comesBefore(cards.get(j), cards.get(i))) {
					Card temporary = cards.get(i);
					cards.set(i, cards.get(j));
					cards.set(j, temporary);
				}
			}
		}
	}

	// check whether the first card be shown to the left of the second
	private boolean comesBefore(Card first, Card second) {
		if (sortBySuit && first.getSuit() != second.getSuit()) {
			return first.getSuit().ordinal() < second.getSuit().ordinal();
		}

		// Higher ranks go on the left.
		return first.getRank().ordinal() > second.getRank().ordinal();
	}
	
	private JButton makeButton(String text) {
	    JButton button = new JButton(text);
	    button.setPreferredSize(new Dimension(160, 50));
	    button.setFont(new Font("Dialog", Font.BOLD, 18));
	    return button;
	}
	
	// for all the shop stuff
	private void openShop() {
	    gameView = getContentPane(); // remember the game screen
	    setContentPane(new ShopScreen(this, controller));
	    revalidate();
	    repaint();
	}

	public void closeShop() {
	    setContentPane(gameView); // bring the game screen back
	    controller.startBlind();
	    updateScreen();
	    revalidate();
	    repaint();
	}
}