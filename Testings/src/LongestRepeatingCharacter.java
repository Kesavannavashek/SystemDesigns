public class LongestRepeatingCharacter {
    public static void main(String[] args) {
        String s = "AABAAB";
        int k=1;
        System.out.println(replaceThis(s,k));
    }

    private static int replaceThis(String s, int k) {

        int[] freq = new int[26];
        int left = 0,right=0,maxlen=0,maxcount=0;
        while(right < s.length()){
            char ch = s.charAt(right);
            freq[ch-'A']++;
            maxcount = Math.max(maxcount,freq[ch-'A']);
            while((right-left +1)-maxcount > k){
                char leftChar = s.charAt(left);
                freq[leftChar-'A']--;
                left++;
            }
            maxlen = Math.max(maxlen,right-left+1);
            right ++;
        }
        return maxlen;
    }
}
