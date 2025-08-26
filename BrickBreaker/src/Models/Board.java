package Models;

import java.util.List;
import java.util.Objects;

public class Board {
    char[][] grid;
    private List<Brick> bricks;
    private Ball ball;
    int n;

    public Board(List<Brick> bricks, Ball ball, int n) {
        this.bricks = bricks;
        this.ball = ball;
        this.n = n;
        this.grid = new char[n][n];
    }

    public boolean isWall(int row, int col) {
        return row == 0 || col == 0 || col == grid.length - 1;
    }

    public boolean isLeftWall(int col){
        return col == 0;
    }

    public boolean isRightWall(int col){
        return col == n-1;
    }

    public Brick isBrick(int row, int col) {
        for (Brick brick : bricks) {
            if (brick.getRow() == row && brick.getCol() == col) {
                return brick;
            }
        }
        return null;
    }

    public void breakBrick(Brick brick){
       brick.setRemainingLife(brick.getRemainingLife()-1);
       if(brick.getRemainingLife() == 0){
           bricks.remove(brick);
       }
    }


    public void printBoard() {
        for (int i = 0; i < n; i++) {
            System.out.print("|");
            for (int j = 0; j < n; j++) {
                if (i == ball.getRow() && j == ball.getCol()) {
                    System.out.print(" o |");
                } else if (isBrick(i, j) != null) {
                    System.out.print(" B |");

                } else if (isWall(i, j)) {
                    System.out.print(" W |");

                } else if (isGround(i, j)) {
                    System.out.print(" G |");

                } else {
                    System.out.print("   |");

                }
            }

            System.out.println("\n-----------------------------");
        }
    }

    public void moveUp(Ball ball){
        int currRow = ball.getRow();
        int currCol = ball.getCol();
        Brick brick = null;
        for (int i = currRow; i >= 0; i--) {
            brick = isBrick(i,currCol);
           if(brick != null){
               breakBrick(brick);
               moveDown(i+1,currCol,ball);
               return;
           }
           else if(isWall(i,currCol)){
               moveDown(i,currCol,ball);
               return;
           }
        }
    }

    public boolean isCeil(int row){
        return row == 0;
    }

    public void moveDown(int row,int col,Ball ball){
        Brick brick = null;
        while (!isGround(row,col)){
            brick = isBrick(row, col);
            if(brick != null){
                breakBrick(brick);
            }
            row++;
        }
        ball.setRow(row);
        ball.setCol(col);
    }

    public void moveLeft(Ball ball){
        int row = ball.getRow();
        int col = ball.getCol();
        while(row >= 0 && col >= 0){
            Brick brick = isBrick(row,col);
            if(brick != null){
                breakBrick(brick);
                moveDown(row+1,col,ball);
                return;
            }
            else if (isLeftWall(col-1)){
                ball.setBallPos(row ,col);
                moveRight(ball);
                return;
            } else if (isCeil(row-1)) {
                moveDown(row,col,ball);
                return;
            }
            row--;
            col--;
        }
    }

    public void moveRight(Ball ball){
        int row = ball.getRow();
        int col = ball.getCol();
        while(row >= 0 && col < n){
            Brick brick = isBrick(row,col);
            if(brick != null){
                breakBrick(brick);
                moveDown(row+1,col,ball);
                return;
            }
            else if (isRightWall(col+1)){
                ball.setBallPos(row,col);
                moveLeft(ball);
                return;
            }else if (isCeil(row-1)) {
                moveDown(row,col,ball);
                return;
            }
            row--;
            col++;
        }
    }

    private void moveHorizontal(int row, int col, boolean leftToRight) {
        Brick brick;
        if(leftToRight){
            for (int i = col; i < n; i++) {
                brick = isBrick(row,i);
                if(brick != null){
                    breakBrick(brick);
                    moveDown(row+1,i,ball);
                    return;
                }
                else if (isRightWall(i+1)){
                    moveDown(row,i,ball);
                    return;
                }
            }
        }else {
            for (int i = col; i >= 0; i--) {
                brick = isBrick(row,i);
                if(brick != null){
                    breakBrick(brick);
                    moveDown(row+1,i,ball);
                    return;
                }
                else if (isLeftWall(i-1)){
                    moveDown(row,i,ball);
                    return;
                }
            }
        }
    }

    private boolean isGround(int row, int col) {
        return (row == n - 1) && (col > 0 && col < n - 1);
    }

    public boolean isWin(){
        return bricks.isEmpty();
    }

    public boolean isBallLifeOver(){
        return ball.remainingLife == 0;
    }


    public void processCommand(String command){
        if(Objects.equals(command, "st")){
            moveUp(ball);
        } else if (Objects.equals(command, "lt")) {
            moveLeft(ball);
        }
        else {
            moveRight(ball);
        }
    }
}
