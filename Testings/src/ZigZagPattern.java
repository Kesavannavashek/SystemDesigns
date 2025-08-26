import java.util.Arrays;

public class ZigZagPattern {
    public static void main(String[] args) {
        String s = "PAYPALISHIRING";
        System.out.println(convert(s,3));
    }
    public static String convert(String s, int numRows) {
        if(s.length() == 1)return s;
        char[][] mat =  new char[numRows][s.length() /2];
        for(int i=0;i<mat.length;i++){
            Arrays.fill(mat[i],' ');
        }
        boolean isGoingDown = true;
        int i = 0;
        int col = 0;
        int r = 0;
        mat[0][0] = s.charAt(i++);
        while(i < s.length()){
            if(isGoingDown){
                r=0;
                r =  fillDown(mat,s,r+1,col,i);
                isGoingDown = false;
            }
            else{
                col = fillSides(mat,s,r-1,col+1,i);
                isGoingDown =true;
            }
            i += numRows-1;
        }

        StringBuilder sb =  new StringBuilder();
        for(char[] row : mat){
            for(char ch : row){
                if(ch != ' ')sb.append(ch);
            }
        }
        return sb.toString();
    }

    static int fillDown(char[][] mat,String s,int r,int c,int start){
        while(start < s.length() && r < mat.length){
            mat[r][c] = s.charAt(start);
            r++;
            start++;
        }
        return r-1;
    }

    static int fillSides(char[][] mat,String s,int r,int c,int start){
        while(start < s.length() && r >= 0){
            mat[r][c++] = s.charAt(start);
            r--;
            start++;
        }
        return c-1;
    }
}
