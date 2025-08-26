public class DiamondPattern {
    public static void main(String[] args) {
        DiamondPattern dp = new DiamondPattern();
        dp.diamond(5);
    }

    void diamond(int n){
        for(int i=1;i<=n;i++){
            int space = n-i;
            for(int j=0;j<space;j++){
                System.out.print(" ");
            }
            for(int j=0;j<i;j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        for (int i = n; i >= 0 ; i--) {
            int space = n - i;
            for (int j = 0; j < space; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
