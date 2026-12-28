import game.GameController;
import game.*;
/**
 * testing advancing blinds
 */
public class AdvancingBlindsTest {

	public static void main(String[] args) {
        GameController controller = new GameController();
        controller.startRun();
        GameState g = new GameState();
        
        g.startRun();
        
        for (int i =0; i <50;i++) {
        	System.out.println("Blind index: " +g.getBlindIndex() + " Ante: " + g.getAnte());         
            if (g.getAnte()==15) {
            	System.out.println("MAX ANTE REACHED");
            	break;
            }
        	System.out.println(g.advance());
            

        }

	}

}
