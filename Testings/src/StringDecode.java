import java.util.Objects;
import java.util.Stack;

public class StringDecode {
    public static void main(String[] args) {
        String s = "1[nqsvw]9[yh]4[vw]\n";
        System.out.println(decodeString(s));
    }
    static String decodeString(String s) {
        // code here
        Stack<Integer> nums = new Stack<>();
        Stack<String> words = new Stack<>();

        int n = s.length();

        int i = 0;
        int num = 0;
        while(i < n){
            char ch = s.charAt(i);
            if(ch ==']'){
                int loop = nums.pop();
                StringBuilder sb = new StringBuilder();
                while(!Objects.equals(words.peek(), "[")){
                    sb.insert(0,words.pop());
                }
                sb.append(sb.toString().repeat(loop-1));
                if(!words.isEmpty())words.pop();
                words.push(sb.toString());
            }
            else if(ch >= '0' && ch <='9'){
                num = (num * 10) + (ch-'0');
            }
            else {
                if(num > 0) {
                    nums.push(num);
                    num = 0;
                }
                words.push(String.valueOf(ch));
            }
            i++;
        }
        StringBuilder sb = new StringBuilder();
        while (!words.isEmpty()){
            sb.insert(0,words.pop());
        }
        return sb.toString();
    }
}
