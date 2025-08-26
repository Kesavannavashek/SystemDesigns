import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public class SubString_concatination {
    public static void main(String[] args) {
        String[] words = {"bar","foo","the"};
        String s = "barfoofoobarthefoobarman";
        System.out.println(findSubstring(s,words));
    }

    public static List<Integer> findSubstring(String s, String[] words) {
        HashMap<Character, Integer> map = new HashMap<>();
        HashMap<Character, Integer> map1 = new HashMap<>();
        List<Integer> ls = new ArrayList<>();
        for (String str : words) {
            for (char ch : str.toCharArray()) {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }
        int l = 0;
        int n = s.length();
        int req = map.size();
        for (int r = 0; r < n; r++) {
            char ch = s.charAt(r);
            if(map.containsKey(ch)){
                map1.put(ch, map1.getOrDefault(ch,0)+1);
                if(map.get(ch).equals(map1.get(ch))) req--;
                while(map.get(ch) < map1.get(ch)){
                    char leftCh = s.charAt(l);
                    map1.put(leftCh, map1.get(leftCh)-1);
//                    if(!Objects.equals(map.get(leftCh), map1.get(leftCh))) req++;
                    if(map1.get(leftCh) <= 0) {
                        map1.remove(leftCh);
                        req++;
                    }
                    l++;
                }
                if(req == 0){
                    ls.add(l);
                }
            }
            else{
                l = r+1;
                map1.clear();
            }
        }
        return ls;
    }
}
