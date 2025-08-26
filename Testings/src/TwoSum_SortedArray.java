import java.util.Arrays;
import java.util.HashMap;

public class TwoSum_SortedArray {
    public static void main(String[] args) {
        int[] numbers = {1,2,3,4,5,6,7};
        int target = 10;
        System.out.println(Arrays.toString(twoSum1(numbers,target)));
    }

    public static int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            int required = target - numbers[i];
            if(map.containsKey(required)){
                return new int[]{map.get(required),i+1};
            }
            map.put(numbers[i],i+1);
        }

        return new int[]{-1,-1};
    }


    public static int[] twoSum1(int[] numbers, int target) {
        int n = numbers.length;
        int l = 0;
        int r = 1;

        while(r < n){
            int num = numbers[l]+numbers[r];
            if( num == target) return new int[]{l+1,r+1};
            else if (num < target) {
                r++;
            }
            else l++;
        }
        return new int[]{-1,-1};
    }
}
