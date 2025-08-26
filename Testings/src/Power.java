public class Power {
    public static void main(String[] args) {
        int x=1;
        int y=8;
        boolean result =checkss(x,y);
        System.out.println(result);
    }

    private static boolean checks(int x, int y) {
       for(int i=0;i<=y;i++){
           if(Math.pow(x,i)==y){
               return true;
           }
       }
       return false;
    }
    private static boolean checkss(int x, int y) {
        if (x == 1) {
            return y == 1; // Only 1^n == 1 for any n
        }

        int value = 1;
        while (value <= y) {
            if (value == y) {
                return true;
            }
            value *= x;
        }
        return false;
    }
}