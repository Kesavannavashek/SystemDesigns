import java.util.HashMap;

public class LongSubWithoutRepeting {
    public static void main(String[] args) {
        String s = "abba";
        System.out.println(sub(s));
    }

    private static int sub(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        int left = 0;
        int maxlen = 0;
        for(int right=0;right<s.length();right++){
            char curr = s.charAt(right);
            if(map.containsKey(curr)){
                left = Math.max(left,map.get(curr)+1);
                map.put(curr,right);
            }else {
                map.put(curr,right);
            }
            maxlen = Math.max(maxlen,right-left+1);
        }
        return maxlen;
    }
}
