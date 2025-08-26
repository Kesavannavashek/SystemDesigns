import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public static void main(String[] args) {
        int[] nums = {-1,0,1,2,-1,-4};
        System.out.println(threeSum(nums));
    }

    public static List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        List<List<Integer>> ls = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<n-2;i++){
            int  l =i+1;
            int r = n-1;

            if(i > 0 && nums[i-1] == nums[i]) continue;
            while(l < r){
                int sum = nums[i] + nums[l]+nums[r];
                if(sum == 0){
                    ls.add(Arrays.asList(nums[i],nums[l],nums[r]));

                    while (l < r && nums[l] == nums[l + 1]) l++;
                    while (l < r && nums[r] == nums[r - 1]) r--;

                    l++;
                    r--;
                }
                else if (sum < 0) l++;
                else r--;
            }

        }
        return ls;
    }
}
