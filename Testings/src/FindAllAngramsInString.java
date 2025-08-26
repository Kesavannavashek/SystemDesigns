import java.util.ArrayList;

public class FindAllAngramsInString {
    public static void main(String[] args) {
        String s = "cbaebabacd";
        String p = "abc";
        System.out.println(findAnagram(s,p));
    }

    private static ArrayList<Integer> findAnagram(String s, String p) {
        ArrayList<Integer> res = new ArrayList<>();
        int[] S = new int[26];
        int[] P = new int[26];
        for(char ch : p.toCharArray()){
            P[ch-'a']++;
        }
        int match = 0;
        int requiredMatch = 0;
        for(int num : P){
            if(num > 0)requiredMatch++;
        }
        int left = 0;
        for(int right = 0;right<s.length();right++){
            char ch = s.charAt(right);
            S[ch-'a']++;
            if(S[ch-'a'] == P[ch-'a'])match++;
            if(right-left +1 > p.length()){
                char fi = s.charAt(left);
                if(S[fi-'a'] == P[fi-'a'])match--;
                S[fi-'a']--;
              left++;
            }
            if(match == requiredMatch)res.add(left);
        }
 return res;
    }
}
