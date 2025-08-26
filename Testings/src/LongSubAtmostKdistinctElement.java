import java.util.HashMap;

public class LongSubAtmostKdistinctElement {
    public static void main(String[] args) {
        String s = "eceba";
        int k = 2;
        System.out.println(subs(s, k));

    }

    static int subs(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();
        int max = 0, left = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
            while (map.size() > k) {
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);
                if (map.get(leftChar) == 0) map.remove(leftChar);
                left++;
            }

            max = Math.max(max, right - left + 1);

        }
        return max;
    }

}
