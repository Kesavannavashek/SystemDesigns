import java.util.Arrays;

public class Nqueens {
    public static void main(String[] args) {
        int n = 5;
        char[][] res = nqueen(n);
//        System.out.println(Arrays.deepToString(res));
    }

    static char[][] nqueen(int n) {
        char[][] mat = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(mat[i], '.');
        }
        helper(0, mat);
        return mat;
    }

    static void helper(int r, char[][] mat) {
        if (r == mat.length) {
           for(char[] row : mat){
               for(char ch : row){
                   System.out.print(ch+" ");
               }
               System.out.println();
           }
            System.out.println();
            return;
        }

        for (int col = 0; col < mat.length; col++) {
            if (isValid(r, col, mat)) {
                mat[r][col] = 'Q';
                helper(r + 1, mat);  // Move to next r
                mat[r][col] = '.';   // Backtrack
            }
        }
    }

    private static boolean isValid(int r, int c, char[][] mate) {
        //row check
        for (int i = 0; i < mate.length; i++) {
            if (mate[r][i] == 'Q') return false;
        }

        //col check
        for (char[] chars : mate) {
            if (chars[c] == 'Q') return false;
        }

        // diagnol check
        int row = r;
        int col = c;
        while (row >= 0 && row < mate.length && col >= 0 && col < mate.length) {
            if (mate[row][col] == 'Q') return false;
            row--;
            col--;
        }

        row = r;
        col = c;
        while (row >= 0 && row < mate.length && col >= 0 && col < mate.length) {
            if (mate[row][col] == 'Q') return false;
            row--;
            col++;
        }
        return true;
    }

    private static boolean gameOver(char[][] mate) {
        int count = 0;
        for (char[] row : mate) {
            for (char ch : row) {
                if (ch == 'Q') count++;
            }
        }
        return count == mate.length;
    }
}
