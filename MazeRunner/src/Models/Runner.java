package Models;

public class Runner {
    private int row;
    private int col;

    public Runner(int row, int col) {
        this.row = row;
        this.col = col;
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

    public boolean isRunner(int row,int col){
        return row == this.getRow() && col == this.getCol();
    }
}
