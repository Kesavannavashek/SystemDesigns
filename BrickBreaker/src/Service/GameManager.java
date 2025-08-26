package Service;

import Models.Board;

import java.util.Scanner;

public class GameManager {
    Board board;

    public GameManager(Board board) {
        this.board = board;
    }

    public void start(){
        System.out.println("***********| Brick Breaker |***********");
        Scanner scanner = new Scanner(System.in);
        board.printBoard();
        while (true){
            System.out.println("Enter Move (st,lt,rt) : ");
            String choice = scanner.next();
            board.processCommand(choice);
            board.printBoard();
            if(board.isWin()){
                System.out.println("Congrats you won...!");
                break;
            }
        }
        scanner.close();
    }
}
