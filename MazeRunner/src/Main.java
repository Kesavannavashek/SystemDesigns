import Models.*;
import Service.GameService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Maze Runner");
        Runner runner = new Runner(1,1);
        Treasure treasure = new Treasure(4,4);
        List<Monster> monsterList = new ArrayList<>(List.of(new Monster(0, 4)));
        List<Brick> brickList = new ArrayList<>(List.of(new Brick(3,4)));
        Board board = new Board(runner,treasure,monsterList,brickList,5);
        GameService gameService = new GameService(board);
        gameService.start();
    }
}
