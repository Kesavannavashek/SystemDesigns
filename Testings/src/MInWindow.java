import java.util.HashMap;

public class MInWindow {
    public static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";
        System.out.println(minWindow(s,t));
    }

    public static String minWindow(String s, String t) {
        int n = s.length();
        HashMap<Character, Integer> map = new HashMap<>();
        HashMap<Character, Integer> map1 = new HashMap<>();
        for (char ch : t.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int l = 0;
        int req = map.size();
        int min = Integer.MAX_VALUE;
        int start = 0;
        for (int r = 0; r < n; r++) {
            char ch = s.charAt(r);
            map1.put(ch, map1.getOrDefault(ch, 0) + 1);
            if (map.containsKey(ch) && map.get(ch).intValue() == map1.get(ch).intValue()) req--;
            while (req == 0) {
                if (r - l + 1 < min) {
                    min = r - l + 1;
                    start = l;
                }
                char leftCh = s.charAt(l);
                map1.put(leftCh, map1.get(leftCh) - 1);
                if (map.containsKey(leftCh) && map.get(leftCh).intValue() > map1.get(leftCh).intValue()) req++;
                l++;
            }
        }
        return min == Integer.MAX_VALUE ? "" : s.substring(start, start+min);
    }
}
