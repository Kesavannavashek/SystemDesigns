public class GameOfLife {
    public static void main(String[] args) {
        int[][] board = {{0,1,0},{0,0,1},{1,1,1},{0,0,0}};
        gameOfLife(board);
    }

    public static void gameOfLife(int[][] board) {
        helper(0,0,board);
    }

    public static void helper(int r,int c, int[][] board){
        int m = board.length;
        int n = board[0].length;
        if(r == m) return;
        if(c == n){
            helper(r+1,0,board);
            return;
        }
        int curr = board[r][c];
        int liveNeighbour = 0;
        for(int nr = -1;nr <= 1;nr++){
            for(int nc = -1;nc <= 1 ;nc++){
                if(nr == 0 && nc ==0)continue;
                int newRow = r + nr;
                int newCol = c + nc;
                if(newRow >= 0 && newRow < m && newCol >= 0 && newCol < n && board[newRow][newCol] == 1)liveNeighbour++;
            }
        }
        if(liveNeighbour < 2)curr = 0;
        else if(curr == 1 && liveNeighbour >= 2 && liveNeighbour <= 3)curr = 1;
        else if(liveNeighbour > 3 )curr = 0;
        else if(curr == 0 && liveNeighbour == 3 )curr = 1;
        helper(r,c+1,board);
        board[r][c] = curr;
    }
}
