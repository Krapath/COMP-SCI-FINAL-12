package ui;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import game.GameController;
import game.Shop;
import jokers.Joker;
import assets.*;

/** The shop, shown inside the main window between blinds. */
public class ShopScreen extends JPanel implements ActionListener {

	private GameController controller;
	private Shop shop;
	private GameScreen gameScreen;

	private JLabel moneyLabel = new JLabel("", JLabel.CENTER);
	private JPanel offerPanel = new JPanel();
	private List<JButton> offerButtons = new ArrayList<JButton>();

	private JButton rerollButton = new JButton();
	private JButton packButton = new JButton("Buffoon Pack ($" + Shop.PACK_COST + ")");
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
		List<Joker> choices = shop.buyPack();

		if (choices.isEmpty()) {
			showMessage("Not enough money, no joker slot free, or no jokers left.");
			return;
		}

		String message = "Pick one joker:\n";
		String[] names = new String[choices.size()];

		for (int i = 0; i < choices.size(); i = i + 1) {
			names[i] = choices.get(i).getName();
			message = message + names[i] + ": " + choices.get(i).getDescription() + "\n";
		}

		int answer = JOptionPane.showOptionDialog(this, message, "Buffoon Pack", JOptionPane.DEFAULT_OPTION,
				JOptionPane.PLAIN_MESSAGE, null, names, names[0]);

		// Closing the box gives -1, which skips the pack.
		if (answer >= 0) {
			shop.takeFromPack(choices.get(answer));
		}
	}

	private void refresh() {
		moneyLabel.setText("You have $" + controller.getMoney() + "   Jokers: " + controller.getJokers().size() + "/5");
		rerollButton.setText("Reroll ($" + shop.getRerollCost() + ")");

		offerPanel.removeAll();
		offerButtons.clear();

		for (Joker joker : shop.getOffers()) {
			JButton button = new JButton(joker.getName() + " - $" + joker.getCost());
			button.setIcon(JokerImages.getIcon(joker.getName()));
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