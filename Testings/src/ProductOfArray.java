import java.util.Arrays;

public class ProductOfArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        System.out.println(Arrays.toString(findProduct(arr)));
    }

    private static int[] findProduct(int[] arr) {

        int[] nums = new int[arr.length];
        int leftProduct = 1;
        for(int i=0;i< arr.length;i++){
            int num = arr[i];
            nums[i] = leftProduct;
            leftProduct *= num;
        }
        System.out.println(Arrays.toString(nums));
        int rightProduct = 1;
        for(int i= arr.length-1;i>=0;i--){
            int num = nums[i] * rightProduct;
            nums[i] = num;
            rightProduct *= arr[i] ;
        }
        return nums;
    }
}
