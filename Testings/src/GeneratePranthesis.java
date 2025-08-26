import java.util.ArrayList;
import java.util.List;

public class GeneratePranthesis {
    public static void main(String[] args) {
        GeneratePranthesis g = new GeneratePranthesis();
        System.out.println(g.generateParenthesis(3));
    }
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        backtrack(res,0,0,n,new StringBuilder());
        return res;
    }

    void backtrack(List<String> res,int open, int close, int max, StringBuilder part){
        if(part.length() == max *2){
            res.add(part.toString());
            return;
        }
        if(open < max){
            part.append("(");
            backtrack(res,open+1,close,max,part);
            part.deleteCharAt(part.length()-1);
        }
        if(close < open){
            part.append(")");
            backtrack(res,open,close+1,max,part);
            part.deleteCharAt(part.length()-1);
        }
    }
}
