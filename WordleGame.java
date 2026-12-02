public class WordleGame {
    private int guesses;

    public WordleGame(String secret) {
        int guesses = 6;
    }
    public int getGuessesLeft() {
        return guesses;
    }
    public boolean isSolved() {
        return true;
    }
    public boolean isOver() {
        return false;
    }
    public String guess(String word) {
        if (guesses == 0) {
            return "GAME OVER";
        } else
            guesses -= 1;
        return false;
    }
}
