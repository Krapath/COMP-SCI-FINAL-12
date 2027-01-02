

import javax.swing.JFrame;

import blind.Blind;
import blind.BlindType;
import game.Payout;
import ui.*;

/** Only for testing how the payout screen looks. */
public class PayoutPreview {

    public static void main(String[] args) {
        Blind blind = new Blind("Big Blind", BlindType.BIG, 450, null);
        Payout payout = new Payout(4, 2, 2);

        JFrame window = new JFrame("Payout preview");
        window.setSize(1200, 800);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLocationRelativeTo(null);
        window.add(new PayoutScreen(null, payout, blind));
        window.setVisible(true);
    }
}