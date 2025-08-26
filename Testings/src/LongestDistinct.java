import java.util.HashMap;

public class LongestDistinct {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 4, 5,6};
        System.out.println(dist(arr));
    }

    private static int dist(int[] arr) {
        int left = 0;
        int maxLen = 0,start = 0;
        int n = arr.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            if(map.containsKey(arr[i])){
                left = map.get(arr[i]);
                map.put(arr[i],i);
                left++;
            }
            else map.put(arr[i],i);

            if(maxLen < (i-left)+1){
                maxLen = (i-left)+1;
                start = left;
            }
        }
        System.out.println(start);
        return maxLen;
    }

}
