package Models;

public class Ball {
    int row;
    int col;
    int remainingLife;

    public Ball(int row, int col, int remainingLife) {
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

    public void setBallPos(int row,int col){
        this.setRow(row);
        this.setCol(col);
    }
}
