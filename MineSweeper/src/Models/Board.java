package Models;

import java.util.Arrays;
import java.util.List;

public class Board {
    private char[][] board;
    private Player player;
    private List<Mine> mines;
    private int n;
    boolean[][] vis;
    public Board(int n,List<Mine> mines,Player player) {
        this.board = new char[n][n];
        this.player = player;
        for(char[] row : board) Arrays.fill(row,'-');
        this.mines = mines;
        for(Mine mine : mines){
            board[mine.getRow()][mine.getCol()] = 'X';
        }
        this.n = n;
        this.vis = new boolean[n][n];
        vis[player.getRow()][player.getCol()] = true;
        board[0][0] = (char)(findAdjacentMine(0,0) +'0');
    }

    public boolean ismine(int row, int col){
        for (Mine mine : mines){
            if(mine.getRow() == row && mine.getCol() == col) return true;
        }
        return false;
    }

    public int findAdjacentMine(int row,int col){
        if(row < 0 || row >= n || col < 0 || col >= n){
            throw new RuntimeException("Illegal boundary..");
        }

        int[][] direction = {
                {-1,-1},
                {-1,0},
                {-1,1},
                {0,-1},
                {0,1},
                {1,-1},
                {1,0},
                {1,1},
        };
        int count = 0;
        for(int[] direc : direction) {
            int newRow = row + direc[0];
            int newCol = col + direc[1];
            if (newRow >= 0 && newRow < n && newCol >= 0 && newCol < n && ismine(newRow, newCol)) count++;
        }
        return count;
    }

    public void printBoard(){
        for(int r=0;r<n;r++){
            for(int c=0;c<n;c++){
                if(r == player.getRow() && c == player.getCol()) System.out.print("P");
                if(!vis[r][c]) System.out.print("- ");
                else System.out.print(board[r][c]+" ");
            }
            System.out.println();
        }
    }

    public boolean isGameOver(){
        for(int r=0;r<n;r++){
            for(int c=0;c<n;c++){
                if(board[r][c] =='-') return false;
            }
        }
        return true;
    }

    public void recursive(int row, int col){
        if(row < 0 || row >= n || col < 0 || col >= n)return;
        if(board[row][col] == 'X' || vis[row][col])return;
        vis[row][col] = true;
        int count = findAdjacentMine(row,col);
        board[row][col] = (char)(count+'0');
        if(count > 0)return;
        for(int r=-1;r<=1;r++){
            for(int c=-1;c<=1;c++){
                if(r == 0 && c == 0) continue;
                int newRow = row + r;
                int newCol = col + c;
                recursive(newRow,newCol);
            }
        }
    }

    public boolean movePlayer(int r,int c){
        int newRow = player.getRow()+r;
        int newCol = player.getCol()+c;

        if(newRow < 0 || newRow >= n || newCol < 0 || newCol >= n) {
            System.out.println("No Moves found...");
            return false;
        }
//        vis[newRow][newCol] = true;
        player.setCol(newCol);
        player.setRow(newRow);
        boolean ismine = ismine(newRow,newCol);
        if(ismine){
            System.out.println("Oh Oh You Landed On Mine...");
            return true;
        }
        int count = findAdjacentMine(newRow,newCol);
        if(count == 0){
            recursive(newRow,newCol);
        }
        else  board[newRow][newCol] = (char)(count+'0');
        return false;
    }


}
