public class Number_Pattern {
    public static void main(String[] args) {
        pattern(43);
    }

    private static void pattern(int n) {
        int num = 1;
        int b = n;
        for(int i=1;i<=n;i++){
            int a = num;
            int c = b;
            for(int j=1;j<=i;j++){
                System.out.print(a+" ");
                a -= c++;
            }
            num += b--;
            System.out.println();
        }
    }
}
