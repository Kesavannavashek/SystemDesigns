package Models;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Board {
    private List<Monster> monsterList;
    private List<Brick> brickList;
    private int n;
    char[][] board;
    private Treasure treasure;
    private Runner runner;
    private HashSet<String> monsterSet;
    private HashSet<String> brickSet;

    public Board(Runner runner,Treasure treasure,List<Monster> monsterList, List<Brick> brickList, int n) {
        this.monsterList = monsterList;
        this.brickList = brickList;
        this.n = n;
        board = new char[n][n];
        this.runner = runner;
        monsterSet = new HashSet<>();
        brickSet = new HashSet<>();
        this.treasure = treasure;
        for(Monster monster : monsterList) {
            monsterSet.add(monster.getRow()+","+ monster.getCol());
        }
        for(Brick brick : brickList) {
            brickSet.add(brick.getRow()+","+ brick.getCol());
        }
    }

    public void setBoard(){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                String rowCol = i +","+ j;
                if(monsterSet.contains(rowCol)){
                    board[i][j] = 'M';
                } else if (brickSet.contains(rowCol)) {
                    board[i][j] = 'X';

                } else if (runner.isRunner(i,j)) {
                    board[i][j] = 'R';

                } else if (treasure.isTreasure(i,j)) {
                    board[i][j] = 'T';

                } else  board[i][j] = '-';
            }
        }
    }

    public void printBoard(){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }

    public List<Monster> getMonsters(){
        return monsterList;
    }

   public int bfs(int row,int col){
        setBoard();
        boolean[][] vis = new boolean[n][n];
        printBoard();
       for (int i = 0; i < n; i++) {
           for (int j = 0; j < n; j++) {
               char curr = board[i][j];
               if(curr != 'T' && curr != '-') vis[i][j] = true;
           }
       }

       Queue<int[]> queue = new LinkedList<>();
       queue.add(new int[]{row,col,0});
       int count = 0;
       while(!queue.isEmpty()){
           int[] indices = queue.poll();
           int step = indices[2];
           if(treasure.isTreasure(indices[0], indices[1])) return step;

           for(int i=-1;i<=1;i++){
               for (int j = -1; j <= 1; j++) {
                   if(i == 0 && j == 0) continue;
                   int nr = indices[0] + i;
                   int nc = indices[1] + j;
                   if(nr >= 0 && nc >=0 && nr < n && nc < n && !vis[nr][nc]){
                       vis[nr][nc] = true;
                       queue.add(new int[]{nr,nc,step+1});
                   }
               }
           }

       }
       return -1;
   }

   public Runner getRunner(){
        return runner;
   }
}
