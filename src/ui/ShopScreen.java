package ui;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.swing.*;

import consumables.BoosterPack;
import consumables.Consumable;
import game.GameController;
import game.Shop;
import jokers.Joker;
import assets.*;

/** The shop, shown inside the main window between blinds. */
public class ShopScreen extends JPanel implements ActionListener {

	private GameController controller;
	private Shop shop;
	private Random random = new Random();
	private GameScreen gameScreen;

	private JLabel moneyLabel = new JLabel("", JLabel.CENTER);
	private JPanel offerPanel = new JPanel();
	private List<JButton> offerButtons = new ArrayList<JButton>();

	private JButton rerollButton = new JButton();
	private JButton packButton = new JButton();
	private JButton leaveButton = new JButton("Next Blind");

	public ShopScreen(GameScreen gameScreen, GameController controller) {
		this.gameScreen = gameScreen;
		this.controller = controller;
		shop = new Shop(controller.getGameState());

		setLayout(new BorderLayout());

		JPanel bottomPanel = new JPanel();
		bottomPanel.add(rerollButton);
		bottomPanel.add(packButton);
		bottomPanel.add(leaveButton);

		add(moneyLabel, BorderLayout.NORTH);
		add(offerPanel, BorderLayout.CENTER);
		add(bottomPanel, BorderLayout.SOUTH);

		rerollButton.addActionListener(this);
		packButton.addActionListener(this);
		leaveButton.addActionListener(this);

		refresh();
	}

	public void actionPerformed(ActionEvent event) {
		if (event.getSource() == leaveButton) {
			gameScreen.closeShop();
			return;
		}

		if (event.getSource() == rerollButton) {
			if (!shop.reroll()) {
				showMessage("Not enough money to reroll.");
			}
		} else if (event.getSource() == packButton) {
			openPack();
		} else {
			int index = offerButtons.indexOf(event.getSource());

			if (!shop.buy(index)) {
				showMessage("Not enough money, or you already have 5 jokers.");
			}
		}

		refresh();
	}

	private void openPack() {
		BoosterPack pack = shop.getPack();

		if (!shop.buyPack()) {
			showMessage("Not enough money, or no joker slot free.");
			return;
		}

		List<Joker> jokers = new ArrayList<Joker>();
		List<Consumable> cards = new ArrayList<Consumable>();
		List<String> names = new ArrayList<String>();
		String message = "Pick one:\n";

		if (pack.isJokerPack()) {
			jokers = pack.rollJokers(random, controller.getJokers());
			
			for (Joker joker : jokers) {
				names.add(joker.getName());
				message = message + joker.getName() + ": " + joker.getDescription() + "\n";
			}
		} else {
			cards = pack.rollConsumables(random);

			for (Consumable card : cards) {
				names.add(card.getName());
				message = message + card.getName() + ": " + card.getDescription() + "\n";
			}
		}

		// Show a picture on each button. Use the name if there is no picture.
		Object[] options = new Object[names.size()];

		for (int i = 0; i < names.size(); i = i + 1) {
			if (pack.isJokerPack()) {
				options[i] = SpriteSheets.getJokerIcon(names.get(i));
			} else {
				options[i] = SpriteSheets.getPlanetIcon(names.get(i));
			}

			if (options[i] == null) {
				options[i] = names.get(i);
			}
		}

		int answer = choose(message, options);

		// Closing the box gives -1, which skips the pack.
		if (answer < 0) {
			return;
		}

		if (pack.isJokerPack()) {
			controller.getJokers().add(jokers.get(answer));
			return;
		}

		Consumable card = cards.get(answer);
		String[] actions = { "Use now", "Keep" };
		int action = choose(card.getName(), actions);

		// If there is no room to keep it, it is used straight away.
		if (action != 1 || !controller.getGameState().addConsumable(card)) {
			card.use(controller.getGameState(), null);
			showMessage(card.getName() + " used.");
		}
	}

	private int choose(String message, Object[] options) {
		return JOptionPane.showOptionDialog(this, message, "Booster Pack", JOptionPane.DEFAULT_OPTION,
				JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
	}

	private void refresh() {
		moneyLabel.setText("You have $" + controller.getMoney() + "   Jokers: " + controller.getJokers().size() + "/5");
		if (shop.getPack() == null) {
			packButton.setText("Pack sold");
			packButton.setIcon(null);
			packButton.setEnabled(false);
		} else {
			packButton.setText(shop.getPack().getName() + " ($" + shop.getPack().getCost() + ")");
		}

		if (shop.getPack() != null) {
			packButton.setIcon(SpriteSheets.getPackIcon(shop.getPack().isJokerPack()));
			packButton.setVerticalTextPosition(JButton.BOTTOM);
			packButton.setHorizontalTextPosition(JButton.CENTER);
		}

		rerollButton.setText("Reroll ($" + shop.getRerollCost() + ")");

		offerPanel.removeAll();
		offerButtons.clear();

		for (Joker joker : shop.getOffers()) {
			JButton button = new JButton(joker.getName() + " - $" + joker.getCost());
			button.setIcon(SpriteSheets.getJokerIcon(joker.getName()));
			button.setVerticalTextPosition(JButton.BOTTOM);
			button.setHorizontalTextPosition(JButton.CENTER);
			button.setToolTipText(joker.getDescription());
			button.addActionListener(this);

			offerButtons.add(button);
			offerPanel.add(button);
		}

		offerPanel.revalidate();
		offerPanel.repaint();
	}

	private void showMessage(String message) {
		JOptionPane.showMessageDialog(this, message);
	}
}