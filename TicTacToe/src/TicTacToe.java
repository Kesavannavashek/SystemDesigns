import java.util.Arrays;
import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        System.out.println("BOARD GAME");
        Scanner sc = new Scanner(System.in);
        char[][] mat = generateBoard(3);
        displayBoard(mat);
        boolean isGameOver;
        while (true){
            System.out.println("Player1 (row,column): ");
            int row = sc.nextInt();
            int col = sc.nextInt();
             isGameOver = modifyBoard(row,col,mat,true);
            displayBoard(mat);
            if(isGameOver){
                System.out.println("Game Over Player 1 is winner ");
                break;
            }
            System.out.println("Player2 (row,column): ");
             row = sc.nextInt();
             col = sc.nextInt();
            isGameOver = modifyBoard(row,col,mat,false);
            displayBoard(mat);
            if(isGameOver){
                System.out.println("Game Over Player 2 is winner ");
                break;
            }
            if(isBoardFull(mat)){
                System.out.println("Match Tied!");
                break;
            }
        }
    }

    private static boolean modifyBoard(int r, int c, char[][] mat,boolean isX) {
        if(r < 0 || r >= mat.length || c < 0 || c >= mat.length ) {
            System.out.println("Invalid indexes...");
            return false;
        }
        if(mat[r][c] != '-'){
            System.out.println("Place Already Occupied...");
            return false;
        }
        char ch = isX ? 'X' : 'O';
        mat[r][c] = ch;
        boolean isgameOver = isGameOver(r,c,mat,ch);
        return isgameOver;
    }

    private static boolean isGameOver(int r, int c, char[][] mat, char ch) {
        int n = mat.length;

        // Check row
        boolean rowMatch = true;
        for (int i = 0; i < n; i++) {
            if (mat[r][i] != ch) {
                rowMatch = false;
                break;
            }
        }

        // Check column
        boolean colMatch = true;
        for (int i = 0; i < n; i++) {
            if (mat[i][c] != ch) {
                colMatch = false;
                break;
            }
        }

        // Check main diagonal
        boolean mainDiagMatch = true;
        if (r == c) {
            for (int i = 0; i < n; i++) {
                if (mat[i][i] != ch) {
                    mainDiagMatch = false;
                    break;
                }
            }
        } else {
            mainDiagMatch = false;
        }

        // Check anti-diagonal
        boolean antiDiagMatch = true;
        if (r + c == n - 1) {
            for (int i = 0; i < n; i++) {
                if (mat[i][n - 1 - i] != ch) {
                    antiDiagMatch = false;
                    break;
                }
            }
        } else {
            antiDiagMatch = false;
        }

        return rowMatch || colMatch || mainDiagMatch || antiDiagMatch;
    }


    private static char[][] generateBoard(int n) {
        char[][] mat = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(mat[i],'-');
        }
        return mat;
    }

    public static void displayBoard(char[][] mat){
        for(char[] ch : mat){
            for(char c : ch){
                System.out.print(c+" ");
            }
            System.out.println();
        }
    }

    public static boolean isBoardFull(char[][] mat){
        for (char[] chars : mat) {
            for (int j = 0; j < mat.length; j++) {
                if (chars[j] == '-') return false;
            }
        }
        return true;
    }
}
