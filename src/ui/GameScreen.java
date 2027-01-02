package ui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.border.*;

import cards.Card;
import consumables.Consumable;
import game.*;
import assets.*;
import jokers.Joker;

public class GameScreen extends JFrame implements ActionListener {

	private static final Color TABLE_COLOR = new Color(55, 110, 85);
	private static final Color SIDEBAR_COLOR = new Color(45, 55, 60);
	private static final Color RED_OUTLINE = new Color(254, 95, 85);

	private GameController controller = new GameController();
	private JPanel table;
	private JPanel handArea;
	private ShopScreen shopScreen;
	private PayoutScreen payoutScreen;

	// Left sidebar
	private JLabel blindLabel = makeLabel();
	private JLabel scoreLabel = makeLabel();
	private JLabel messageLabel = makeLabel();
	private JLabel handsLabel = makeLabel();
	private JLabel discardsLabel = makeLabel();
	private JLabel moneyLabel = makeLabel();
	private JLabel anteLabel = makeLabel();

	// Table
	private JPanel jokerPanel = makeTablePanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
	private JPanel consumablePanel = makeTablePanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
	private JPanel cardPanel = new JPanel(new GridBagLayout()) {
	    @Override
	    public boolean isOptimizedDrawingEnabled() {
	        return false;
	    }
	};
	private JLabel deckLabel = makeLabel();

	private List<JToggleButton> cardButtons = new ArrayList<JToggleButton>();
	private List<JButton> consumableButtons = new ArrayList<JButton>();
	private List<Card> shownCards = new ArrayList<Card>();
	private boolean sortBySuit = false;

	private JButton startButton = makeButton("Start Run");
	private JButton playButton = makeButton("Play Hand");
	private JButton rankButton = makeButton("Sort by Rank");
	private JButton suitButton = makeButton("Sort by Suit");
	private JButton discardButton = makeButton("Discard");

	public GameScreen() {
		setTitle("JOKER POKER");
		setSize(1600, 900);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		add(makeSidebar(), BorderLayout.WEST);
		add(makeTable(), BorderLayout.CENTER);

		startButton.addActionListener(this);
		playButton.addActionListener(this);
		rankButton.addActionListener(this);
		suitButton.addActionListener(this);
		discardButton.addActionListener(this);

		playButton.setEnabled(false);
		discardButton.setEnabled(false);
		messageLabel.setText("Start a new run.");
	}

	private JPanel makeSidebar() {
		JPanel sidebar = new JPanel(new GridLayout(8, 1, 0, 10));
		sidebar.setBackground(SIDEBAR_COLOR);

		MatteBorder outer = new MatteBorder(0, 20, 0, 20, TABLE_COLOR);
		EmptyBorder gap = new EmptyBorder(0, 15, 15, 15);
		MatteBorder outline = new MatteBorder(0, 5, 0, 5, RED_OUTLINE);

		CompoundBorder inner = BorderFactory.createCompoundBorder(outline, gap);
		sidebar.setBorder(BorderFactory.createCompoundBorder(outer, inner));
		sidebar.setPreferredSize(new Dimension(400, 0));

		sidebar.add(blindLabel);
		sidebar.add(scoreLabel);
		sidebar.add(messageLabel);
		sidebar.add(handsLabel);
		sidebar.add(discardsLabel);
		sidebar.add(moneyLabel);
		sidebar.add(anteLabel);
		sidebar.add(startButton);
		return sidebar;
	}

	private JPanel makeTable() {
		cardPanel.setBackground(TABLE_COLOR);

		// Jokers on the left, consumables on the right.
		
		JPanel topRow = makeTablePanel(new BorderLayout());
		topRow.add(jokerPanel, BorderLayout.CENTER);
		topRow.add(consumablePanel, BorderLayout.EAST);
		topRow.setPreferredSize(new Dimension(0, 220));

		JPanel buttonRow = makeTablePanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
		buttonRow.add(playButton);
		buttonRow.add(rankButton);
		buttonRow.add(suitButton);
		buttonRow.add(discardButton);

		JPanel bottom = makeTablePanel(new BorderLayout());
		bottom.add(buttonRow, BorderLayout.CENTER);

		// Your hand and its buttons. The shop replaces this part.
		handArea = makeTablePanel(new BorderLayout());

		JPanel cardsAndButtons = makeTablePanel(new BorderLayout());
		cardsAndButtons.add(cardPanel, BorderLayout.CENTER);
		cardsAndButtons.add(bottom, BorderLayout.SOUTH);
		handArea.add(cardsAndButtons, BorderLayout.CENTER);

		// The deck has its own column so it can reach the bottom.
		deckLabel.setVerticalTextPosition(JLabel.BOTTOM);
		deckLabel.setHorizontalTextPosition(JLabel.CENTER);
		deckLabel.setVerticalAlignment(JLabel.BOTTOM);
		deckLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
		handArea.add(deckLabel, BorderLayout.EAST);

		table = makeTablePanel(new BorderLayout());
		table.add(topRow, BorderLayout.NORTH);
		table.add(handArea, BorderLayout.CENTER);
		return table;
	}

