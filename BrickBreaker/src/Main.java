import Models.Ball;
import Models.Board;
import Models.Brick;
import Service.GameManager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Brick> bricks = new ArrayList<>(Arrays.asList(
                new Brick(2,2,2),
                new Brick(2,3,2),
                new Brick(2,4,2),
                new Brick(3,2,2),
                new Brick(3,3,2),
                new Brick(3,4,2)
        ));
        Ball ball = new Ball(6,3,5);
        Board board = new Board(bricks,ball,7);
        GameManager gameManager = new GameManager(board);
        gameManager.start();

    }
}
