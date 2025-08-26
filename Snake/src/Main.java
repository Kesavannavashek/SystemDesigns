import Models.Board;
import Models.Snake;
import Service.GameManager;

public class Main {
    public static void main(String[] args) {
        Snake snake = new Snake(0,0);
        Board board = new Board(snake,8);
        GameManager gameManager = new GameManager(board);
        gameManager.start();
    }
}
