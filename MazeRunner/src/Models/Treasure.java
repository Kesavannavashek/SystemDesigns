package Models;

public class Treasure {
    private int row;
    private int col;

    public Treasure(int row, int col) {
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

    public boolean isTreasure(int row,int col){
//        System.out.printf("%d,%d %s%n",row,col,(row == this.getRow() && col == this.getCol()));

        return row == this.getRow() && col == this.getCol();
    }
}
