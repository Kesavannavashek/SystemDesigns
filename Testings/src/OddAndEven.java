import java.util.Arrays;

public class OddAndEven {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10,1,3,5};
        System.out.println(Arrays.toString(sortOddAndEven(arr)));
    }

    private static int[] sortOddAndEven(int[] arr) {
        int left = 0;
        int right = arr.length-1;

        while(left <= right){
            if(arr[left] % 2 == 1)left ++;
            else if(arr[right]%2 == 0)right--;
            else if(arr[left] %2 == 0 && arr[right]%2 ==1){
                int temp = arr[right];
                arr[right] = arr[left];
                arr[left] = temp;
                left++;
                right--;
            }
        }
       sort(arr,0,left-1);
       sort(arr,left,arr.length-1);
       return arr;
    }

    static void sort(int[] arr,int s, int e){
        int last = e;
        for(int i=s;i<=e;i++){
            int maxidx = s;
            for(int j=s;j<=last;j++){
                if(arr[maxidx] < arr[j]) maxidx = j;
            }
            int temp = arr[last];
            arr[last] = arr[maxidx];
            arr[maxidx] = temp;
            last--;
        }
    }

}
