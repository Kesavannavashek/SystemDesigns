import java.util.Arrays;

public class JumpGame_II {
    public static void main(String[] args) {
        int[] arr = {5,6,4,4,6,9,4,4,7,4,4,8,2,6,8,1,5,9,6,5,2,7,9,7,9,6,9,4,1,6,8,8,4,4,2,0,3,8,5};
        System.out.println(jump(arr));
    }

    private static int jump(int[] arr) {
     int l=0,r=0,n= arr.length;
     int jump=0;
     while(r < n-1){
        int  max = 0;
         for (int i = l; i <=r ; i++) {
             max = Math.max(max,arr[i]+i);
         }
         l = l+1;
         r = max;
         jump++;
     }
     return jump;
    }


}
