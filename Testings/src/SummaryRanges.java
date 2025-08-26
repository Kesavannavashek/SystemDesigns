import java.util.ArrayList;
import java.util.List;

public class SummaryRanges {
    public static void main(String[] args) {
        int[] nums = {0,1,2,4,5,7};
        System.out.println(summaryRanges(nums));
    }

    public static List<String> summaryRanges(int[] nums) {
        List<String> list = new ArrayList<>();
        int prev = nums[0];
        int start = nums[0];
        int n = nums.length;
        StringBuilder s = new StringBuilder();
        for(int i=1;i<n;i++){
            int num = nums[i];
            if(num-1 != prev){
                if(start == nums[i-1]) s.append(String.valueOf(start));
                else s.append(String.valueOf(start)).append("->").append(String.valueOf(nums[i-1]));
                list.add(s.toString());
//                s.setLength(0);
                start = num;
            }
            prev = num;
        }
        if(!s.isEmpty()){
            list.add(s.toString());
        }
        return list;
    }
}
