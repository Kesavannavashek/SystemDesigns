package Models;

public class Food {
    int row;
    int col;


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

    public void setFood(int row,int col){
        this.setRow(row);
        this.setCol(col);
    }

}
