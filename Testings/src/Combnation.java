import java.util.ArrayList;
import java.util.List;

public class Combnation {
    public static void main(String[] args) {
        System.out.println(combine(4,2));
    }

    public static List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> list = new ArrayList<>();
        backtrack(list,new ArrayList<>(),n,k,1);
        return list;
    }

    static void backtrack(List<List<Integer>> list, List<Integer> row, int n, int k, int num){
        if(row.size() == k){
            list.add(new ArrayList<>(row));
            return;
        }

        for(int i=num;i<=n;i++){
            row.add(i);
            backtrack(list,row,n,k,i+1);
            row.removeLast();
        }
    }
}
