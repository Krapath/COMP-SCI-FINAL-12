package assets;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

/** 
 * Cuts joker pictures out of one sprite sheet. 
 * */
public class JokerImages {

    private static final int COLUMNS = 10;
    private static final int ROWS = 16;

    // return back null if there is no picture, so only the text shows.
    public static ImageIcon getIcon(String jokerName) {
        switch (jokerName) {
        // cut(column, row), both counting from 0 at the top left.
        case "Joker":
            return cut(0, 0);
        case "Jolly Joker":
            return cut(2, 0);
        case "Zany Joker":
            return cut(3, 0);
        case "Mad Joker":
            return cut(4, 0);
        case "Crazy Joker":
            return cut(5, 0);
        case "Droll Joker":
            return cut(6, 0);
        case "Half Joker":
            return cut(7, 0);
        case "Greedy Joker":
            return cut(6, 1);
        case "Lusty Joker":
            return cut(7, 1);
        case "Wrathful Joker":
            return cut(8, 1);
        case "Gluttonous Joker":
            return cut(9, 1);
        case "Banner":
            return cut(1, 2);
        case "Mystic Summit":
            return cut(2, 2);
        case "Scary Face":
            return cut(2, 3);
        case "Abstract Joker":
            return cut(3, 3);
        case "Even Steven":
            return cut(8, 3);
        case "Odd Todd":
            return cut(9, 3);
        case "Scholar":
            return cut(0, 4);
        case "Gros Michel":
            return cut(7, 6);
        case "Sly Joker":
            return cut(0, 14);
        case "Wily Joker":
            return cut(1, 14);
        case "Clever Joker":
            return cut(2, 14);
        case "Devious Joker":
            return cut(3, 14);
        case "Crafty Joker":
            return cut(4, 14);
        case "Smiley Face":
            return cut(6, 15);
        default:
            return null;
        }
    }

    private static ImageIcon cut(int column, int row) {
        try {
            BufferedImage sheet = ImageIO.read(new File("resources/jokers.png"));
            int width = sheet.getWidth() / COLUMNS;
            int height = sheet.getHeight() / ROWS;

            BufferedImage picture = sheet.getSubimage(column * width, row * height, width, height);
            // SCALE_REPLICATE keeps pixel art sharp.
            return new ImageIcon(picture.getScaledInstance(width * 2, height * 2, Image.SCALE_REPLICATE));
        } catch (IOException e) {
            System.out.println("Could not load resources/jokers.png");
            return null;
        }
    }
}