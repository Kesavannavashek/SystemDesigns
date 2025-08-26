import java.util.Arrays;

public class Nqueens_II {
    int count = 0;
    public static void main(String[] args) {
        Nqueens_II n = new Nqueens_II();
        System.out.println(n.totalNQueens(4));
    }

    public int totalNQueens(int n) {
        char[][] matrix = new char[n][n];
        for (int i = 0; i < n; i++)
            Arrays.fill(matrix[i], '-');

        nqueen(matrix, 0, 0);
        return count;
    }

    void nqueen(char[][] matrix, int r, int c) {
        if (c == matrix.length) {
            return;
        }
        if (r == matrix.length) {
            count++;
            return;
        }
        if (issafe(matrix, r, c)) {
            matrix[r][c] = 'Q';
            nqueen(matrix, r + 1, 0);
            matrix[r][c] = '-';
        }
        nqueen(matrix, r, c + 1);
    }

    boolean issafe(char[][] matrix, int r, int c) {
        int n = matrix.length;

        //Row Col Check
        for (int i = 0; i < n; i++) {
            if (matrix[r][i] == 'Q') return false;
            if (matrix[i][c] == 'Q') return false;
        }

        // Diagnal Check
        for (int i = 1; i < n; i++) {
            if ((r - i >= 0 && c - i >= 0) && matrix[r - i][c - i] == 'Q') return false;
            if ((r + i < n && c + i < n) && matrix[r + i][c + i] == 'Q') return false;

            if ((r + i < n && c - i >= 0) && matrix[r + i][c - i] == 'Q') return false;
            if ((c + i < n && r - i >= 0) && matrix[r - i][c + i] == 'Q') return false;
        }
        return true;
    }
}

