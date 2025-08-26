public class LongestSubaray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 1, 1, 1, 2};
        System.out.println(subArray(arr,5));
    }

    private static int subArray(int[] arr,int k) {
        int left = 0;
        int right = 0;
        int maxlen = 0;
        int currLen = 0;
        int currSum = 0;
        while(right < arr.length){
            if(currSum == k) {
                maxlen = Math.max(maxlen,currLen);
                currSum -= arr[left];
                left++;
            }
            else if(currSum < k) {
                currSum += arr[right];
                right++;
                currLen++;
            } else {
                currSum -= arr[left];
                currLen--;
                left++;
            }

        }
        return maxlen;
    }
}
