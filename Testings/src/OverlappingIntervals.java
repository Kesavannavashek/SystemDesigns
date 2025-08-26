import java.util.ArrayList;
import java.util.Arrays;

public class OverlappingIntervals {

    public static void main(String[] args) {
        int[][] arr = {{15,18},{1,3},{2,6},{8,10}};
        ArrayList<int[]> res = findInterval(arr);
        for(int[] row : res){
            System.out.println(Arrays.toString(row));
        }
    }

    private static ArrayList<int[]> findInterval(int[][] arr) {
        ArrayList<int[]> li = new ArrayList<>();
        Arrays.sort(arr,(a,b)->a[0]-b[0]);
        li.add(arr[0]);
        for(int i=1;i< arr.length;i++){
            int[] last = li.get(li.size()-1);
            if(last[1] >= arr[i][0]){
                last[1] = Math.max(last[1],arr[i][1]);
            }
            else  li.add(arr[i]);
        }
        return li;
    }
}
