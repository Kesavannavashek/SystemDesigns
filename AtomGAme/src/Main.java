public class Main {
    public static void main(String[] args) {
        int n = 4;
        char[][] mat = generateMatrix(n);
        placeAtom(0,3,mat);
        placeAtom(2,1,mat);

        char ch1 = rowRayCheck(0,0,mat,false);
        char ch2 = columnCheck(3,1,mat,false);

        System.out.println(ch1 +" "+ch2);
    }

    private static char[][] generateMatrix(int n) {
        return new char[n][n];
    }

    private static void placeAtom(Integer r,Integer c,char[][] mat) {
        if(r<0 || r>= mat.length || c < 0 || c >= mat.length) {
            System.out.println("Invalid Positions...");
            return;
        }
        mat[r][c] = 'X';
    }

    public static Character rowRayCheck(int r,int c,char[][] mat,boolean isRef){
        if(c == mat.length) {
            if(isRef)return 'R';
            return 'P';
        }
        if(mat[r][c] == 'X') {
            if(isRef)return 'X';
            return 'H';
        }

        boolean left = (r-1 >=0 && c+1 < mat.length ) && mat[r-1][c+1] == 'X';
        boolean right = (r+1 < mat.length && c+1 < mat.length) && mat[r+1][c+1] == 'X';

        if(left && right) {
            if(isRef)return 'R';
            return 'R';
        }

        else if(left) {
            return columnCheck(r+1,c,mat,true);
        }
        else if (right){
            return columnCheck(r-1,c,mat,true);
        }

        return rowRayCheck(r,c+1,mat,false);
    }

    public static Character columnCheck(int r,int c,char[][] mat ,boolean isRef){
        if(r<0) {
            if(isRef)return 'R';
            return 'P';
        }

        if(mat[r][c] == 'X'){
            if(isRef)return 'R';
            return 'H';
        }
        boolean left = (c-1 >=0 && r-1 >=0 ) && mat[r-1][c-1] == 'X';
        boolean right = (c+1 < mat.length && r-1 >= 0 ) && mat[r-1][c+1] == 'X';

        if(left && right)return 'R';

        else if(left) {
            return rowRayCheck(r,c+1,mat,true);
        }
        else if (right){
            return rowRayCheck(r,c-1,mat,true);
        }
        return columnCheck(r-1,c,mat,false);

    }
}