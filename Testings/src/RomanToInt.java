import java.util.HashMap;

public class RomanToInt {
    public static void main(String[] args) {
        String s = "III";
        System.out.println(romanToInt(s));
    }

    public static int romanToInt(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

        int prev = 0;
        int total = 0;
        for(int i = s.length()-1;i>=0;i--){
            int num = map.get(s.charAt(i));
            if(num >= prev) total += num;
            else total -= num;
            prev = num;
        }
        return total;
    }
}
