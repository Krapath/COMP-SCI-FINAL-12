
package game;

public class GameController {

	private GameState gameState;

	public GameController() {
		gameState = new GameState();
	}

	public void startRun() {
		gameState.startRun();
	}

	public String getGameStatus() {

		if (!gameState.isRunStarted()) {
			return "No active run.";
		}

		return "Ante: " + gameState.getAnte() + " | Money: $" + gameState.getMoney() + " | Hands: "
				+ gameState.getHandsRemaining() + " | Discards: " + gameState.getDiscardsRemaining();
	}
	
	
	
}
