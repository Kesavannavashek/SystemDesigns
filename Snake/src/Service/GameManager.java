package Service;

import Models.Board;

import java.util.Scanner;

public class GameManager {
    Board board;

    public GameManager(Board board) {
        this.board = board;
    }

    public void start(){
        board.generateFood();
        Scanner scanner = new Scanner(System.in);
        System.out.println(".....Snake.....");
        board.printBoard();
        while (true){
            System.out.println("Enter Your Move(u,d,r,l): ");
            char choice = scanner.next().toLowerCase().charAt(0);
            board.processCommand(choice);
            board.printBoard();
            if(board.isGameOver()){
                System.out.println("Game Over...");
                break;
            }
        }
        scanner.close();
    }


}
