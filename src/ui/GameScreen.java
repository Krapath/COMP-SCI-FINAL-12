
package ui;

import game.GameController;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import core.Constants;
public class GameScreen extends JFrame {

	private GameController controller;

	private JLabel titleLabel;
	private JLabel statusLabel;
	private JButton startButton;

	public GameScreen() {

		controller = new GameController();

		setTitle(Constants.TITLE);
		setSize(900, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		createInterface();

	}

	private void createInterface() {

		setLayout(new BorderLayout());

		// Title
		titleLabel = new JLabel("JOKER POKER", SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 36));

		add(titleLabel, BorderLayout.NORTH);

		// Main game area
		JPanel gamePanel = new JPanel(new BorderLayout());

		statusLabel = new JLabel("Welcome! Start a new run.", SwingConstants.CENTER);

		statusLabel.setFont(new Font("Arial", Font.PLAIN, 18));

		gamePanel.add(statusLabel, BorderLayout.CENTER);

		add(gamePanel, BorderLayout.CENTER);

		// Bottom controls
		JPanel buttonPanel = new JPanel();

		startButton = new JButton("Start Run");

		startButton.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				controller.startRun();

				updateScreen();

				startButton.setEnabled(false);
			}

		});

		buttonPanel.add(startButton);

		add(buttonPanel, BorderLayout.SOUTH);

	}

	private void updateScreen() {

		statusLabel.setText(controller.getGameStatus());

	}

}
