import Models.Board;
import Models.Mine;
import Models.Player;
import Services.GameService;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Player player = new Player(0,0);
        List<Mine> mines = Arrays.asList(
                new Mine(5,5),
                new Mine(2,4),
                new Mine(7,8)
        );
        Board board = new Board(9,mines,player);
        GameService gs = new GameService(board);
        gs.start();
    }
}
