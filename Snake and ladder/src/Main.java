import Models.*;
import Services.GameManager;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int N = 100;
        List<Snake> snakes = Arrays.asList(
                new Snake(50,20),
                new Snake(99,20)
        );

        List<Ladder> ladders = Arrays.asList(
                new Ladder(10,55),
                new Ladder(60,98)
        );

        List<Player> players = Arrays.asList(
                new Player(1,"Kesavan"),
                new Player(2,"Pavithra"),
                new Player(3,"Sabari")
        );
        Dice dice = new Dice(6);
        Board board = new Board(snakes,ladders,players,N);
        GameManager gameManager = new GameManager(players,board,dice);
        gameManager.start();
    }
}
