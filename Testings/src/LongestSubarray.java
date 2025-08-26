import java.util.HashMap;
import java.util.Map;

public class LongestSubarray {
    public static void main(String[] args) {
        int[] arr = {1,1,1,1,0,0};
        System.out.println(longestArray(arr));
    }

    private static int longestArray(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1); // prefix sum 0 at index -1
        int maxLen = 0, sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += (arr[i] == 0 ? -1 : 1);

            if (map.containsKey(sum)) {
                maxLen = Math.max(maxLen, i - map.get(sum));
            } else {
                map.put(sum, i);
            }
        }
        return maxLen;
    }
}
