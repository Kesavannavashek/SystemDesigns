public class ReverseLetters {
    public static void main(String[] args) {
        String s = "   a good   example";
        System.out.println(reverseWords(s));
    }

    public static String reverseWords(String s) {
        String newstr = removeSpaces(s);
        StringBuilder str = removeInternal(new StringBuilder(newstr));
        str = reverse(str);
        str = reverseEach(str);
        return str.toString();
    }


    private static StringBuilder reverseEach(StringBuilder str) {
        int s = 0;
        while(s < str.length()){
            int e = s+1;
            while(e < str.length() && str.charAt(e) != ' ')e++;
            int last = e-1;
            while (s < last){
                char temp = str.charAt(last);
                str.setCharAt(last,str.charAt(s));
                str.setCharAt(s,temp);
                s++;last--;
            }
            s = e+1;
        }
        return str;
    }


    private static StringBuilder reverse(StringBuilder s){
        int l=0,r=s.length()-1;
        while(l<r){
            char temp = s.charAt(r);
            s.setCharAt(r,s.charAt(l));
            s.setCharAt(l,temp);
            l++;r--;
        }
        return s;
    }


    private static StringBuilder removeInternal(StringBuilder newstr) {
        int i=0;
        while(i<newstr.length()){
            if(newstr.charAt(i) == ' ' && newstr.charAt(i+1) == ' '){
                newstr.deleteCharAt(i+1);
            }
            else i++;
        }
        return newstr;
    }


    private static String removeSpaces(String s) {
        int l =0;
        int r=s.length()-1;
        while (s.charAt(l) == ' ' || s.charAt(r) == ' '){
            if(s.charAt(l) == ' ')l++;
            if(s.charAt(r) == ' ')r--;
        }
        return s.substring(l,r+1);
    }


}
