public class AlternateStrings {
    public static void main(String[] args) {
        String str = "1101110";
        System.out.println(stepsToAlternate(str));
    }

    private static int stepsToAlternate(String str) {
        int n = str.length();
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if(i % 2 == 0){
                sb1.append('0');
                sb2.append('1');
            }
            else {
                sb1.append('1');
                sb2.append('0');
            }
        }

        int step1 = 0;
        int step2 = 0;

        for (int i = 0; i < n; i++) {
            if(sb1.charAt(i) != str.charAt(i)) step1++;
            if(sb2.charAt(i) != str.charAt(i)) step2++;
        }
        System.out.println(step1 + " "+step2);
        return 1;
    }


}
