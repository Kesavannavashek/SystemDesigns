public class SubarrayWithLessThanOrequalK {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        int k =7;
        System.out.println(subarray(arr,k));
    }

    private static int subarray(int[] arr, int k) {

        int sum = 0, maxlen = 0,left=0;
        for (int right = 0; right < arr.length; right++) {
            int num = arr[right];
            sum += num;

            while(sum > k){
                int leftNum = arr[left];
                sum-=leftNum;
                left++;
            }

            maxlen = Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }

}
