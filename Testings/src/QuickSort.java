import java.util.Arrays;

public class QuickSort {


    public static void main(String[] args) {
        int[] arr = {0,9,8,7,6,5,4,3,2,-1};
        quickSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }

    private static void quickSort(int[] arr,int l,int r) {
        if(l >= r)return;
        int pivot = arr[r];
        int i = l-1;
        for (int j = l; j <=r-1 ; j++) {
            if(arr[j] < pivot){
                int temp = arr[j];
                arr[j] = arr[++i];
                arr[i] = temp;
            }
        }
        arr[r] = arr[++i];
        arr[i] = pivot;
        quickSort(arr,l,i-1);
        quickSort(arr,i+1,r);
    }
}
