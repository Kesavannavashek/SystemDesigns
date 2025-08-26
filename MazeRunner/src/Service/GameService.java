package Service;

import Models.Board;
import Models.Monster;
import Models.Runner;

import java.util.List;

public class GameService {
    private Board board;
    private Runner runner;
    public GameService(Board board) {
        this.board = board;
        runner = board.getRunner();
    }

    public void start(){
        int row = runner.getRow();
        int col = runner.getCol();
        int step = board.bfs(row,col);
        if(step == -1) System.out.println("The Maze Has No Solution...");
        else System.out.printf("The Runner Will Get the treasure in %d steps%n",step);

        List<Monster> monsterList = board.getMonsters();
        boolean isMonster = false;
        for(Monster monster : monsterList){
            row = monster.getRow();
            col = monster.getCol();
            int monsterStep = board.bfs(row,col);
            if(step == -1) System.out.println("The Maze Has No Solution...");
            else System.out.printf("The Monster Will Get the treasure in %d steps%n",monsterStep);

            if(monsterStep <= step){
                isMonster = true;
                System.out.println("Monster Will Reach The Treasure First... ");
                break;
            }
        }

        if(!isMonster) System.out.println("Runner Will Reach The Treasure first...");
    }
}
