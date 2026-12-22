import core.Constants;
import core.GamePanel;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.Dimension;

/*
 * RESEARCH / REFERENCES (the marking scheme asks for the URLs used, keep this list honest:
 * add the pages you actually read, delete the ones you did not)
 *  - Swing tutorial:      https://docs.oracle.com/javase/tutorial/uiswing/
 *  - Java 2D tutorial:    https://docs.oracle.com/javase/tutorial/2d/
 *  - Balatro hand scores: https://balatrowiki.org/
 *  - ADD YOURS HERE
 */

/**
 * Entry point. Creates the window and hands everything to {@link GamePanel}.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                JFrame frame = new JFrame(Constants.TITLE);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                GamePanel panel = new GamePanel();
                frame.setContentPane(panel);
                frame.pack();
                frame.setMinimumSize(new Dimension(640, 360));
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
                panel.start();
            }
        });
    }
}
