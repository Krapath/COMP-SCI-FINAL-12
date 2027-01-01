package assets;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import consumables.PackType;
import cards.Card;
import cards.Suit;


/**
 * Loads every picture in the game. Each method gives back null if there is no
 * picture, so only text shows.
 */
public class SpriteSheets {

	private static final String CARDS = "resources/cards.png";
	private static final String JOKERS = "resources/jokers.png";
	private static final String CONSUMABLES = "resources/consumables.png";
	private static final String PACKS = "resources/packs.png";
	private static final String BACKS = "resources/cardBacks.png";

	public static ImageIcon getCardIcon(Card card) {
		// The Two is in column 0 and the Ace is in column 12.
		int column = card.getRank().getOrder() - 2;

		// Rows from the top: Hearts, Clubs, Diamonds, Spades.
		int row = 3;

		if (card.getSuit() == Suit.HEARTS) {
			row = 0;
		} else if (card.getSuit() == Suit.CLUBS) {
			row = 1;
		} else if (card.getSuit() == Suit.DIAMONDS) {
			row = 2;
		}

		BufferedImage sheet = load(CARDS);
		BufferedImage backs = load(BACKS);

		if (sheet == null || backs == null) {
			return null;
		}

		int width = sheet.getWidth() / 13;
		int height = sheet.getHeight() / 4;
		BufferedImage face = sheet.getSubimage(column * width, row * height, width, height);
		BufferedImage blank = backs.getSubimage(71, 0, 71, 95);

		// Exactly double the 71 by 95 original keeps the pixels sharp.
		BufferedImage result = new BufferedImage(142, 190, BufferedImage.TYPE_INT_ARGB);
		Graphics2D brush = result.createGraphics();

		brush.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
		        RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);

		brush.drawImage(blank, 0, 0, 142, 190, null);
		brush.drawImage(face, 0, 0, 142, 190, null);
		brush.dispose();

		return new ImageIcon(result);
	}

	// In every cut below, the numbers are column then row, counting from 0.
	public static ImageIcon getJokerIcon(String name) {
		switch (name) {
		case "Joker":
			return cut(JOKERS, 0, 0);
		case "Jolly Joker":
			return cut(JOKERS, 2, 0);
		case "Zany Joker":
			return cut(JOKERS, 3, 0);
		case "Mad Joker":
			return cut(JOKERS, 4, 0);
		case "Crazy Joker":
			return cut(JOKERS, 5, 0);
		case "Droll Joker":
			return cut(JOKERS, 6, 0);
		case "Half Joker":
			return cut(JOKERS, 7, 0);
		case "Greedy Joker":
			return cut(JOKERS, 6, 1);
		case "Lusty Joker":
			return cut(JOKERS, 7, 1);
		case "Wrathful Joker":
			return cut(JOKERS, 8, 1);
		case "Gluttonous Joker":
			return cut(JOKERS, 9, 1);
		case "Banner":
			return cut(JOKERS, 1, 2);
		case "Mystic Summit":
			return cut(JOKERS, 2, 2);
		case "Scary Face":
			return cut(JOKERS, 2, 3);
		case "Abstract Joker":
			return cut(JOKERS, 3, 3);
		case "Even Steven":
			return cut(JOKERS, 8, 3);
		case "Odd Todd":
			return cut(JOKERS, 9, 3);
		case "Scholar":
			return cut(JOKERS, 0, 4);
		case "Gros Michel":
			return cut(JOKERS, 7, 6);
		case "Sly Joker":
			return cut(JOKERS, 0, 14);
		case "Wily Joker":
			return cut(JOKERS, 1, 14);
		case "Clever Joker":
			return cut(JOKERS, 2, 14);
		case "Devious Joker":
			return cut(JOKERS, 3, 14);
		case "Crafty Joker":
			return cut(JOKERS, 4, 14);
		case "Smiley Face":
			return cut(JOKERS, 6, 15);
		default:
			return null;
		}
	}

	public static ImageIcon getPlanetIcon(String name) {
		switch (name) {
		case "Mercury":
			return cut(CONSUMABLES, 0, 3);
		case "Venus":
			return cut(CONSUMABLES, 1, 3);
		case "Earth":
			return cut(CONSUMABLES, 2, 3);
		case "Mars":
			return cut(CONSUMABLES, 3, 3);
		case "Jupiter":
			return cut(CONSUMABLES, 4, 3);
		case "Saturn":
			return cut(CONSUMABLES, 5, 3);
		case "Uranus":
			return cut(CONSUMABLES, 6, 3);
		case "Neptune":
			return cut(CONSUMABLES, 7, 3);
		case "Pluto":
			return cut(CONSUMABLES, 8, 3);
		case "Eris":
			return cut(CONSUMABLES, 3, 2);
		case "Ceres":
			return cut(CONSUMABLES, 8, 2);
		case "Planet X":
			return cut(CONSUMABLES, 9, 2);
		default:
			return null;
		}
	}

	public static ImageIcon getPackIcon(PackType type) {
		// Each kind of pack starts on its own row.
		switch (type) {
		case ARCANA:
			return cut(PACKS, 0, 0);
		case CELESTIAL:
			return cut(PACKS, 0, 1);
		case SPECTRAL:
			return cut(PACKS, 0, 4);
		case STANDARD:
			return cut(PACKS, 0, 6);
		case BUFFOON:
			return cut(PACKS, 0, 8);
		default:
			return null;
		}
	}

	// The red card back, used for the deck.
	public static ImageIcon getBackIcon() {
		return cut(BACKS, 0, 0);
	}

	//  The sheets pictures are 71 wide and 95 tall (determined using AI)
	private static ImageIcon cut(String path, int column, int row) {
		BufferedImage sheet = load(path);

		if (sheet == null) {
			return null;
		}

		BufferedImage picture = sheet.getSubimage(column * 71, row * 95, 71, 95);
		//keeps pixel art looking better
		return new ImageIcon(picture.getScaledInstance(142, 190, Image.SCALE_REPLICATE));
	}

	private static BufferedImage load(String path) {
		try {
			return ImageIO.read(new File(path));
		} catch (IOException e) {
			System.out.println("Could not load " + path);
			return null;
		}
	}
}