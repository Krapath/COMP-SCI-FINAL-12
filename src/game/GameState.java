
package game;

public class GameState {

    private boolean runStarted;
    private int money;
    private int ante;
    private int handsRemaining;
    private int discardsRemaining;

    public GameState() {
        runStarted = false;
        money = 0;
        ante = 1;
        handsRemaining = 0;
        discardsRemaining = 0;
    }

    public void startRun() {
        runStarted = true;
        money = 4;
        ante = 1;
        handsRemaining = 4;
        discardsRemaining = 3;
    }

    public boolean isRunStarted() {
        return runStarted;
    }

    public int getMoney() {
        return money;
    }

    public int getAnte() {
        return ante;
    }

    public int getHandsRemaining() {
        return handsRemaining;
    }

    public int getDiscardsRemaining() {
        return discardsRemaining;
    }
}
