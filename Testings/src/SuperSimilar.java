public class SuperSimilar {
    public static void main(String[] args) {
        int[][] mat = {
                {11,14},
                {14,6},
                {8,20},
                {3,20},
                {9,2},
                {2,8},
        };
        System.out.println(isSuperSimilar(mat.length,mat[0].length,mat,3));
    }
     static int isSuperSimilar(int n, int m, int[][] mat, int x) {
        int[][] newArr = new int[n][m];
        for(int i=0;i<m;i++){
            int dist = i % 2 == 0 ? i-x : (i+x) % m;
            if(dist<0){
                dist = m - Math.abs(dist);
            }
            mainFunc(dist,i,newArr,mat);
        }

        for(int i=0;i<n;i++){
            for (int j=0;j<m;j++){
                if(mat[i][j] != newArr[i][j]){
                    return 0;
                }
            }
        }
        return 1;
    }

     static void mainFunc(int newcol, int oldcol, int[][] newArr, int[][] mat){
        for(int i=0;i<mat.length;i++){
            newArr[i][newcol] = mat[i][oldcol];
        }
    }
}
