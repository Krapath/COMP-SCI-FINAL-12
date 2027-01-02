package ui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.swing.*;
import javax.swing.border.*;

import consumables.*;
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

	private JPanel offerPanel = new JPanel();
	private List<JButton> offerButtons = new ArrayList<JButton>();

	private static final Color TABLE_COLOR = new Color(55, 110, 85);
	private static final Color SHOP_COLOR = new Color(79, 99, 103);
	private static final Color INNER_SHOP_COLOR = new Color(62, 76, 79);
	private static final Color RED_OUTLINE = new Color(254, 95, 85);

	private JButton rerollButton = new JButton();
	private JButton packButton = new JButton();
	private JButton leaveButton = new JButton("Next Round");

	public ShopScreen(GameScreen gameScreen, GameController controller) {
		this.gameScreen = gameScreen;
		this.controller = controller;
		shop = new Shop(controller.getGameState());

		setLayout(new BorderLayout(20, 20));
		setBackground(SHOP_COLOR);

		// Green gap, then a red line, then padding.
		MatteBorder outer = new MatteBorder(15, 15, 15, 15, TABLE_COLOR);
		MatteBorder outline = new MatteBorder(4, 4, 4, 4, RED_OUTLINE);
		EmptyBorder gap = new EmptyBorder(15, 15, 15, 15);

		CompoundBorder inner = BorderFactory.createCompoundBorder(outline, gap);
		setBorder(BorderFactory.createCompoundBorder(outer, inner));
		// Next Round and Reroll, beside the jokers only.
		JPanel buttonColumn = new JPanel(new GridLayout(2, 1, 0, 10));
		buttonColumn.setBackground(SHOP_COLOR);
		buttonColumn.setPreferredSize(new Dimension(180, 0));
		buttonColumn.add(leaveButton);
		buttonColumn.add(rerollButton);

		leaveButton.setBackground(RED_OUTLINE);
		rerollButton.setBackground(new Color(80, 170, 110));
		leaveButton.setFont(new Font("Dialog", Font.BOLD, 20));
		rerollButton.setFont(new Font("Dialog", Font.BOLD, 20));

		makeBox(offerPanel, "Jokers");

		JPanel topRow = new JPanel(new BorderLayout(15, 0));
		topRow.setBackground(SHOP_COLOR);
		topRow.add(buttonColumn, BorderLayout.WEST);
		topRow.add(offerPanel, BorderLayout.CENTER);

		// voucher (not finished yet) and booster pack underneath.
		JPanel voucherPanel = new JPanel(new GridBagLayout());
		makeBox(voucherPanel, "Voucher");
		JLabel voucherLabel = new JLabel("Coming soon");
		voucherLabel.setForeground(Color.WHITE);
		voucherPanel.add(voucherLabel);

		JPanel packPanel = new JPanel();
		makeBox(packPanel, "Booster Pack");
		packPanel.add(packButton);

		JPanel bottomRow = new JPanel(new GridLayout(1, 2, 15, 0));
		bottomRow.setBackground(SHOP_COLOR);
		bottomRow.add(voucherPanel);
		bottomRow.add(packPanel);

		JPanel itemPanel = new JPanel(new GridLayout(2, 1, 0, 15));
		itemPanel.setBackground(SHOP_COLOR);
		itemPanel.add(topRow);
		itemPanel.add(bottomRow);

		add(itemPanel, BorderLayout.CENTER);

		rerollButton.addActionListener(this);
		packButton.addActionListener(this);
		leaveButton.addActionListener(this);

		refresh();
	}

	// Gives a panel a white box with a title.
	private void makeBox(JPanel panel, String title) {
		panel.setBackground(INNER_SHOP_COLOR);
		LineBorder line = new LineBorder(Color.WHITE, 2);
		TitledBorder titled = BorderFactory.createTitledBorder(line, title);

		titled.setTitleFont(new Font("Dialog", Font.BOLD, 18));
		titled.setTitleColor(Color.WHITE);

		panel.setBorder(titled);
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
		boolean done = false;

		while (!done) {
			int action = choose(card.getName() + ": " + card.getDescription(), actions);

			if (action == 1) { // Keep
				if (controller.getGameState().addConsumable(card)) {
					done = true;
				} else {
					showMessage("Max consumables.");
				}
			} else {
				if (action == 0) { // Use now
					card.use(controller.getGameState(), null);
					showMessage(card.getName() + " used.");
				}

				done = true; // Closing the box skips the card.
			}
		}
	}

	private int choose(String message, Object[] options) {
		return JOptionPane.showOptionDialog(this, message, "Booster Pack", JOptionPane.DEFAULT_OPTION,
				JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
	}

	private void refresh() {
		gameScreen.refreshInfo();
		if (shop.getPack() == null) {
			packButton.setText("Pack sold");
			packButton.setIcon(null);
			packButton.setEnabled(false);
		} else {
			packButton.setText(shop.getPack().getName() + " ($" + shop.getPack().getCost() + ")");
		}

		if (shop.getPack() != null) {
			packButton.setIcon(SpriteSheets.getPackIcon(shop.getPack().getType()));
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
			
			//hide all the of the button stuff
			button.setContentAreaFilled(false); 
			button.setBorderPainted(false);     
			button.setFocusPainted(false);      
			button.setOpaque(false);            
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