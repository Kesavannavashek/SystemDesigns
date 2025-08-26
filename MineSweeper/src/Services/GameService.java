package Services;

import Models.Board;
import Models.Player;

import java.util.Scanner;

public class GameService {
   private Board board;

    public GameService(Board board) {
        this.board = board;
    }

    public void start(){
        System.out.println("Welcome to minesweeper");
        Scanner scanner = new Scanner(System.in);
        board.printBoard();
        while(true){
            System.out.println("Move valid side(L,R,U,D)");
            char move = scanner.next().toLowerCase().charAt(0);
            boolean ismine;
            int[] newMove = new int[2];
            switch (move){
                case 'l':
                    newMove[0] = 0;
                    newMove[1] = -1;
                    break;
                case 'r':
                    newMove[0] = 0;
                    newMove[1] = 1;
                    break;
                case 'u':
                    newMove[0] = -1;
                    newMove[1] = 0;
                    break;
                case 'd':
                    newMove[0] = 1;
                    newMove[1] = 0;
                    break;
                default:
                    System.out.println("Invalid option/...");
                    break;
            }
            ismine = board.movePlayer(newMove[0],newMove[1]);
            if(ismine){
                board.printBoard();
                System.out.println("Game over");
                break;
            }
            if(board.isGameOver()){
                board.printBoard();
                System.out.println("Congrats.. You Survived");
                break;
            }
            board.printBoard();

        }
        scanner.close();
    }
}
