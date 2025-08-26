import java.util.Scanner;

public class One{
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter Array Size: ");
        int N = sc.nextInt();
        System.out.println("Enter X value: ");
        int X = sc.nextInt();
        System.out.println("Enter Y value: ");
        int Y = sc.nextInt();
        System.out.println("Enter the array: ");
        int A[] = new int[N];
        for(int i=0;i<N;i++){
            A[i]=sc.nextInt();
        }

        for(int i=0;i<N;i++){
            if(X<A[i] && Y>A[i]){
                System.out.println(A[i]);
            }
        }
    }
}