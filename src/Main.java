
import ui.GameScreen;
import javax.swing.SwingUtilities;
import game.GameController;

public class Main {

    public static void main(String[] args) {
    	


        SwingUtilities.invokeLater(new Runnable() {

            public void run() {

                GameScreen screen = new GameScreen();

                screen.setVisible(true);

            }

        });

    }

}
