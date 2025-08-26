public class OneSideDiamond {
    public static void main(String[] args) {
        int n=5;
        generateFront(n);
        System.out.println();
        System.out.println();
        System.out.println();
        generateBack(n);
    }

    private static void generateBack(int n) {
        for (int i = 0;i < 2*(n*2); i++) {
            int star = i < n*2 ?  (n*2)-i-1 : (i-n*2)+1;
            for(int j=0;j<n*2;j++){
                if(j == star){
                    System.out.print("* ");
                    star += 2;
                }else System.out.print("  ");
            }
            System.out.println();
        }
    }

    public static void generateFront(int n){
        for(int i=1;i<=n*2-1;i++){
            int star = i % 2 == 0 ? 1 : 0;
            for(int j=0;j<=i;j++){
                if(j == star){
                    System.out.print("* ");
                    star += 2;
                }
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
