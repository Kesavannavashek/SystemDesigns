import java.util.Arrays;

public class SortMatrix {
    public static void main(String[] args) {
        int[][] mat = {{3, 3, 1, 1}, {2, 2, 1, 2}, {1, 1, 1, 2}};
        SortMatrix sm = new SortMatrix();
        System.out.println(Arrays.deepToString(mat));
        System.out.println();
        System.out.println(Arrays.deepToString(sm.diagonalSort(mat)));
    }

    public int[][] diagonalSort(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        for (int c = n - 1; c > 0; c--) {
            sort(mat, 0, c);
        }
        for (int r = 0; r < m; r++) {
            sort(mat, r, 0);
        }

        return mat;
    }

    void sort(int[][] mat, int r, int c) {
        int m = mat.length;
        int n = mat[0].length;
        for (int i = r, j = c; i < m && j < n; i++, j++) {
            int minRow = i;
            int minCol = j;
            for (int k = i + 1, l = j + 1; k < m && l < n; k++, l++) {
                if (mat[k][l] < mat[minRow][minCol]) {
                    minRow = k;
                    minCol = l;
                }
            }

            int temp = mat[minRow][minCol];
            mat[minRow][minCol] = mat[i][j];
            mat[i][j] = temp;
        }

    }
}
