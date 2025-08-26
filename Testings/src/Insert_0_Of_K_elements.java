import java.util.ArrayList;
import java.util.List;

public class Insert_0_Of_K_elements {
    public static void main(String[] args) {
        int[] sequence = {1, 1, 0, 1, 1, 1, 0, 1, 1};
        int k = 2;
        System.out.println(insert(sequence,k));
    }

    public static List<Integer> insert(int[] seq, int k){
        int count=0;
        List<Integer> list = new ArrayList<>();
        for(int num : seq){
            list.add(num);
            if(num == 1) count++;
            else count = 0;
            if(count  == k){
                list.add(0);
                count = 0;
            }
        }
        return list;
    }
}
