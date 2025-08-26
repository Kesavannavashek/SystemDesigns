package Models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Board {
    private Map<Integer, Integer> snakes;
    private Map<Integer, Integer> ladders;
    private List<Player> players;
    private int N;



    public Board(List<Snake> snakes, List<Ladder> ladders, List<Player> players,int N) {
        this.snakes = new HashMap<>();
        this.ladders = new HashMap<>();
        this.players = players;
        this.N = N;
       for (Ladder ladder : ladders){
           this.ladders.put(ladder.getStart(),ladder.getEnd());
       }
       for (Snake snake : snakes){
           this.snakes.put(snake.getStart(),snake.getEnd());
       }
    }

    public int getNextPos(int currPos ,int diceNum){
        int newPos = currPos + diceNum;

            if(snakes.containsKey(newPos)){
                System.out.println("Oh Oh Bitted by snake ...!");
                return snakes.get(newPos);
            }

            if (ladders.containsKey(newPos)) {
                System.out.println("Hurray you find the ladder ...!");
                return ladders.get(newPos);
            }

        return newPos;
    }

    public boolean isGameOver(int currPos){
        return currPos >= N;
    }

    public void printBoard() {
        HashMap<Integer,List<String>> playerMap = new HashMap<>();
        for(Player player : players){
            int currPos = player.getCurrPos();
            if(!playerMap.containsKey(currPos)){
                playerMap.put(currPos,new ArrayList<>());
            }
            playerMap.get(currPos).add(player.getName().substring(0,2));
        }

        int boardSize = this.N;
        int dimension = (int) Math.sqrt(boardSize);

        boolean leftToRight = true;
        for (int row = dimension; row >= 1; row--) {
            int start = (row - 1) * dimension + 1;
            int end = row * dimension;

            if (leftToRight) {
                for (int i = end; i >= start; i--) {
                    printCell(i, playerMap.getOrDefault(i, null));
                }
            } else {
                for (int i = start; i <= end; i++) {
                    printCell(i, playerMap.getOrDefault(i, null));
                }
            }
            leftToRight = !leftToRight;
            System.out.println();
        }
    }

    private void printCell(int position, List<String> strings) {
        StringBuilder content = new StringBuilder(String.format("%3d ", position));
        if (snakes.containsKey(position)) {
            content = new StringBuilder("S" + String.format("%02d ", snakes.get(position)));
        } else if (ladders.containsKey(position)) {
            content = new StringBuilder("L" + String.format("%02d ", ladders.get(position)));
        }

        if(strings != null){
            for (String s : strings){
                content.append(s).append(" ");
            }
        }
        System.out.print("[" + content + "]");
    }

//    private void updatePlayerPos(Player player,int newPos){
//        playerPos.put(player,newPos);
//    }


}