	public void actionPerformed(ActionEvent event) {
		// Clicking a card in your hand lifts it or puts it back down.
		int clicked = cardButtons.indexOf(event.getSource());

		if (clicked >= 0) {
			JToggleButton button = cardButtons.get(clicked);
			GridBagLayout layout = (GridBagLayout) cardPanel.getLayout();
			layout.setConstraints(button, liftCard(button.isSelected(), clicked));
			cardPanel.revalidate();
			cardPanel.repaint();
			return;
		}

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

			if (controller.getCurrentBlind() != null) {
				updateScreen();
			}
			return;
		}

		// Clicking a consumable asks whether to use it.
		int cardIndex = consumableButtons.indexOf(event.getSource());

		if (cardIndex >= 0) {
			Consumable card = controller.getGameState().getConsumables().get(cardIndex);
			String[] actions = { "Use", "Keep" };

			int action = JOptionPane.showOptionDialog(this, card.getName() + ": " + card.getDescription(), "Consumable",
					JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, actions, actions[1]);

			if (action == 0) {
				controller.getGameState().useConsumable(cardIndex, getSelectedCards());
				updateScreen();
			}
			return;
		}

		List<Card> selected = getSelectedCards();

		if (selected.size() < 1 || selected.size() > 5) {
			messageLabel.setText("Select 1 to 5 cards.");
			return;
		}

		if (event.getSource() == playButton) {
			long score = controller.playCards(selected);
			messageLabel.setText("You scored " + score);
			checkBlind();
		} else if (controller.getDiscardsRemaining() > 0) {
			controller.discardCards(selected);
			messageLabel.setText("Cards discarded.");
		} else {
			messageLabel.setText("No discards left.");
		}

		updateScreen();

		// The last hand may have opened the shop.
		if (shopScreen != null && shopScreen.getParent() != null) {
			blindLabel.setText("SHOP");
		}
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
	        Payout payout = controller.finishBlind();
	        GameState state = controller.getGameState();

	        // The boss of ante 15 is the last blind there is.
	        if (state.getAnte() == 15 && state.getBlindIndex() == 2) {
	            endRun("You beat ante 15. There are no more blinds!");
	            return;
	        }

	        controller.advance();

	        // Only true right after beating the ante 8 boss.
	        if (state.getAnte() == 9 && state.getBlindIndex() == 0) {
	            JOptionPane.showMessageDialog(this, "You beat ante 8! Endless mode begins.");
	        }

