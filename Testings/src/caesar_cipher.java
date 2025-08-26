public class caesar_cipher {
    public static void main(String[] args) {
        caesarCipher("middle-Outz",2);
    }
    public static String caesarCipher(String s, int k) {
        // Write your code here
        StringBuilder sb = new StringBuilder(s);
        for(int i=0;i<sb.length();i++){
            char ch = sb.charAt(i);
            if(ch >= 'a' && ch <= 'z'){
                char newChar = (char)((((ch - 'a')+k) % 26)+'a');
                sb.setCharAt(i,newChar);
            }
            else if(ch >= 'A' && ch <= 'Z'){
                char newChar = (char)((((ch - 'A')+k) % 26)+'A');
                sb.setCharAt(i,newChar);
            }
        }
        return sb.toString();
    }
}
