public class WordSearch {
    public static void main(String[] args) {
        WordSearch w = new WordSearch();
        char[][] board = {{'A','B','C','E'},{'S','F','C','S'},{'A','D','E','E'}};
        String word = "ABCCED";
        System.out.println(w.exist(board,word));
    }

    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        boolean[][] vis = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (backtrack(board, i, j, word, vis, 0))
                        return true;
                }
            }
        }
        return false;
    }

    boolean backtrack(char[][] board, int r, int c, String word, boolean[][] vis, int index) {
        if (index == word.length()-1)
            return true;
        if (board[r][c] != word.charAt(index))
            return false;
        vis[r][c] = true;
        int[][] moves = { { 0, -1 }, { 0, 1 }, { -1, 0 }, { 1, 0 } };
        for (int[] move : moves) {
            int nrow = r + move[0];
            int ncol = c + move[1];
            if (nrow >= 0 && nrow < board.length && ncol >= 0 && ncol < board[0].length && !vis[nrow][ncol]) {
                if (board[nrow][ncol] == word.charAt(index+1) && backtrack(board, nrow, ncol, word, vis, index + 1))
                    return true;
            }
        }
        vis[r][c] = false;
        return false;
    }
}
