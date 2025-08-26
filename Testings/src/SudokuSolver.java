import java.util.Arrays;

public class SudokuSolver {
    public static void main(String[] args) {
        int[][] board = {
                {3, 0, 6, 5, 0, 8, 4, 0, 0},
                {5, 2, 0, 0, 0, 0, 0, 0, 0},
                {0, 8, 7, 0, 0, 0, 0, 3, 1},
                {0, 0, 3, 0, 1, 0, 0, 8, 0},
                {9, 0, 0, 8, 6, 3, 0, 0, 5},
                {0, 5, 0, 0, 9, 0, 6, 0, 0},
                {1, 3, 0, 0, 0, 0, 2, 5, 0},
                {0, 0, 0, 0, 0, 0, 0, 7, 4},
                {0, 0, 5, 2, 0, 6, 3, 0, 0}
        };
        solveSudoku(board);
        System.out.println(Arrays.deepToString(board));

    }

    static void solveSudoku(int[][] mat) {
        // code here
        helper(0, 0, mat);
    }

    static void helper(int r, int c, int[][] mat) {
        if (r == mat.length - 1 && c == mat.length) return;
        if (c >= mat.length) {
            helper(r + 1, 0, mat);
            return;
        }
        if (mat[r][c] != 0) {
            helper(r, c + 1, mat);
            return;
        }
        for (int i = 1; i <= mat.length; i++) {
            if (isValid(r, c, i, mat)) {
                mat[r][c] = i;
                helper(r, c + 1, mat);
                if (isBoardFilled(mat)) return;
                mat[r][c] = 0; // Backtrack
            }

        }
    }

    static boolean isBoardFilled(int[][] mat) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (mat[i][j] == 0) return false;
            }
        }
        return true;
    }


    static boolean isValid(int r, int c, int num, int[][] mat) {

        //row check
        for (int i = 0; i < mat.length; i++) {
            if (mat[r][i] == num) return false;
        }

        //column check
        for (int i = 0; i < mat.length; i++) {
            if (mat[i][c] == num) return false;
        }

        //3x3 box check

        int startRow = (r / 3) * 3;
        int startcolumn = (c / 3) * 3;

        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startcolumn; j < startcolumn + 3; j++) {
                if (mat[i][j] == num) return false;
            }
        }
        return true;
    }
}
