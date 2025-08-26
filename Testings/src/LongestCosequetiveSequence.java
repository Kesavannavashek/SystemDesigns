import java.util.HashSet;

public class LongestCosequetiveSequence {
    public static void main(String[] args) {
     int[] arr = {100, 4, 200, 1, 3, 2};
        System.out.println(subsequnce(arr));
    }

    private static int subsequnce(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for(int num : arr)set.add(num);
        int maxLen = 0;
        int currLen = 0;
        int i=0;
        for(int num : arr){
            if(!set.contains(num-1)){
                currLen = 0;
                int currNum = num;
                while(set.contains(currNum)){
                    currLen++;
                    currNum++;
                }
                maxLen = Math.max(maxLen,currLen);
            }
        }
        return maxLen;
    }
}