	        openPayout(payout);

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
		updateSidebar();
		updateJokers();
		updateConsumables();
		updateHand();
		revalidate();
		repaint();
	}

	private void updateSidebar() {
		GameState state = controller.getGameState();

		// @formatter:off

		// <html> and <br> allow a label use two lines.
		blindLabel.setText(
			"<html><center>"
			+ controller.getCurrentBlind().getName()
			+ "<br>Score at least "
			+ controller.getCurrentBlind().getTarget()
			+ "</center></html>"
		);

		scoreLabel.setText(   "Round score: " + state.getScore());
		handsLabel.setText(   "Hands: "       + controller.getHandsRemaining());
		discardsLabel.setText("Discards: "    + controller.getDiscardsRemaining());
		moneyLabel.setText(   "$"             + controller.getMoney());
		anteLabel.setText(    "Ante: "        + state.getAnte() + "/8");
		deckLabel.setText(    "Deck: "        + state.getDeck().getDrawPileSize());
		deckLabel.setIcon(SpriteSheets.getBackIcon());

		// @formatter:on
	}

	private void updateJokers() {
		jokerPanel.removeAll();

		for (Joker joker : controller.getJokers()) {
			JLabel label = makeLabel();
			ImageIcon picture = SpriteSheets.getJokerIcon(joker.getName());

			if (picture != null) {
				label.setIcon(picture);
			} else {
				label.setText(joker.getName());
			}

			label.setToolTipText(joker.getName() + ": " + joker.getDescription());
			jokerPanel.add(label);
		}
	}

	private void updateConsumables() {
		consumablePanel.removeAll();
		consumableButtons.clear();

		for (Consumable card : controller.getGameState().getConsumables()) {
			JButton button = new JButton();
			ImageIcon picture = SpriteSheets.getPlanetIcon(card.getName());

			if (picture != null) {
				button.setIcon(picture);
			} else {
				button.setText(card.getName());
			}

			button.setToolTipText("Click to use. " + card.getDescription());
			hideBackground(button);
			button.addActionListener(this);
			consumableButtons.add(button);
			consumablePanel.add(button);
		}
	}

	private void updateHand() {
		cardPanel.removeAll();
		cardButtons.clear();

		shownCards = new ArrayList<Card>(controller.getHand());
		sortCards(shownCards);

		for (Card card : shownCards) {
			JToggleButton button = new JToggleButton();
			button.setToolTipText(card.getRank().name() + " of " + card.getSuit().name());
			hideBackground(button);
			
			
			// TODO: MAKE THE CARDS ANGLED???
			ImageIcon picture = SpriteSheets.getCardIcon(card);			
			if (picture != null) {
				button.setIcon(picture);
			} else {
				button.setText(card.toString());
				button.setFont(new Font("Dialog", Font.BOLD, 24));
			}

			cardButtons.add(button);

			int position = cardButtons. size() - 1;
			button.setBorder(BorderFactory.createEmptyBorder());
			button.addActionListener(this);
			cardPanel.add(button, liftCard(false, position), 0);
		}
	}

	// A selected card gets more space below it, which lifts it up.
	private GridBagConstraints liftCard(boolean selected, int position) {
	    int bottomSpace = 10;

	    if (selected) {
	        bottomSpace = 40;
	    }

	    GridBagConstraints spacing = new GridBagConstraints();
	    spacing.gridx = position; // 0 is the far left
	    spacing.insets = new Insets(0, -15, bottomSpace, -15);
	    spacing.weighty = 1;
	    spacing.anchor = GridBagConstraints.SOUTH;
	    return spacing;
	}

	// Leaves only the picture showing.
	private void hideBackground(AbstractButton button) {
		button.setContentAreaFilled(false);
		button.setBorderPainted(false);
		button.setFocusPainted(false);
	}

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

	private boolean comesBefore(Card first, Card second) {
		if (sortBySuit && first.getSuit() != second.getSuit()) {
			return first.getSuit().ordinal() < second.getSuit().ordinal();
		}

		return first.getRank().ordinal() > second.getRank().ordinal();
	}

	private JButton makeButton(String text) {
		JButton button = new JButton(text);
		button.setPreferredSize(new Dimension(160, 50));
		button.setFont(new Font("Dialog", Font.BOLD, 18));
		return button;
	}

	private JLabel makeLabel() {
		JLabel label = new JLabel("", JLabel.CENTER);
		label.setForeground(Color.WHITE);
		label.setFont(new Font("Dialog", Font.BOLD, 20));
		return label;
	}

	private JPanel makeTablePanel(LayoutManager layout) {
		JPanel panel = new JPanel(layout);
		panel.setBackground(TABLE_COLOR);
		return panel;
	}


	private void openShop() {
		shopScreen = new ShopScreen(this, controller);
		table.remove(handArea);
		table.add(shopScreen, BorderLayout.CENTER);
		blindLabel.setText("SHOP");
		refreshInfo();
	}

	public void closeShop() {
		table.remove(shopScreen);
		table.add(handArea, BorderLayout.CENTER);
		controller.startBlind();
		updateScreen();
	}

	// Updates money, jokers and cards while you are in the shop.
	public void refreshInfo() {
		moneyLabel.setText("$" + controller.getMoney());
		updateJokers();
		updateConsumables();
		revalidate();
		repaint();
	}

	public JPanel getJokerPanel() {
		return jokerPanel;
	}
	
	public void closePayout() {
	    table.remove(payoutScreen);
	    openShop();
	}
	
	private void openPayout(Payout payout) {		
		payoutScreen = new PayoutScreen(this, payout, controller.getCurrentBlind());
	    table.remove(handArea);
	    table.add(payoutScreen, BorderLayout.CENTER);
	    revalidate();
	    repaint();
	}
}