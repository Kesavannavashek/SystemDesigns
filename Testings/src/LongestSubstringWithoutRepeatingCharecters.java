import java.util.Arrays;

public class LongestSubstringWithoutRepeatingCharecters {
    public static void main(String[] args) {
        String str = "abcabcdaebcd@#$%";
        System.out.println(subs(str));
    }

    static String subs(String str){
        if (str.isEmpty()) return "";

        int left = 0, maxlen = 0, start = 0;
        int[] freq = new int[256];
        Arrays.fill(freq,-1);
        int i;

        for (i = 0; i < str.length(); i++) {
            if (freq[str.charAt(i)] >= left) {
                left = freq[str.charAt(i)]+1;
            }
            freq[str.charAt(i)] = i;
            if (maxlen < i - left + 1) {
                start = left;
                maxlen = i - left + 1;
            }
        }
        System.out.println(maxlen);
        return str.substring(start, start + maxlen);
    }
}
