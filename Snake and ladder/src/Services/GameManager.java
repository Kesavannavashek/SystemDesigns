package Services;

import Models.Board;
import Models.Dice;
import Models.Player;

import java.util.List;
import java.util.Scanner;

public class GameManager {
    private List<Player> players;
    private Board board;
    private Dice dice;
    private int currPlayerIndex;

    public GameManager(List<Player> players, Board board, Dice dice) {
        this.players = players;
        this.board = board;
        this.dice = dice;
        this.currPlayerIndex = 0;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            Player player = players.get(currPlayerIndex);
            System.out.println(player.getName() +" press enter key to roll the dice");
            scanner.nextLine();
            int num = dice.throwDice();
            System.out.println(player.getName()+ " rolled "+num);
            int newPos = board.getNextPos(player.getCurrPos(),num);
            System.out.println(player.getName() +" is moved from " + player.getCurrPos() +" to "+newPos);
            player.setCurrPos(newPos);
            boolean gameOver = board.isGameOver(newPos);
            if(gameOver){
                System.out.println(player.getName()+" wins ..!");
                break;
            }
            board.printBoard();
            System.out.println();
            currPlayerIndex = (currPlayerIndex + 1) % players.size();
        }
        scanner.close();
    }
}
