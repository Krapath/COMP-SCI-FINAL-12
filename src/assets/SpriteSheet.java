package assets;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import cards.Card;
import cards.Suit;

/** Cuts single cards out of one big picture of all the cards. */
public class SpriteSheet {

    // The sheet has 13 cards across and 4 down.
    private static final int COLUMNS = 13;
    private static final int ROWS = 4;

    private BufferedImage sheet;

    public SpriteSheet(String path) {
        try {
            sheet = ImageIO.read(new File(path));
        } catch (IOException e) {
            System.out.println("Could not load the picture: " + path);
        }
    }

    public boolean isLoaded() {
        return sheet != null;
    }

    public ImageIcon getCardIcon(Card card) {
        int width = sheet.getWidth() / COLUMNS;
        int height = sheet.getHeight() / ROWS;

        // Two has an order of 2 and belongs in column 0. Ace is 14, so column 12.
        int column = card.getRank().getOrder() - 2;
        int row = getRow(card.getSuit());

        BufferedImage picture = sheet.getSubimage(column * width, row * height, width, height);
        return new ImageIcon(picture.getScaledInstance(80, 110, Image.SCALE_SMOOTH));
    }

    // Which row of the picture each suit is on, counting from 0 at the top.
    private int getRow(Suit suit) {
        if (suit == Suit.HEARTS) {
            return 0;
        }
        if (suit == Suit.CLUBS) {
            return 1;
        }
        if (suit == Suit.DIAMONDS) {
            return 2;
        }
        return 3; // Spades
    }
}