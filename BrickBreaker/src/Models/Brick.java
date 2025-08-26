package Models;

public class Brick {
   private int row;
    private int col;
    private int remainingLife;

    public Brick(int row, int col,int remainingLife) {
        this.row = row;
        this.col = col;
        this.remainingLife = remainingLife;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }


    public int getRemainingLife() {
        return remainingLife;
    }

    public void setRemainingLife(int remainingLife) {
        this.remainingLife = remainingLife;
    }
}
