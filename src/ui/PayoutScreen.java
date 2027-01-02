package ui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import blind.Blind;
import game.Payout;

/** Shows the money you earned for beating a blind. */
public class PayoutScreen extends JPanel implements ActionListener {

	private static final Color TABLE_COLOR = new Color(55, 110, 85);
	private static final Color CARD_COLOR = new Color(30, 43, 45);
	private static final Color ORANGE = new Color(255, 152, 0);
	private static final Color GOLD = new Color(243, 185, 65);
	private static final Color BLUE = new Color(30, 150, 255);
	private static final Color RED = new Color(254, 95, 85);

	private GameScreen gameScreen;

	public PayoutScreen(GameScreen gameScreen, Payout payout, Blind blind) {
		this.gameScreen = gameScreen;

		setLayout(new GridBagLayout());
		setBackground(TABLE_COLOR);

		JPanel box = new JPanel(new GridLayout(6, 1, 0, 12));
		box.setBackground(CARD_COLOR);
		box.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));
		box.setPreferredSize(new Dimension(650, 430));

		// The big orange button is also how you continue.
		JButton cashButton = new JButton("Cash Out: $" + payout.total());
		cashButton.setFont(new Font("Dialog", Font.BOLD, 40));
		cashButton.setBackground(ORANGE);
		cashButton.setForeground(Color.WHITE);
		// These let the orange show on every computer.
		cashButton.setContentAreaFilled(false);
		cashButton.setOpaque(true);
		cashButton.setBorderPainted(false);
		cashButton.setFocusPainted(false);
		cashButton.addActionListener(this);
		box.add(cashButton);

		box.add(makeRow(makeText(blind.getName() + ": score at least " + blind.getTarget(), RED),
				payout.blindReward));

		box.add(makeText(". . . . . . . . . . . . . . . . . . . . . . . . . . . .", Color.GRAY));

		box.add(makeRow(makeNumberedText(payout.handsBonus, BLUE, "Remaining Hands ($1 each)"),
				payout.handsBonus));
		box.add(makeRow(makeNumberedText(payout.interest, GOLD, "Interest: $1 per $5 (5 max)"),
				payout.interest));

		// A tall panel with your rows held at the top.
		JPanel tallBox = new JPanel(new BorderLayout());
		tallBox.setBackground(CARD_COLOR);
		tallBox.add(box, BorderLayout.NORTH);

		JLabel beatenLabel = makeText("Blind Beaten!", Color.WHITE);
		beatenLabel.setFont(new Font("Dialog", Font.BOLD, 36));

		// Row 0 is the title, on the green table.
		GridBagConstraints titleSpacing = new GridBagConstraints();
		titleSpacing.gridy = 0;
		titleSpacing.insets = new Insets(30, 0, 15, 0);
		add(beatenLabel, titleSpacing);

		// Row 1 is the dark box, which stretches to the bottom.
		GridBagConstraints spacing = new GridBagConstraints();
		spacing.gridy = 1;
		spacing.weighty = 1;
		spacing.fill = GridBagConstraints.VERTICAL;
		add(tallBox, spacing);
	}

	// Text on the left and dollar signs on the right.
	private JPanel makeRow(Component left, int dollars) {
		String signs = "";

		for (int i = 0; i < dollars; i = i + 1) {
			signs = signs + "$";
		}

		JPanel row = new JPanel(new BorderLayout());
		row.setBackground(CARD_COLOR);
		row.add(left, BorderLayout.WEST);
		row.add(makeText(signs, GOLD), BorderLayout.EAST);
		return row;
	}

	// A coloured number followed by white text.
	private JPanel makeNumberedText(int number, Color color, String text) {
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		panel.setBackground(CARD_COLOR);
		panel.add(makeText("" + number, color));
		panel.add(makeText(text, Color.WHITE));
		return panel;
	}

	private JLabel makeText(String text, Color color) {
		JLabel label = new JLabel(text);
		label.setForeground(color);
		label.setFont(new Font("Dialog", Font.BOLD, 22));
		return label;
	}

	public void actionPerformed(ActionEvent event) {
		gameScreen.closePayout();
	}
}